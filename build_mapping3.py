#!/usr/bin/env python3
"""Direct structural mapping: 1.8.0 obfuscated internal classes -> readable 1.7.0 names.

Normalizes obfuscated identifiers and NativeEngine.s(N) lookups on both sides,
then scores by token-multiset and token-sequence similarity.
"""
import re, json
from pathlib import Path

ROOT = Path('/home/vxlomshikpro/servan-revers/deobf-1.8.0')
SRC180 = ROOT / 'jadx-sources' / 'ru/kameshekf/servantmod'
DEOBF = Path('/home/vxlomshikpro/servan-revers/deobf-1.7.0/ru/kameshekf/servantmod')

OBF_RE = re.compile(r'^(?:f\d+)?[Il]{3,}$')
TOKEN_RE = re.compile(r'"(?:[^"\\]|\\.)*"|\b[A-Za-z_$][A-Za-z0-9_$]*\b|\b\d+\b|[{}()\[\];,.=+*/<>&|!?:@-]')


def tokens(path):
    try:
        text = path.read_text(errors='replace')
    except Exception:
        return []
    out = []
    for m in TOKEN_RE.finditer(text):
        t = m.group()
        if t.startswith('"'):
            out.append('STR')
        elif t[0].isdigit():
            out.append('NUM')
        elif OBF_RE.match(t):
            out.append('ID')
        elif t == 's' or t == 'NativeEngine':
            pass  # normalized away below
        else:
            out.append(t)
    # collapse s(N) -> S; keeps call shape but not the shifted index
    collapsed = []
    for i, t in enumerate(out):
        if t == 's' and i + 2 < len(out) and out[i+1] == '(' and out[i+2] == 'NUM':
            collapsed.append('S')
    i = 0
    res = []
    while i < len(out):
        if out[i] == 's' and i+2 < len(out) and out[i+1] == '(' and out[i+2] == 'NUM':
            res.append('S'); i += 3
        else:
            res.append(out[i]); i += 1
    return res


def load(base, variant):
    d = {}
    for p in (base / variant / 'internal').glob('*.java'):
        t = tokens(p)
        if len(t) > 30:
            d[p.name[:-5]] = t
    return d


def jaccard(a, b):
    sa, sb = set(a), set(b)
    if not sa or not sb:
        return 0.0
    return len(sa & sb) / len(sa | sb)


def seqsim(a, b):
    import difflib
    return difflib.SequenceMatcher(None, a, b, autojunk=False).ratio()


def main():
    for variant in ('v121', 'v263'):
        src = load(SRC180, variant)
        dst = load(DEOBF, variant)
        print(f'\n### {variant}: {len(src)} obf classes -> {len(dst)} readable classes')
        scored_all = []
        mapping = {}
        for name, toks in src.items():
            cands = []
            for other, otoks in dst.items():
                j = jaccard(toks, otoks)
                if j < 0.18:
                    continue
                s = seqsim(toks, otoks)
                score = 0.5 * j + 0.5 * s
                cands.append((score, j, s, other))
            cands.sort(reverse=True)
            if cands:
                mapping[name] = cands[:3]
                scored_all.append((cands[0][0], name, cands[0][3]))
        out = ROOT / f'mapping3-{variant}.json'
        json.dump({k: [{'score': round(x[0],3), 'jaccard': round(x[1],3), 'seq': round(x[2],3), 'name': x[3]} for x in v] for k, v in mapping.items()},
                  open(out, 'w'), indent=2, sort_keys=True)
        for score, name, other in sorted(scored_all, reverse=True):
            print(f'  {score:.3f}  {name} -> {other}')
        print(f'  saved {out.name}')


if __name__ == '__main__':
    main()
