package ru.kameshekf.servantmod.v121.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_9779;
import net.minecraft.class_9848;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIlIllIIIIllllllIIIIllIl.class */
@Environment(EnvType.CLIENT)
public class lIlIllIIIIllllllIIIIllIl {
    private static final lIlIllIIIIllllllIIIIllIl IIIIIIII = new lIlIllIIIIllllllIIIIllIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Map<IlIIlIlIlIlllIllIIlIIIll, llIllIIIIlllIlllIIIllIIl> f127IIIIIIII = new ConcurrentHashMap();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Random f128IIIIIIII = new Random(1337);

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIlIllIIIIllllllIIIIllIl$llIllIIIIlllIlllIIIllIIl.class */
    @Environment(EnvType.CLIENT)
    static class llIllIIIIlllIlllIIIllIIl {
        boolean IIIIIIII = false;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        float f129IIIIIIII = 1.0f;
        float IIIIIIIl = 1.0f;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        int f130IIIIIIII = 0;

        /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
        int f131IIIIIIIl = 0;
        float IIIIIIlI = 0.0f;

        llIllIIIIlllIlllIIIllIIl() {
        }
    }

    public static lIlIllIIIIllllllIIIIllIl IIIIIIII() {
        return IIIIIIII;
    }

    private lIlIllIIIIllllllIIIIllIl() {
        for (IlIIlIlIlIlllIllIIlIIIll ilIIlIlIlIlllIllIIlIIIll : IlIIlIlIlIlllIllIIlIIIll.values()) {
            if (ilIIlIlIlIlllIllIIlIIIll != IlIIlIlIlIlllIllIIlIIIll.IIIIIIII) {
                this.f127IIIIIIII.put(ilIIlIlIlIlllIllIIlIIIll, new llIllIIIIlllIlllIIIllIIl());
            }
        }
    }

    public synchronized void IIIIIIII(IlIIlIlIlIlllIllIIlIIIll ilIIlIlIlIlllIllIIlIIIll, float f, float f2, int i) {
        if (ilIIlIlIlIlllIllIIlIIIll == IlIIlIlIlIlllIllIIlIIIll.IIIIIIII) {
            m105IIIIIIII();
            return;
        }
        llIllIIIIlllIlllIIIllIIl llilliiiilllillliiilliil = this.f127IIIIIIII.get(ilIIlIlIlIlllIllIIlIIIll);
        if (llilliiiilllillliiilliil != null) {
            llilliiiilllillliiilliil.IIIIIIII = true;
            llilliiiilllillliiilliil.f129IIIIIIII = class_3532.method_15363(f, 0.0f, 2.0f);
            llilliiiilllillliiilliil.IIIIIIIl = f2 <= 0.0f ? 1.0f : f2;
            llilliiiilllillliiilliil.f130IIIIIIII = i;
            llilliiiilllillliiilliil.f131IIIIIIIl = 0;
            llilliiiilllillliiilliil.IIIIIIlI = 0.0f;
        }
    }

