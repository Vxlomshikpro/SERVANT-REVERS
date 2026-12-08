package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IllllIIIlIllIIIIllIlIlIl.class */
public class IllllIIIlIllIIIIllIlIlIl {
    private static final IllllIIIlIllIIIIllIlIlIl IIIIIIII = new IllllIIIlIllIIIIllIlIlIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Map<llIlIIIIIIlllIlIIlIIlIII, llIlIIIIllIIllllIlIIllII> f171IIIIIIII = new ConcurrentHashMap();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Random f172IIIIIIII = new Random(1337);

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IllllIIIlIllIIIIllIlIlIl$llIlIIIIllIIllllIlIIllII.class */
    static class llIlIIIIllIIllllIlIIllII {
        boolean IIIIIIII = false;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        float f173IIIIIIII = 1.0f;
        float IIIIIIIl = 1.0f;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        int f174IIIIIIII = 0;

        /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
        int f175IIIIIIIl = 0;
        float IIIIIIlI = 0.0f;

        llIlIIIIllIIllllIlIIllII() {
        }
    }

    public static IllllIIIlIllIIIIllIlIlIl IIIIIIII() {
        return IIIIIIII;
    }

    private IllllIIIlIllIIIIllIlIlIl() {
        for (llIlIIIIIIlllIlIIlIIlIII lliliiiiiillliliiliiliii : llIlIIIIIIlllIlIIlIIlIII.values()) {
            if (lliliiiiiillliliiliiliii != llIlIIIIIIlllIlIIlIIlIII.IIIIIIII) {
                this.f171IIIIIIII.put(lliliiiiiillliliiliiliii, new llIlIIIIllIIllllIlIIllII());
            }
        }
    }

    public synchronized void IIIIIIII(llIlIIIIIIlllIlIIlIIlIII lliliiiiiillliliiliiliii, float f, float f2, int i) {
        if (lliliiiiiillliliiliiliii == llIlIIIIIIlllIlIIlIIlIII.IIIIIIII) {
            m201IIIIIIII();
            return;
        }
        llIlIIIIllIIllllIlIIllII lliliiiilliilllliliillii = this.f171IIIIIIII.get(lliliiiiiillliliiliiliii);
        if (lliliiiilliilllliliillii != null) {
            lliliiiilliilllliliillii.IIIIIIII = true;
            lliliiiilliilllliliillii.f173IIIIIIII = Mth.clamp(f, 0.0f, 2.0f);
            lliliiiilliilllliliillii.IIIIIIIl = f2 <= 0.0f ? 1.0f : f2;
            lliliiiilliilllliliillii.f174IIIIIIII = i;
            lliliiiilliilllliliillii.f175IIIIIIIl = 0;
            lliliiiilliilllliliillii.IIIIIIlI = 0.0f;
        }
    }

