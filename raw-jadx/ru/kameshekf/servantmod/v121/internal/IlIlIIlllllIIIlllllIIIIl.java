package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIlIIlllllIIIlllllIIIIl.class */
@Environment(EnvType.CLIENT)
public class IlIlIIlllllIIIlllllIIIIl {
    private static final IlIlIIlllllIIIlllllIIIIl IIIIIIII = new IlIlIIlllllIIIlllllIIIIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f46IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f47IIIIIIII = 0.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f48IIIIIIII = 0;
    private int IIIIIIIl = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f49IIIIIIIl = 1.0f;
    private int IIIIIIlI = 0;
    private int IIIIIIll = 0;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f50IIIIIIlI = 1.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private long f51IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private float f52IIIIIIll = 0.0f;
    private float IIIIIlII = 0.0f;
    private float IIIIIlIl = 0.0f;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private int f53IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private int f54IIIIIlIl = 0;

    public static IlIlIIlllllIIIlllllIIIIl IIIIIIII() {
        return IIIIIIII;
    }

    private IlIlIIlllllIIIlllllIIIIl() {
    }

    public synchronized void IIIIIIII(float f, int i, float f2, int i2, int i3, float f3) {
        this.f47IIIIIIII = Math.max(0.0f, f);
        this.f48IIIIIIII = Math.max(1, i);
        this.IIIIIIIl = 0;
        this.f49IIIIIIIl = f2 <= 0.0f ? 1.0f : f2;
        this.IIIIIIlI = i2;
        this.IIIIIIll = i3;
        this.f50IIIIIIlI = f3 <= 0.0f ? 1.0f : f3;
        this.f51IIIIIIII = System.currentTimeMillis() % 100000;
        this.f46IIIIIIII = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m60IIIIIIII() {
        this.f46IIIIIIII = false;
        this.f47IIIIIIII = 0.0f;
        this.IIIIIIIl = 0;
    }

    public synchronized void IIIIIIII(float f, int i) {
        this.IIIIIlII = f;
        this.IIIIIlIl = this.f52IIIIIIll;
        if (i > 0) {
            this.f53IIIIIlII = i;
            this.f54IIIIIlIl = 0;
        } else {
            this.f52IIIIIIll = f;
            this.f53IIIIIlII = 0;
            this.f54IIIIIlIl = 0;
        }
    }

    public synchronized void IIIIIIIl() {
        if (this.f46IIIIIIII) {
            this.IIIIIIIl++;
            if (this.IIIIIIIl >= this.f48IIIIIIII) {
                m60IIIIIIII();
            }
        }
        if (this.f53IIIIIlII > 0 && this.f54IIIIIlIl < this.f53IIIIIlII) {
            this.f54IIIIIlIl++;
            float f = this.f54IIIIIlIl / this.f53IIIIIlII;
            this.f52IIIIIIll = class_3532.method_16439(f * f * (3.0f - (2.0f * f)), this.IIIIIlIl, this.IIIIIlII);
        } else if (this.f53IIIIIlII > 0) {
            this.f52IIIIIIll = this.IIIIIlII;
            this.f53IIIIIlII = 0;
            this.f54IIIIIlIl = 0;
        }
    }

    public synchronized void IIIIIIII(class_4587 class_4587Var, float f) {
        float f2;
        if (IIIlIlll.IIIIIIII()) {
            float fExp = this.f52IIIIIIll;
            if (this.f53IIIIIlII > 0 && this.f54IIIIIlIl < this.f53IIIIIlII) {
                float fMethod_15363 = class_3532.method_15363((this.f54IIIIIlIl + f) / this.f53IIIIIlII, 0.0f, 1.0f);
                fExp = class_3532.method_16439(fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363)), this.IIIIIlIl, this.IIIIIlII);
            }
            float fSin = 0.0f;
            float fCos = 0.0f;
            float fSin2 = 0.0f;
            float fCos2 = 0.0f;
            float fSin3 = 0.0f;
            if (this.f46IIIIIIII && this.f48IIIIIIII > 0) {
                float fMethod_15364 = class_3532.method_15363((this.IIIIIIIl + f) / this.f48IIIIIIII, 0.0f, 1.0f);
                if (this.IIIIIIlI == 1) {
                    f2 = (1.0f - fMethod_15364) * (1.0f - fMethod_15364);
                } else {
                    f2 = this.IIIIIIlI == 2 ? 1.0f : 1.0f - fMethod_15364;
                }
                float f3 = this.f47IIIIIIII * f2;
                float f4 = (this.IIIIIIIl + f) * 0.8f * this.f49IIIIIIIl;
                if (this.IIIIIIll == 1) {
                    fSin = 0.0f + (((float) (Math.sin((((double) f4) * 3.7d) + this.f51IIIIIIII) + (Math.sin(((double) f4) * 7.9d) * 0.5d))) * f3 * 1.8f);
                    fCos = 0.0f + (((float) (Math.cos((((double) f4) * 4.1d) + (this.f51IIIIIIII * 1.3d)) + (Math.cos(((double) f4) * 8.3d) * 0.5d))) * f3 * 1.8f);
                    fExp += ((float) (Math.sin((((double) f4) * 5.3d) + (this.f51IIIIIIII * 2.1d)) + (Math.cos(((double) f4) * 9.7d) * 0.4d))) * f3 * this.f50IIIIIIlI * 1.5f;
                    fSin2 = 0.0f + (((float) Math.sin((((double) f4) * 6.2d) + this.f51IIIIIIII)) * f3 * 0.04f);
                    fCos2 = 0.0f + (((float) Math.cos((((double) f4) * 5.8d) + (this.f51IIIIIIII * 1.7d))) * f3 * 0.05f);
                    fSin3 = 0.0f + (((float) Math.sin((((double) f4) * 7.1d) + (this.f51IIIIIIII * 2.3d))) * f3 * 0.03f);
                } else if (this.IIIIIIll == 2) {
                    float fExp2 = (float) (Math.exp(((double) (-fMethod_15364)) * 5.0d) * Math.sin(((double) f4) * 3.0d));
                    fSin = 0.0f + (fExp2 * f3 * 3.0f);
                    fExp += ((float) (Math.exp(((double) (-fMethod_15364)) * 4.0d) * Math.cos(((double) f4) * 2.5d))) * f3 * this.f50IIIIIIlI * 2.0f;
                    fCos2 = 0.0f + (fExp2 * f3 * 0.08f);
                } else {
                    float fSin4 = (float) Math.sin((f4 * 1.5f) + this.f51IIIIIIII);
                    float fSin5 = ((float) Math.sin((f4 * 3.3f) + (this.f51IIIIIIII * 1.5f))) * 0.6f;
                    float fSin6 = ((float) Math.sin((f4 * 6.7f) + (this.f51IIIIIIII * 2.7f))) * 0.25f;
                    float fCos3 = (float) Math.cos((f4 * 1.7f) + (this.f51IIIIIIII * 0.7f));
                    float fCos4 = ((float) Math.cos((f4 * 3.1f) + (this.f51IIIIIIII * 1.9f))) * 0.6f;
                    fSin = 0.0f + ((fSin4 + fSin5 + fSin6) * f3 * 1.2f);
                    fCos = 0.0f + ((fCos3 + fCos4 + (((float) Math.cos((f4 * 5.9f) + (this.f51IIIIIIII * 3.1f))) * 0.25f)) * f3 * 1.0f);
                    fExp += ((fSin4 * fCos4) + fSin6) * f3 * this.f50IIIIIIlI * 1.2f;
                    fSin2 = 0.0f + (fCos3 * f3 * 0.03f);
                    fCos2 = 0.0f + (fSin4 * f3 * 0.04f);
                    fSin3 = 0.0f + (fCos4 * f3 * 0.02f);
                }
            }
            if (fSin2 != 0.0f || fCos2 != 0.0f || fSin3 != 0.0f) {
                class_4587Var.method_46416(fSin2, fCos2, fSin3);
            }
            if (fExp != 0.0f) {
                class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(fExp));
            }
            if (fSin != 0.0f) {
                class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(fSin));
            }
            if (fCos != 0.0f) {
                class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(fCos));
            }
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m61IIIIIIII() {
        return (!this.f46IIIIIIII && this.f52IIIIIIll == 0.0f && this.IIIIIlII == 0.0f) ? false : true;
    }
}