    public synchronized void IIIIIIII(IlIIlIlIlIlllIllIIlIIIll ilIIlIlIlIlllIllIIlIIIll) {
        if (ilIIlIlIlIlllIllIIlIIIll == IlIIlIlIlIlllIllIIlIIIll.IIIIIIII) {
            m105IIIIIIII();
            return;
        }
        llIllIIIIlllIlllIIIllIIl llilliiiilllillliiilliil = this.f127IIIIIIII.get(ilIIlIlIlIlllIllIIlIIIll);
        if (llilliiiilllillliiilliil != null) {
            llilliiiilllillliiilliil.IIIIIIII = false;
            llilliiiilllillliiilliil.f131IIIIIIIl = 0;
            llilliiiilllillliiilliil.IIIIIIlI = 0.0f;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m105IIIIIIII() {
        for (llIllIIIIlllIlllIIIllIIl llilliiiilllillliiilliil : this.f127IIIIIIII.values()) {
            llilliiiilllillliiilliil.IIIIIIII = false;
            llilliiiilllillliiilliil.f131IIIIIIIl = 0;
            llilliiiilllillliiilliil.IIIIIIlI = 0.0f;
        }
    }

    public synchronized void IIIIIIIl() {
        Iterator<Map.Entry<IlIIlIlIlIlllIllIIlIIIll, llIllIIIIlllIlllIIIllIIl>> it = this.f127IIIIIIII.entrySet().iterator();
        while (it.hasNext()) {
            llIllIIIIlllIlllIIIllIIl value = it.next().getValue();
            if (value.IIIIIIII) {
                value.f131IIIIIIIl++;
                value.IIIIIIlI += 0.05f * value.IIIIIIIl;
                if (value.f130IIIIIIII > 0 && value.f131IIIIIIIl >= value.f130IIIIIIII) {
                    value.IIIIIIII = false;
                    value.f131IIIIIIIl = 0;
                    value.IIIIIIlI = 0.0f;
                }
            }
        }
    }

    public synchronized void IIIIIIII(class_332 class_332Var, class_9779 class_9779Var) {
        int iMin;
        int i;
        if (IIIlIlll.IIIIIIII()) {
            int iMethod_51421 = class_332Var.method_51421();
            int iMethod_51443 = class_332Var.method_51443();
            float fMethod_60637 = class_9779Var.method_60637(false);
            for (Map.Entry<IlIIlIlIlIlllIllIIlIIIll, llIllIIIIlllIlllIIIllIIl> entry : this.f127IIIIIIII.entrySet()) {
                IlIIlIlIlIlllIllIIlIIIll key = entry.getKey();
                llIllIIIIlllIlllIIIllIIl value = entry.getValue();
                if (value.IIIIIIII) {
                    float f = value.f131IIIIIIIl + fMethod_60637;
                    int iMin2 = Math.min(15, Math.max(3, value.f130IIIIIIII > 0 ? value.f130IIIIIIII / 5 : 15));
                    float fMethod_15363 = value.f131IIIIIIIl < iMin2 ? class_3532.method_15363((value.f131IIIIIIIl + fMethod_60637) / iMin2, 0.0f, 1.0f) : 1.0f;
                    if (value.f130IIIIIIII > 0 && (i = value.f130IIIIIIII - value.f131IIIIIIIl) <= (iMin = Math.min(20, Math.max(5, value.f130IIIIIIII / 4)))) {
                        fMethod_15363 *= class_3532.method_15363(i / iMin, 0.0f, 1.0f);
                    }
                    float f2 = value.f129IIIIIIII * fMethod_15363;
                    if (f2 > 0.001f) {
                        switch (key) {
                            case IIIIIIIl:
                                IIIIIIII(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIIlI:
                                IIIIIIIl(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIIll:
                                IIIIIIlI(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIlII:
                                IIIIIIll(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIlIl:
                                IIIIIlII(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIllI:
                                IIIIIlIl(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                            case IIIIIlll:
                                IIIIIllI(class_332Var, iMethod_51421, iMethod_51443, f, f2, value.IIIIIIIl);
                                break;
                        }
                    }
                }
            }
        }
    }

    private void IIIIIIII(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        float f4 = i / 2.0f;
        float f5 = i2 / 2.0f;
        float fHypot = (float) Math.hypot(f4, f5);
        for (int i3 = 0; i3 < 3; i3++) {
            float f6 = ((((f * f3) * 2.5f) + (i3 * 15.0f)) % 60.0f) / 60.0f;
            float f7 = f6 * fHypot * 0.85f;
            float f8 = (1.0f - f6) * f2 * 0.45f;
            if (f8 > 0.01f && f7 > 2.0f) {
                int iMethod_15363 = (int) (class_3532.method_15363(f8, 0.0f, 1.0f) * 255.0f);
                int i4 = (int) (12.0f * (1.0f + (f6 * 1.5f)));
                for (int i5 = 0; i5 < 16; i5++) {
                    double d = ((((double) i5) * 2.0d) * 3.141592653589793d) / ((double) 16);
                    double d2 = ((((double) (i5 + 1)) * 2.0d) * 3.141592653589793d) / ((double) 16);
                    int iCos = (int) (((double) f4) + (Math.cos(d) * ((double) f7)));
                    int iSin = (int) (((double) f5) + (Math.sin(d) * ((double) f7)));
                    int iCos2 = (int) (((double) f4) + (Math.cos(d2) * ((double) f7)));
                    int iSin2 = (int) (((double) f5) + (Math.sin(d2) * ((double) f7)));
                    class_332Var.method_25294(Math.min(iCos, iCos2) - (i4 / 2), Math.min(iSin, iSin2) - (i4 / 2), Math.max(iCos, iCos2) + (i4 / 2), Math.max(iSin, iSin2) + (i4 / 2), (iMethod_15363 << 24) | 14745599);
                }
            }
        }
    }

    private void IIIIIIIl(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        this.f128IIIIIIII.setSeed((long) (f * 1.8f * f3));
        int i3 = (int) (8.0f * f2);
        for (int i4 = 0; i4 < i3; i4++) {
            int iNextInt = this.f128IIIIIIII.nextInt(i2);
            int iNextInt2 = this.f128IIIIIIII.nextInt(12) + 2;
            int iNextFloat = (int) ((this.f128IIIIIIII.nextFloat() - 0.5f) * 40.0f * f2);
            class_332Var.method_25294(Math.max(0, iNextFloat), iNextInt, Math.min(i, i + iNextFloat), Math.min(i2, iNextInt + iNextInt2), (((int) (class_3532.method_15363(0.35f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | 16719936);
            class_332Var.method_25294(Math.max(0, -iNextFloat), iNextInt, Math.min(i, i - iNextFloat), Math.min(i2, iNextInt + iNextInt2), (((int) (class_3532.method_15363(0.25f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | 61695);
        }
        int i5 = (int) (5.0f * f2);
        for (int i6 = 0; i6 < i5; i6++) {
            int iNextInt3 = this.f128IIIIIIII.nextInt(i);
            int iNextInt4 = this.f128IIIIIIII.nextInt(i2);
            class_332Var.method_25294(iNextInt3, iNextInt4, Math.min(i, iNextInt3 + this.f128IIIIIIII.nextInt(60) + 10), Math.min(i2, iNextInt4 + this.f128IIIIIIII.nextInt(25) + 5), (((int) (class_3532.method_15363(0.4f * f2, 0.0f, 1.0f) * 255.0f)) << 24) | (this.f128IIIIIIII.nextBoolean() ? 16777215 : 1052688));
        }
    }

    private void IIIIIIlI(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        float f4 = i / 2.0f;
        float f5 = i2 / 2.0f;
        float fHypot = (float) Math.hypot(f4, f5);
        for (int i3 = 0; i3 < 24; i3++) {
            double d = ((((double) i3) * 2.0d) * 3.141592653589793d) / ((double) 24);
            float f6 = ((((f * f3) * 1.5f) + (i3 * 17.3f)) % 40.0f) / 40.0f;
            float f7 = (0.25f + (f6 * 0.75f)) * fHypot;
            float f8 = f7 + ((0.15f + (f6 * 0.25f)) * fHypot);
            int iMethod_15363 = (int) (class_3532.method_15363(NativeEngine.wrapDegrees(f6 * 3.1415927f) * f2 * 0.35f, 0.0f, 1.0f) * 255.0f);
            if (iMethod_15363 > 0) {
                int iCos = (int) (((double) f4) + (Math.cos(d) * ((double) f7)));
                int iSin = (int) (((double) f5) + (Math.sin(d) * ((double) f7)));
                int iCos2 = (int) (((double) f4) + (Math.cos(d) * ((double) f8)));
                int iSin2 = (int) (((double) f5) + (Math.sin(d) * ((double) f8)));
                class_332Var.method_25294(Math.min(iCos, iCos2) - 1, Math.min(iSin, iSin2) - 1, Math.max(iCos, iCos2) + 2, Math.max(iSin, iSin2) + 2, (iMethod_15363 << 24) | 13691135);
            }
        }
        float fMethod_15363 = class_3532.method_15363(0.35f * f2, 0.0f, 1.0f);
        if (fMethod_15363 > 0.01f) {
            class_332Var.method_25291(class_10799.field_56889, class_2960.method_60656(NativeEngine.s(8277)), 0, 0, 0.0f, 0.0f, i, i2, i, i2, class_9848.method_61318(fMethod_15363, 0.04f, 0.06f, 0.12f));
        }
    }

    private void IIIIIIll(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        int iMethod_15363 = (((int) (class_3532.method_15363(0.75f * f2, 0.0f, 0.95f) * 255.0f)) << 24) | 327688;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            if (i4 >= i) {
                break;
            }
            int i5 = (i / 20) + 1;
            int iMax = (int) Math.max(0.0f, (0.08f + (((((float) Math.sin((i4 * 0.02f) + (f * f3 * 0.1f))) * 0.04f) + (((float) Math.cos((i4 * 0.05f) - ((f * f3) * 0.15f))) * 0.03f)) * f2)) * i2);
            class_332Var.method_25294(i4, 0, i4 + i5, iMax, iMethod_15363);
            class_332Var.method_25294(i4, i2 - iMax, i4 + i5, i2, iMethod_15363);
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
            class_332Var.method_25294(0, i7, iMax2, i7 + i8, iMethod_15363);
            class_332Var.method_25294(i - iMax2, i7, i, i7 + i8, iMethod_15363);
            i6 = i7 + (i2 / 20);
        }
    }

    private void IIIIIlII(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        int iMin = (int) (Math.min(i, i2) * 0.35f * f2);
        if (iMin <= 0) {
            return;
        }
        int iMethod_15363 = (int) (class_3532.method_15363(0.55f * f2 * (0.85f + (0.15f * ((float) Math.sin(f * f3 * 0.08f)))), 0.0f, 0.85f) * 255.0f);
        int i3 = (iMethod_15363 << 24) | 14742783;
        int i4 = (iMethod_15363 << 24) | 8046029;
        for (int i5 = 0; i5 < 6; i5++) {
            int i6 = (iMin * (6 - i5)) / 6;
            int i7 = i5 % 2 == 0 ? i3 : i4;
            class_332Var.method_25294(0, 0, i6, i6 / 2, i7);
            class_332Var.method_25294(0, 0, i6 / 2, i6, i7);
            class_332Var.method_25294(i - i6, 0, i, i6 / 2, i7);
            class_332Var.method_25294(i - (i6 / 2), 0, i, i6, i7);
            class_332Var.method_25294(0, i2 - (i6 / 2), i6, i2, i7);
            class_332Var.method_25294(0, i2 - i6, i6 / 2, i2, i7);
            class_332Var.method_25294(i - i6, i2 - (i6 / 2), i, i2, i7);
            class_332Var.method_25294(i - (i6 / 2), i2 - i6, i, i2, i7);
        }
    }

    private void IIIIIlIl(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        float f4 = ((f * f3) * 0.12f) % 6.2831855f;
        float fMethod_15363 = class_3532.method_15363((0.4f + (0.4f * ((((float) Math.max(0.0d, Math.sin(f4))) * 0.6f) + (((float) Math.max(0.0d, Math.sin((f4 * 2.0f) + 0.5f))) * 0.4f)))) * f2, 0.0f, 0.95f);
        if (fMethod_15363 > 0.01f) {
            class_332Var.method_25291(class_10799.field_56889, class_2960.method_60656(NativeEngine.s(8277)), 0, 0, 0.0f, 0.0f, i, i2, i, i2, class_9848.method_61318(fMethod_15363, 0.65f, 0.02f, 0.02f));
        }
    }

    private void IIIIIllI(class_332 class_332Var, int i, int i2, float f, float f2, float f3) {
        int iMethod_15363 = (int) (class_3532.method_15363(0.22f * f2 * (0.85f + (0.15f * ((float) Math.sin(f * f3 * 0.4f)))), 0.0f, 0.6f) * 255.0f);
        if (iMethod_15363 <= 0) {
            return;
        }
        int i3 = (iMethod_15363 << 24) | 0;
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 >= i2) {
                return;
            }
            class_332Var.method_25294(0, i5, i, i5 + 3, i3);
            i4 = i5 + (3 * 2);
        }
    }
}