    public synchronized void IIIIIIII(llIlIIIIIIlllIlIIlIIlIII lliliiiiiillliliiliiliii) {
        if (lliliiiiiillliliiliiliii == llIlIIIIIIlllIlIIlIIlIII.IIIIIIII) {
            m201IIIIIIII();
            return;
        }
        llIlIIIIllIIllllIlIIllII lliliiiilliilllliliillii = this.f171IIIIIIII.get(lliliiiiiillliliiliiliii);
        if (lliliiiilliilllliliillii != null) {
            lliliiiilliilllliliillii.IIIIIIII = false;
            lliliiiilliilllliliillii.f175IIIIIIIl = 0;
            lliliiiilliilllliliillii.IIIIIIlI = 0.0f;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m201IIIIIIII() {
        for (llIlIIIIllIIllllIlIIllII lliliiiilliilllliliillii : this.f171IIIIIIII.values()) {
            lliliiiilliilllliliillii.IIIIIIII = false;
            lliliiiilliilllliliillii.f175IIIIIIIl = 0;
            lliliiiilliilllliliillii.IIIIIIlI = 0.0f;
        }
    }

    public synchronized void IIIIIIIl() {
        Iterator<Map.Entry<llIlIIIIIIlllIlIIlIIlIII, llIlIIIIllIIllllIlIIllII>> it = this.f171IIIIIIII.entrySet().iterator();
        while (it.hasNext()) {
            llIlIIIIllIIllllIlIIllII value = it.next().getValue();
            if (value.IIIIIIII) {
                value.f175IIIIIIIl++;
                value.IIIIIIlI += 0.05f * value.IIIIIIIl;
                if (value.f174IIIIIIII > 0 && value.f175IIIIIIIl >= value.f174IIIIIIII) {
                    value.IIIIIIII = false;
                    value.f175IIIIIIIl = 0;
                    value.IIIIIIlI = 0.0f;
                }
            }
        }
    }

    public synchronized void IIIIIIII(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        int iMin;
        int i;
        if (IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            int iGuiWidth = guiGraphicsExtractor.guiWidth();
            int iGuiHeight = guiGraphicsExtractor.guiHeight();
            float gameTimeDeltaPartialTick = deltaTracker.getGameTimeDeltaPartialTick(false);
            for (Map.Entry<llIlIIIIIIlllIlIIlIIlIII, llIlIIIIllIIllllIlIIllII> entry : this.f171IIIIIIII.entrySet()) {
                llIlIIIIIIlllIlIIlIIlIII key = entry.getKey();
                llIlIIIIllIIllllIlIIllII value = entry.getValue();
                if (value.IIIIIIII) {
                    float f = value.f175IIIIIIIl + gameTimeDeltaPartialTick;
                    int iMin2 = Math.min(15, Math.max(3, value.f174IIIIIIII > 0 ? value.f174IIIIIIII / 5 : 15));
                    float fClamp = value.f175IIIIIIIl < iMin2 ? Mth.clamp((value.f175IIIIIIIl + gameTimeDeltaPartialTick) / iMin2, 0.0f, 1.0f) : 1.0f;
                    if (value.f174IIIIIIII > 0 && (i = value.f174IIIIIIII - value.f175IIIIIIIl) <= (iMin = Math.min(20, Math.max(5, value.f174IIIIIIII / 4)))) {
                        fClamp *= Mth.clamp(i / iMin, 0.0f, 1.0f);
                    }
                    float f2 = value.f173IIIIIIII * fClamp;
                    if (f2 > 0.001f) {
                        switch (key) {
                            case IIIIIIIl:
                                IIIIIIII(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIIlI:
                                IIIIIIIl(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIIll:
                                IIIIIIlI(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIlII:
                                IIIIIIll(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIlIl:
                                IIIIIlII(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIllI:
                                IIIIIlIl(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIlll:
                                IIIIIllI(guiGraphicsExtractor, iGuiWidth, iGuiHeight, f, f2, value.IIIIIIIl);
                                break;
                        }
                    }
                }
            }
        }
    }

    private void IIIIIIII(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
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

    private void IIIIIIIl(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        this.f172IIIIIIII.setSeed((long) (f * 1.8f * f3));
        int i3 = (int) (8.0f * f2);
        for (int i4 = 0; i4 < i3; i4++) {
            int iNextInt = this.f172IIIIIIII.nextInt(i2);
            int iNextInt2 = this.f172IIIIIIII.nextInt(12) + 2;
            int iNextFloat = (int) ((this.f172IIIIIIII.nextFloat() - 0.5f) * 40.0f * f2);
            guiGraphicsExtractor.fill(Math.max(0, iNextFloat), iNextInt, Math.min(i, i + iNextFloat), Math.min(i2, iNextInt + iNextInt2), (((int) (Mth.clamp(0.35f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | 16719936);
            guiGraphicsExtractor.fill(Math.max(0, -iNextFloat), iNextInt, Math.min(i, i - iNextFloat), Math.min(i2, iNextInt + iNextInt2), (((int) (Mth.clamp(0.25f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | 61695);
        }
        int i5 = (int) (5.0f * f2);
        for (int i6 = 0; i6 < i5; i6++) {
            int iNextInt3 = this.f172IIIIIIII.nextInt(i);
            int iNextInt4 = this.f172IIIIIIII.nextInt(i2);
            guiGraphicsExtractor.fill(iNextInt3, iNextInt4, Math.min(i, iNextInt3 + this.f172IIIIIIII.nextInt(60) + 10), Math.min(i2, iNextInt4 + this.f172IIIIIIII.nextInt(25) + 5), (((int) (Mth.clamp(0.4f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | (this.f172IIIIIIII.nextBoolean() ? 16777215 : 1052688));
        }
    }

    private void IIIIIIlI(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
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
            guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, Identifier.withDefaultNamespace(NativeEngine.s(12454)), 0, 0, 0.0f, 0.0f, i, i2, i, i2, ARGB.colorFromFloat(fClamp, 0.04f, 0.06f, 0.12f));
        }
    }

    private void IIIIIIll(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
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
            if (i7 >= i2) {
                return;
            }
            int i8 = (i2 / 20) + 1;
            int iMax2 = (int) Math.max(0.0f, (0.08f + (((((float) Math.sin((i7 * 0.03f) + (f * f3 * 0.12f))) * 0.04f) + (((float) Math.cos((i7 * 0.07f) - ((f * f3) * 0.08f))) * 0.03f)) * f2)) * i);
            guiGraphicsExtractor.fill(0, i7, iMax2, i7 + i8, iClamp);
            guiGraphicsExtractor.fill(i - iMax2, i7, i, i7 + i8, iClamp);
            i6 = i7 + (i2 / 20);
        }
    }

    private void IIIIIlII(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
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

    private void IIIIIlIl(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        float f4 = ((f * f3) * 0.12f) % 6.2831855f;
        float fClamp = Mth.clamp((0.4f + (0.4f * ((((float) Math.max(0.0d, Math.sin(f4))) * 0.6f) + (((float) Math.max(0.0d, Math.sin((f4 * 2.0f) + 0.5f))) * 0.4f)))) * f2, 0.0f, 0.95f);
        if (fClamp > 0.01f) {
            guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, Identifier.withDefaultNamespace(NativeEngine.s(12454)), 0, 0, 0.0f, 0.0f, i, i2, i, i2, ARGB.colorFromFloat(fClamp, 0.65f, 0.02f, 0.02f));
        }
    }

    private void IIIIIllI(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f, float f2, float f3) {
        int iClamp = (int) (Mth.clamp(0.22f * f2 * (0.85f + (0.15f * ((float) Math.sin(f * f3 * 0.4f)))), 0.0f, 0.6f) * 255.0f);
        if (iClamp <= 0) {
            return;
        }
        int i3 = (iClamp << 24) | 0;
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 >= i2) {
                return;
            }
            guiGraphicsExtractor.fill(0, i5, i, i5 + 3, i3);
            i4 = i5 + (3 * 2);
        }
    }
}
