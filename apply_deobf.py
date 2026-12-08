#!/usr/bin/env python3
"""Produce deobfuscated 1.8.0 Java sources.

1.8 obf name -> 1.7 obf name is exact (JAR entry order + class sizes preserved).
1.7 obf name -> readable name comes from the recovered 1.7.0 deobfuscation map.
"""
import zipfile, os, re, json, shutil
from pathlib import Path

ROOT = Path('/home/vxlomshikpro/servan-revers/deobf-1.8.0')
J170 = Path('/home/vxlomshikpro/servan-revers/servantmod-1.7.0-universal-obf.jar')
J180 = Path('/home/vxlomshikpro/Загрузки/servantmod(2).jar')
SRC = ROOT / 'jadx-sources'
OUT = ROOT / 'deobfuscated'

# Recovered from the 1.7.0 deobfuscation session (ses_e05ab5e1cffedvSwCS2cVw0xt2)
V263 = {
 'IlIlIlIlllllllllllIlIIII':'DistortionType',
 'IlllIllIIIIlIIIlIlIlIIIl':'DistortionManager',
 'IllIlIlllllIlIlIIIIIIIll':'PermissionChecker',
 'IIIlllIIlIlllIIIlIlIIIll':'JniBridge',
 'IIIlIllIlIIIIlIllllllIIl':'FilePathResolver',
 'IIIlIlIIlIIIlIlIIIlIIllI':'IdentifierHelper',
 'IIIIllllIlllIlllIlllllIl':'CustomImageManager',
 'IIIlIIIlIIllIlllllIIlllI':'BounceTextHelper',
 'IIIllIllIIIIIIllIIIlIIII':'TextFormatter',
 'IIlIlllIlIlIlIIIlIllIIIl':'CustomEffectManager',
 'IIllIIlllIIlllIlIllllllI':'ConfigManager',
 'IlIIIIlIllIIlIlllIIlIlII':'SignatureVerifier',
 'IllllIllIIIIIIIIlIIlIlII':'PackCrypto',
 'lIIIIlllllIIIllIIlIlIIlI':'PlatformDetector',
 'lIlIIIIIIIllIIllllIIIIll':'EffectLayerType',
 'lIIlIllIlIllllIIIIlIlIlI':'BounceCharBuffer',
 'lllIIIIIllllIIIIllIIIIIl':'NetworkPacketHandler',
 'lllIIIIlIIlIIlIIllIIlIlI':'HWIDProvider',
 'lllIlIIlIIIllIlIllIllIII':'Vec3f',
 'lIIIIIIIIllIllIlIIlllIlI':'BoolFlag',
 'lIIIllllIIllIlIlIlIlIIII':'AuthState',
 'lIIllllIllIIIIlllIIIIIll':'ManifestSignatureVerifier',
 'lIlIIIlIllIllIllIlllIlII':'NativePackResources',
 'lllllllllIIIIlllIllIIIIl':'StyledText',
 'llllIlIIllllllllIllIlIll':'AtmosphereConfig',
 'llllIIlIllIllllIIlIllIll':'CutsceneState',
 'llllIlIlIlIIlllIllIlll':'OverlayLayer',
 'IlIlllllIlllllIlIIllIlIl':'ResourcePackHandshakePayload',
 'lIIIIllIllIIIllIIlIlllIl':'ServantPayload',
 'lIIlIIlIIlIlllIlIlllIIII':'EventActionType',
 'lIIlIllIlIIIIIIIllIllIII':'CustomImage',
 'lIIllIIIIIIIIlIIlllIIIlI':'ServantPackCommand',
 'llIlllIllllIlIlIllIIIIII':'EffectStateCodes',
 'llllIIIlIlIlIIlllIllIlll':'ActionCodes',
 'lllllIIIlIllIIIllIlllIIl':'OverlayFlashState',
 'lllllIllllIlIllIIlIllllI':'CinematicState',
 'IIIlIllIlIIIIlIllllllIIl':'EncryptedPackRepositorySource',
 'IlIllllIlIIllllIlllIllIl$lIlIllIlIIlIlIlIllllIlll':'PackCrypto$DecryptResult',
 'IlIllllIlIIllllIlllIllIl$IllllIlIllIllllIllIIllIl':'PackCrypto$EncryptResult',
 'IIIlllIIlIlllIIIlIlIIIll$IlIIIIIIlIlllIlIlIIIIIll':'JniBridge$InvocationHandler',
 'IIIIllllIlllIlllIlllllIl$lIlIllIlIIlIlIlIIIIIlIlI':'CustomImageManager$LayerConfig',
 'IIIIllllIlllIlllIlllllIl$llIIIIIIlIlllllllIlIllll':'CustomImageManager$SliderConfig',
 'IlllIllIIIIlIIIlIlIlIIIl$lllIllIIllIllIIIlIIIIlIl':'DistortionManager$EffectState',
}
V121 = {
 'IlIIlIlllllIlIIIIlIIIIll':'DistortionManager',
 'IllIIlIllIlllIllIIlIlIlI':'PermissionChecker',
 'IlllIlIIIIIIllIIIlIlIlll':'DistortionManagerV121',
 'IlIIIIllIIIlIlllllllllIl':'DistortionType',
 'llIIIIllIIlIllllIlllIlIl':'DistortionEffectStateV121',
 'IlIIlIlIlIlllIllIIlIIIll':'NetworkHandler',
 'IlIlllIlIIIIIIlIlllIIlII':'PacketBuilder',
 'IlIlllIlllllllllIIIllllI':'PayloadSerializer',
 'IIIIllIIlIlllIIIlIIIIIll':'ModInventoryRecorder',
 'IIIIlllI':'HWIDCollector',
 'IIIlIIll':'PayloadBuilder',
 'IIIlIIllllIIIlIllIlIIllI':'ModHashRecord',
 'IIIlIlll':'SecurityReceiver',
 'IIIllIlIIlIllIIIIlllIIlI':'JniBridge',
 'IllllIllIIIIIIIIlIlllllI':'PackCrypto',
 'IlllllIIIlIllIlIIllIIIII':'ConfigManager',
 'IlllllIIIllllIlIIIIllllI':'ActionCodes',
 'IlllllIIlIlIlIllllIlIlll':'IdentifierHelper',
 'lIIIIIIIIlIllIlIIlllIIIl':'BoolFlag',
 'lIIlIIIIlIlIllIllIIIIIIl':'EffectLayerState',
 'lIIlllllIIIIllIIIIIlllIl':'CameraShakeState',
 'lIlIIIlIllllllIIlIllIllI':'HardwareRecord',
 'lIlIIlIlllIIIIlIIIlIIIlI':'DistortionRenderPass',
 'llIIlIIIIIlllIlIIIIllIII':'ModListRecord',
 'llIllIIIIlIlllIlIIIlllIl':'ScenarioPacket',
 'lllIlIlIIlIlllIIIIIIlllI':'DistortionRenderer',
 'lllIlIllIllIlIlIIlllIIlI':'NetworkSender',
 'llllIlIlIIIIlllIlIIlIlIl':'AtmosphereConfig',
 'llllIlIlIIlllIIIllIlllll':'CustomEffectType',
 'IIlIllllIlIIllIllIllllIl':'ModRecord',
 'IllIIlllIIIIIlllllllllIl':'PermissionData',
 'IlllllIlIlIllIlllllIIIlI':'AuthFlag',
 'lIlIllIIIIllllllIIlIllll':'DistortionPassData',
 'IlllIlIIIIIIllIIIlIlIlll$IllIIlIllllIlllIlIllllII':'DistortionManagerV121$EffectState',
 'IllIIlllIIIIIlllllllllIl$IIlIIIIlIllIIlIllIlllllI':'PermissionChecker$ProxyHandler',
 'IllIIlllIIIIIlllllllllIl$lllIlIIIlIlllIIIIllIllII':'PermissionChecker$InvocationImpl',
 'IlllllIIIllllIlIIIIllllI$llIllIllIIIIlIlIlIlllIII':'ActionCodes$OpCode',
 'IlllllIIIllllIlIIIIllllI$llllIllIIIIllIlIllllIllI':'ActionCodes$ResultCode',
 'IIIllIlIIlIllIIIIlllIIlI$lllIllIlIIlIIlIIllIlIIII':'JniBridge$InvocationHandler',
 'lIlIIlIlllIIIIlIIIlIIIlI$lIlIIllllIIlllIlllIIIIll':'DistortionRenderPass$LayerData',
}


