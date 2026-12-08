package ru.kameshekf.servantmod.v263.client.effect;

import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/effect/CustomEffectManager.class */
public class CustomEffectManager {
    private static final CustomEffectManager INSTANCE = new CustomEffectManager();
    private final Map<CustomEffectType, EffectState> effects = new ConcurrentHashMap();
    private final Random rng = new Random(1337);

    public static CustomEffectManager getInstance() {
        return INSTANCE;
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/effect/CustomEffectManager$EffectState.class */
    private static class EffectState {
        boolean active = false;
        float intensity = 1.0f;
        float speed = 1.0f;
        int durationTicks = 0;
        int elapsedTicks = 0;
        float customProgress = 0.0f;

        private EffectState() {
        }
    }

    private CustomEffectManager() {
        for (CustomEffectType customEffectType : CustomEffectType.values()) {
            if (customEffectType != CustomEffectType.NONE) {
                this.effects.put(customEffectType, new EffectState());
            }
        }
    }

    public synchronized void startEffect(CustomEffectType customEffectType, float f, float f2, int i) {
        if (customEffectType == CustomEffectType.NONE) {
            resetAll();
            return;
        }
        EffectState effectState = this.effects.get(customEffectType);
        if (effectState != null) {
            effectState.active = true;
            effectState.intensity = Mth.clamp(f, 0.0f, 2.0f);
            effectState.speed = f2 <= 0.0f ? 1.0f : f2;
            effectState.durationTicks = i;
            effectState.elapsedTicks = 0;
            effectState.customProgress = 0.0f;
        }
    }

    public synchronized void stopEffect(CustomEffectType customEffectType) {
        if (customEffectType == CustomEffectType.NONE) {
            resetAll();
            return;
        }
        EffectState effectState = this.effects.get(customEffectType);
        if (effectState != null) {
            effectState.active = false;
            effectState.elapsedTicks = 0;
            effectState.customProgress = 0.0f;
        }
    }

    public synchronized void resetAll() {
        for (EffectState effectState : this.effects.values()) {
            effectState.active = false;
            effectState.elapsedTicks = 0;
            effectState.customProgress = 0.0f;
        }
    }

    public synchronized void tick() {
        Iterator<Map.Entry<CustomEffectType, EffectState>> it = this.effects.entrySet().iterator();
        while (it.hasNext()) {
            EffectState value = it.next().getValue();
            if (value.active) {
                value.elapsedTicks++;
                value.customProgress += 0.05f * value.speed;
                if (value.durationTicks > 0 && value.elapsedTicks >= value.durationTicks) {
                    value.active = false;
                    value.elapsedTicks = 0;
                    value.customProgress = 0.0f;
                }
            }
        }
    }

    public synchronized void render(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        int iMin;
        int i;
        if (ServerSafetyGuard.isAllowedServer()) {
            int iGuiWidth = guiGraphicsExtractor.guiWidth();
            int iGuiHeight = guiGraphicsExtractor.guiHeight();
            float gameTimeDeltaPartialTick = deltaTracker.getGameTimeDeltaPartialTick(false);
            for (Map.Entry<CustomEffectType, EffectState> entry : this.effects.entrySet()) {
                CustomEffectType key = entry.getKey();
                EffectState value = entry.getValue();
                if (value.active) {
                    float f = value.elapsedTicks + gameTimeDeltaPartialTick;
                    float fClamp = 1.0f;
                    int iMin2 = Math.min(15, Math.max(3, value.durationTicks > 0 ? value.durationTicks / 5 : 15));
                    if (value.elapsedTicks < iMin2) {
                        fClamp = Mth.clamp((value.elapsedTicks + gameTimeDeltaPartialTick) / iMin2, 0.0f, 1.0f);
                    }
                    if (value.durationTicks > 0 && (i = value.durationTicks - value.elapsedTicks) <= (iMin = Math.min(20, Math.max(5, value.durationTicks / 4)))) {
                        fClamp *= Mth.clamp(i / iMin, 0.0f, 1.0f);
                    }
                    float f2 = value.intensity * fClamp;
                    if (f2 > 0.001f) {
                        switch (key) {
                            case SHOCKWAVE:
                                renderShockwave(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                            case GLITCH:
                                renderGlitch(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                            case TUNNEL_BLUR:
                                renderTunnelBlur(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                            case VOID_TENDRILS:
                                renderVoidTendrils(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                            case FROST_CRYSTALS:
                                renderFrostCrystals(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                            case BLOOD_PULSE:
                                renderBloodPulse(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                            case CRT_SCANLINES:
                                renderCrtScanlines(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.speed);
                                break;
                        }
                    }
                }
            }
        }
    }

    private void renderShockwave(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        float f4 = i / 2.0f;
        float f5 = i2 / 2.0f;
        float fHypot = (float) Math.hypot(f4, f5);
        for (int i3 = 0; i3 < 3; i3++) {
            float f6 = ((((f * f3) * 2.5f) + (i3 * 15.0f)) % 60.0f) / 60.0f;
            float f7 = f6 * fHypot * 0.85f;
            float f8 = (1.0f - f6) * f2 * 0.45f;
            if (f8 > 0.01f && f7 > 2.0f) {
                int iClamp = (int) (Mth.clamp(f8, 0.0f, 1.0f) * 255.0f);
                int i4 = (int) (12.0f * (1.0f + (f6 * 1.5f)));
                for (int i5 = 0; i5 < 16; i5++) {
                    double d = ((((double) i5) * 2.0d) * 3.141592653589793d) / ((double) 16);
                    double d2 = ((((double) (i5 + 1)) * 2.0d) * 3.141592653589793d) / ((double) 16);
                    int iCos = (int) (((double) f4) + (Math.cos(d) * ((double) f7)));
                    int iSin = (int) (((double) f5) + (Math.sin(d) * ((double) f7)));
                    int iCos2 = (int) (((double) f4) + (Math.cos(d2) * ((double) f7)));
                    int iSin2 = (int) (((double) f5) + (Math.sin(d2) * ((double) f7)));
                    guiGraphicsExtractor.fill(Math.min(iCos, iCos2) - (i4 / 2), Math.min(iSin, iSin2) - (i4 / 2), Math.max(iCos, iCos2) + (i4 / 2), Math.max(iSin, iSin2) + (i4 / 2), (iClamp << 24) | 14745599);
                }
            }
        }
    }

    private void renderGlitch(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        this.rng.setSeed((long) (f * 1.8f * f3));
        int i3 = (int) (8.0f * f2);
        for (int i4 = 0; i4 < i3; i4++) {
            int iNextInt = this.rng.nextInt(i2);
            int iNextInt2 = this.rng.nextInt(12) + 2;
            int iNextFloat = (int) ((this.rng.nextFloat() - 0.5f) * 40.0f * f2);
            guiGraphicsExtractor.fill(Math.max(0, iNextFloat), iNextInt, Math.min(i, i + iNextFloat), Math.min(i2, iNextInt + iNextInt2), (((int) (Mth.clamp(0.35f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | 16719936);
            guiGraphicsExtractor.fill(Math.max(0, -iNextFloat), iNextInt, Math.min(i, i - iNextFloat), Math.min(i2, iNextInt + iNextInt2), (((int) (Mth.clamp(0.25f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | 61695);
        }
        int i5 = (int) (5.0f * f2);
        for (int i6 = 0; i6 < i5; i6++) {
            int iNextInt3 = this.rng.nextInt(i);
            int iNextInt4 = this.rng.nextInt(i2);
            guiGraphicsExtractor.fill(iNextInt3, iNextInt4, Math.min(i, iNextInt3 + this.rng.nextInt(60) + 10), Math.min(i2, iNextInt4 + this.rng.nextInt(25) + 5), (((int) (Mth.clamp(0.4f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | (this.rng.nextBoolean() ? 16777215 : 1052688));
        }
    }

    private void renderTunnelBlur(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        float f4 = i / 2.0f;
        float f5 = i2 / 2.0f;
        float fHypot = (float) Math.hypot(f4, f5);
        for (int i3 = 0; i3 < 24; i3++) {
            double d = ((((double) i3) * 2.0d) * 3.141592653589793d) / ((double) 24);
            float f6 = ((((f * f3) * 1.5f) + (i3 * 17.3f)) % 40.0f) / 40.0f;
            float f7 = (0.25f + (f6 * 0.75f)) * fHypot;
            float f8 = f7 + ((0.15f + (f6 * 0.25f)) * fHypot);
            int iClamp = (int) (Mth.clamp(Mth.sin(f6 * 3.1415927f) * f2 * 0.35f, 0.0f, 1.0f) * 255.0f);
            if (iClamp > 0) {
                int iCos = (int) (((double) f4) + (Math.cos(d) * ((double) f7)));
                int iSin = (int) (((double) f5) + (Math.sin(d) * ((double) f7)));
                int iCos2 = (int) (((double) f4) + (Math.cos(d) * ((double) f8)));
                int iSin2 = (int) (((double) f5) + (Math.sin(d) * ((double) f8)));
                guiGraphicsExtractor.fill(Math.min(iCos, iCos2) - 1, Math.min(iSin, iSin2) - 1, Math.max(iCos, iCos2) + 2, Math.max(iSin, iSin2) + 2, (iClamp << 24) | 13691135);
            }
        }
        float fClamp = Mth.clamp(0.35f * f2, 0.0f, 1.0f);
        if (fClamp > 0.01f) {
            guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, Identifier.withDefaultNamespace("textures/misc/vignette.png"), 0, 0, 0.0f, 0.0f, i, i2, i, i2, ARGB.colorFromFloat(fClamp, 0.04f, 0.06f, 0.12f));
        }
    }

    private void renderVoidTendrils(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        int iClamp = (((int) (Mth.clamp(0.75f * f2, 0.0f, 0.95f) * 255.0f)) << 24) | 327688;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            if (i4 >= i) {
                break;
            }
            int i5 = (i / 20) + 1;
            int iMax = (int) Math.max(0.0f, (0.08f + (((((float) Math.sin((i4 * 0.02f) + (f * f3 * 0.1f))) * 0.04f) + (((float) Math.cos((i4 * 0.05f) - ((f * f3) * 0.15f))) * 0.03f)) * f2)) * i2);
            guiGraphicsExtractor.fill(i4, 0, i4 + i5, iMax, iClamp);
            guiGraphicsExtractor.fill(i4, i2 - iMax, i4 + i5, i2, iClamp);
            i3 = i4 + (i / 20);
        }
        int i6 = 0;
        while (true) {
            int i7 = i6;
            if (i7 < i2) {
                int i8 = (i2 / 20) + 1;
                int iMax2 = (int) Math.max(0.0f, (0.08f + (((((float) Math.sin((i7 * 0.03f) + (f * f3 * 0.12f))) * 0.04f) + (((float) Math.cos((i7 * 0.07f) - ((f * f3) * 0.08f))) * 0.03f)) * f2)) * i);
                guiGraphicsExtractor.fill(0, i7, iMax2, i7 + i8, iClamp);
                guiGraphicsExtractor.fill(i - iMax2, i7, i, i7 + i8, iClamp);
                i6 = i7 + (i2 / 20);
            } else {
                return;
            }
        }
    }

    private void renderFrostCrystals(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        int iMin = (int) (Math.min(i, i2) * 0.35f * f2);
        if (iMin <= 0) {
            return;
        }
        int iClamp = (int) (Mth.clamp(0.55f * f2 * (0.85f + (0.15f * ((float) Math.sin(f * f3 * 0.08f)))), 0.0f, 0.85f) * 255.0f);
        int i3 = (iClamp << 24) | 14742783;
        int i4 = (iClamp << 24) | 8046029;
        for (int i5 = 0; i5 < 6; i5++) {
            int i6 = (iMin * (6 - i5)) / 6;
            int i7 = i5 % 2 == 0 ? i3 : i4;
            guiGraphicsExtractor.fill(0, 0, i6, i6 / 2, i7);
            guiGraphicsExtractor.fill(0, 0, i6 / 2, i6, i7);
            guiGraphicsExtractor.fill(i - i6, 0, i, i6 / 2, i7);
            guiGraphicsExtractor.fill(i - (i6 / 2), 0, i, i6, i7);
            guiGraphicsExtractor.fill(0, i2 - (i6 / 2), i6, i2, i7);
            guiGraphicsExtractor.fill(0, i2 - i6, i6 / 2, i2, i7);
            guiGraphicsExtractor.fill(i - i6, i2 - (i6 / 2), i, i2, i7);
            guiGraphicsExtractor.fill(i - (i6 / 2), i2 - i6, i, i2, i7);
        }
    }

    private void renderBloodPulse(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        float f4 = ((f * f3) * 0.12f) % 6.2831855f;
        float fClamp = Mth.clamp((0.4f + (0.4f * ((((float) Math.max(0.0d, Math.sin(f4))) * 0.6f) + (((float) Math.max(0.0d, Math.sin((f4 * 2.0f) + 0.5f))) * 0.4f)))) * f2, 0.0f, 0.95f);
        if (fClamp > 0.01f) {
            guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, Identifier.withDefaultNamespace("textures/misc/vignette.png"), 0, 0, 0.0f, 0.0f, i, i2, i, i2, ARGB.colorFromFloat(fClamp, 0.65f, 0.02f, 0.02f));
        }
    }

    private void renderCrtScanlines(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        int iClamp = (int) (Mth.clamp(0.22f * f2 * (0.85f + (0.15f * ((float) Math.sin(f * f3 * 0.4f)))), 0.0f, 0.6f) * 255.0f);
        if (iClamp <= 0) {
            return;
        }
        int i3 = (iClamp << 24) | 0;
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 < i2) {
                guiGraphicsExtractor.fill(0, i5, i, i5 + 3, i3);
                i4 = i5 + (3 * 2);
            } else {
                return;
            }
        }
    }
}
