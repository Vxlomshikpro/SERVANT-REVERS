#!/usr/bin/env python3
"""Structural class mapping across obfuscator reseeds.

Tokenizes Java sources, normalizes obfuscated identifiers ([Il]{3,} and jadx fNNN<obf>
collision names) to a single token, and matches classes by token-sequence similarity.
Also keeps string/number literals as strong signals.
"""
import re, json, difflib
from pathlib import Path

ROOT = Path('/home/vxlomshikpro/servan-revers/deobf-1.8.0')
SRC180 = ROOT / 'jadx-sources'
SRC170 = Path('/tmp/opencode/servantmod-re/jadx-170/sources')
DEOBF170 = Path('/home/vxlomshikpro/servan-revers/deobf-1.7.0')

TOKEN_RE = re.compile(r'"(?:[^"\\]|\\.)*"|\b[A-Za-z_$][A-Za-z0-9_$]*\b|\b\d+\b|[{}()\[\];,.=+*/<>&|!?:@-]')
OBF_RE = re.compile(r'^(?:f\d+)?[Il]{3,}$')
JADXF_RE = re.compile(r'^f\d+[Il]{3,}$')


def tokens(path):
    try:
        text = path.read_text(errors='replace')
    except Exception:
        return []
    out = []
    for m in TOKEN_RE.finditer(text):
        t = m.group()
        if t.startswith('"'):
            out.append('STR:' + t)
        elif t[0].isdigit():
            out.append('NUM:' + t)
        elif OBF_RE.match(t) or JADXF_RE.match(t):
            out.append('ID')
        else:
            out.append(t)
    return out


def load(base, variant):
    d = {}
    for p in (base / 'ru/kameshekf/servantmod' / variant / 'internal').glob('*.java'):
        t = tokens(p)
        if len(t) > 30:
            d[p.name[:-5]] = t
    return d


def similarity(a, b):
    # fast token-set prefilter, then sequence ratio on the best candidates
    sa, sb = set(a), set(b)
    inter = len(sa & sb)
    if not inter:
        return 0.0, 0
    pre = inter / len(sa | sb)
    if pre < 0.25:
        return pre, inter
    ratio = difflib.SequenceMatcher(None, a, b, autojunk=False).ratio()
    return round(max(ratio, pre), 4), inter


def match(src, dst):
    res = {}
    for name, toks in src.items():
        scored = []
        for other, otoks in dst.items():
            s, inter = similarity(toks, otoks)
            if s > 0.2:
                scored.append((s, inter, other))
        scored.sort(reverse=True)
        res[name] = scored[:3]
    return res


def main():
    for variant in ('v121', 'v263'):
        a = load(SRC180, variant)
        b = load(SRC170, variant)
        c = load(DEOBF170, variant)
        m18 = match(a, b)
        m17 = match(b, c)
        mapping = {}
        for name in a:
            cand = m18.get(name, [])
            if not cand:
                mapping[name] = {'guess': None, 'confidence': 0}
                continue
            s18, _, obf17 = cand[0]
            names = m17.get(obf17, [])
            if names and names[0][0] > 0.15:
                guess = names[0][2]
                conf = round((s18 + names[0][0]) / 2, 3)
                alt = round(names[0][0], 3)
            else:
                guess = None
                conf = round(s18, 3)
                alt = 0
            mapping[name] = {'via17': obf17, 'guess': guess, 'confidence': conf,
                             's18_17': round(s18, 3), 's17_name': alt}
        out = ROOT / f'mapping2-{variant}.json'
        json.dump(mapping, open(out, 'w'), indent=2, sort_keys=True)
        print(f'\n### {variant}: {len(mapping)} classes -> {out.name}')
        for name in sorted(mapping, key=lambda n: -mapping[n]['confidence']):
            v = mapping[name]
            print(f"  {v['confidence']:6.3f}  {name} -> {v['guess'] or '?' + str(v.get('via17'))}")


if __name__ == '__main__':
    main()