def ordered(jar, variant):
    z = zipfile.ZipFile(jar)
    return [n.split('/')[-1][:-6] for n in z.namelist()
            if f'/servantmod/{variant}/internal/' in n and n.endswith('.class')]


all_map = {}
stats = {}
for variant, vmap in (('v121', V121), ('v263', V263)):
    a = ordered(J180, variant)
    b = ordered(J170, variant)
    assert len(a) == len(b), (variant, len(a), len(b))
    variant_map = {}
    for obf18, obf17 in zip(a, b):
        readable = vmap.get(obf17)
        if readable:
            variant_map[obf18] = readable
    # Classes identified by direct code inspection in 1.8.0
    manual = {
        'v121': {'IlIIIIIIIlIIIIlllIIIlIll': 'NativeLibraryLoader'},
        'v263': {
            'llllIlIIlIlIIlIIlIIIIllI': 'GuiConstructorScreen',
            'IlIIlIIllllllIIIIlIlIlII': 'HWIDCollector',
        },
    }[variant]
    variant_map.update(manual)
    # Inner classes without an exact historical name: name after their parent.
    inner_counters = {}
    for obf18 in a:
        if obf18 in variant_map or '$' not in obf18:
            continue
        parent_obf = obf18.split('$', 1)[0]
        parent = variant_map.get(parent_obf)
        if not parent:
            continue
        inner_counters[parent] = inner_counters.get(parent, 0) + 1
        variant_map[obf18] = f'{parent}$Inner{inner_counters[parent]}'
    all_map.update(variant_map)
    stats[variant] = (len(a), len(variant_map))
    print(f'{variant}: {len(a)} obf classes, {len(variant_map)} mapped to readable names')

json.dump(all_map, open(ROOT / 'class-map.json', 'w'), indent=2, sort_keys=True)

if OUT.exists():
    shutil.rmtree(OUT)
shutil.copytree(SRC, OUT)

# rename files and replace identifiers in every Java source
renamed = 0
for p in list(OUT.rglob('*.java')):
    stem = p.name[:-5]
    if stem in all_map:
        new = all_map[stem]
        p.rename(p.with_name(new + '.java'))
        renamed += 1

for p in OUT.rglob('*.java'):
    text = p.read_text(errors='replace')
    orig = text
    for obf, readable in sorted(all_map.items(), key=lambda kv: -len(kv[0])):
        text = re.sub(r'\b' + re.escape(obf) + r'\b', readable, text)
    if text != orig:
        p.write_text(text)

print('renamed files:', renamed)
print('output:', OUT)

# residual obfuscated identifiers (class-name pattern)
pat = re.compile(r'\b[Il]{10,}\b')
left = []
for p in OUT.rglob('*.java'):
    for m in set(pat.findall(p.read_text(errors='replace'))):
        left.append((str(p.relative_to(OUT)), m))
print('residual obf identifiers:', len(left))
for f, m in left[:25]:
    print('  ', f, m)
