#!/usr/bin/env python3
"""Map obfuscated internal class names in 1.8.0 to 1.7.0, then to readable names.

Fingerprint = string literals + distinctive integer literals + referenced stable APIs.
Constants survive identifier renaming, so this is robust across obfuscator reseeds.
"""
import os, re, json, sys
from pathlib import Path

ROOT = Path('/home/vxlomshikpro/servan-revers/deobf-1.8.0')
SRC180 = ROOT / 'jadx-sources'
SRC170 = Path('/tmp/opencode/servantmod-re/jadx-170/sources')
DEOBF170 = Path('/home/vxlomshikpro/servan-revers/deobf-1.7.0')

STR_RE = re.compile(r'"((?:[^"\\]|\\.)*)"')
INT_RE = re.compile(r'\b(?:8[0-9]{3}|1[0-9]{4}|[0-9]{4,})\b')
STABLE_RE = re.compile(r'\b(NativeEngine|FabricLoader|Minecraft|ClientPlayNetworking|PostProcessorBridge|MessageDigest|SecretKeySpec|GCMParameterSpec|Cipher|AESGCM|PackVersionPolicy|EncryptedPackSyncManager|NativeResourceBridge|NativeSecurityBridge)\b')


def fingerprint(path):
    try:
        text = path.read_text(errors='replace')
    except Exception:
        return set()
    out = set()
    for s in STR_RE.findall(text):
        if len(s) >= 3:
            out.add('s:' + s)
    for i in INT_RE.findall(text):
        out.add('i:' + i)
    for m in STABLE_RE.findall(text):
        out.add('a:' + m)
    return out


def load_internal(base, pattern='internal'):
    d = {}
    for p in base.rglob('*.java'):
        if pattern not in p.parts:
            continue
        fp = fingerprint(p)
        if fp:
            d[p.name[:-5]] = fp
    return d


def best_matches(src, dst):
    """For each key in src, rank keys in dst by fingerprint overlap."""
    result = {}
    for name, fp in src.items():
        scored = []
        for other, ofp in dst.items():
            inter = len(fp & ofp)
            if not inter:
                continue
            union = len(fp | ofp)
            scored.append((inter / union, inter, other))
        scored.sort(reverse=True)
        result[name] = scored[:3]
    return result


def main():
    for variant in ('v121', 'v263'):
        a = load_internal(SRC180 / 'ru/kameshekf/servantmod' / variant)
        b = load_internal(SRC170 / 'ru/kameshekf/servantmod' / variant)
        c = load_internal(DEOBF170 / 'ru/kameshekf/servantmod' / variant)
        m18_17 = best_matches(a, b)
        m17_name = best_matches(b, c)
        mapping = {}
        low = []
        for name, matches in m18_17.items():
            if not matches:
                mapping[name] = {'guess': None, 'confidence': 0}
                continue
            score, inter, obf17 = matches[0]
            names = m17_name.get(obf17, [])
            if names and names[0][0] > 0.05:
                readable = names[0][2]
                conf = round(score * names[0][0], 3)
            else:
                readable = None
                conf = round(score, 3)
            mapping[name] = {'via17': obf17, 'guess': readable, 'confidence': conf,
                             'score18_17': round(score, 3), 'score17_name': round(names[0][0], 3) if names else 0}
            if conf < 0.18:
                low.append(name)
        out = ROOT / f'mapping-{variant}.json'
        json.dump(mapping, open(out, 'w'), indent=2, sort_keys=True)
        print(f'{variant}: mapped {len(mapping)} classes -> {out}, low confidence {len(low)}')
        for name in sorted(mapping, key=lambda n: -mapping[n]['confidence']):
            v = mapping[name]
            print(f"  {v['confidence']:6.3f}  {name} -> {v['guess'] or v.get('via17')}")


if __name__ == '__main__':
    main()
