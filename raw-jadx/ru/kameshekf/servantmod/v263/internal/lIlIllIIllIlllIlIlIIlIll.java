package ru.kameshekf.servantmod.v263.internal;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIlIllIIllIlllIlIlIIlIll.class */
public class lIlIllIIllIlllIlIlIIlIll {
    private static final lIlIllIIllIlllIlIlIIlIll IIIIIIII = new lIlIllIIllIlllIlIlIIlIll();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f221IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f222IIIIIIII = 0.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f223IIIIIIII = 0;
    private int IIIIIIIl = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f224IIIIIIIl = 1.0f;
    private int IIIIIIlI = 0;
    private int IIIIIIll = 0;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f225IIIIIIlI = 1.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private long f226IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private float f227IIIIIIll = 0.0f;
    private float IIIIIlII = 0.0f;
    private float IIIIIlIl = 0.0f;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private int f228IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private int f229IIIIIlIl = 0;

    public static lIlIllIIllIlllIlIlIIlIll IIIIIIII() {
        return IIIIIIII;
    }

    private lIlIllIIllIlllIlIlIIlIll() {
    }

    public synchronized void IIIIIIII(float f, int i, float f2, int i2, int i3, float f3) {
        this.f222IIIIIIII = Math.max(0.0f, f);
        this.f223IIIIIIII = Math.max(1, i);
        this.IIIIIIIl = 0;
        this.f224IIIIIIIl = f2 <= 0.0f ? 1.0f : f2;
        this.IIIIIIlI = i2;
        this.IIIIIIll = i3;
        this.f225IIIIIIlI = f3 <= 0.0f ? 1.0f : f3;
        this.f226IIIIIIII = System.currentTimeMillis() % 100000;
        this.f221IIIIIIII = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m242IIIIIIII() {
        this.f221IIIIIIII = false;
        this.f222IIIIIIII = 0.0f;
        this.IIIIIIIl = 0;
    }

    public synchronized void IIIIIIII(float f, int i) {
        this.IIIIIlII = f;
        this.IIIIIlIl = this.f227IIIIIIll;
        if (i > 0) {
            this.f228IIIIIlII = i;
            this.f229IIIIIlIl = 0;
        } else {
            this.f227IIIIIIll = f;
            this.f228IIIIIlII = 0;
            this.f229IIIIIlIl = 0;
        }
    }

    public synchronized void IIIIIIIl() {
        if (this.f221IIIIIIII) {
            this.IIIIIIIl++;
            if (this.IIIIIIIl >= this.f223IIIIIIII) {
                m242IIIIIIII();
            }
        }
        if (this.f228IIIIIlII > 0 && this.f229IIIIIlIl < this.f228IIIIIlII) {
            this.f229IIIIIlIl++;
            float f = this.f229IIIIIlIl / this.f228IIIIIlII;
            this.f227IIIIIIll = Mth.lerp(f * f * (3.0f - (2.0f * f)), this.IIIIIlIl, this.IIIIIlII);
        } else if (this.f228IIIIIlII > 0) {
            this.f227IIIIIIll = this.IIIIIlII;
            this.f228IIIIIlII = 0;
            this.f229IIIIIlIl = 0;
        }
    }

    public synchronized void IIIIIIII(PoseStack poseStack, float f) {
        float f2;
        if (IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            float fExp = this.f227IIIIIIll;
            if (this.f228IIIIIlII > 0 && this.f229IIIIIlIl < this.f228IIIIIlII) {
                float fClamp = Mth.clamp((this.f229IIIIIlIl + f) / this.f228IIIIIlII, 0.0f, 1.0f);
                fExp = Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.IIIIIlIl, this.IIIIIlII);
            }
            float fSin = 0.0f;
            float fCos = 0.0f;
            float fSin2 = 0.0f;
            float fCos2 = 0.0f;
            float fSin3 = 0.0f;
            if (this.f221IIIIIIII && this.f223IIIIIIII > 0) {
                float fClamp2 = Mth.clamp((this.IIIIIIIl + f) / this.f223IIIIIIII, 0.0f, 1.0f);
                if (this.IIIIIIlI == 1) {
                    f2 = (1.0f - fClamp2) * (1.0f - fClamp2);
                } else {
                    f2 = this.IIIIIIlI == 2 ? 1.0f : 1.0f - fClamp2;
                }
                float f3 = this.f222IIIIIIII * f2;
                float f4 = (this.IIIIIIIl + f) * 0.8f * this.f224IIIIIIIl;
                if (this.IIIIIIll == 1) {
                    fSin = 0.0f + (((float) (Math.sin((((double) f4) * 3.7d) + this.f226IIIIIIII) + (Math.sin(((double) f4) * 7.9d) * 0.5d))) * f3 * 1.8f);
                    fCos = 0.0f + (((float) (Math.cos((((double) f4) * 4.1d) + (this.f226IIIIIIII * 1.3d)) + (Math.cos(((double) f4) * 8.3d) * 0.5d))) * f3 * 1.8f);
                    fExp += ((float) (Math.sin((((double) f4) * 5.3d) + (this.f226IIIIIIII * 2.1d)) + (Math.cos(((double) f4) * 9.7d) * 0.4d))) * f3 * this.f225IIIIIIlI * 1.5f;
                    fSin2 = 0.0f + (((float) Math.sin((((double) f4) * 6.2d) + this.f226IIIIIIII)) * f3 * 0.04f);
                    fCos2 = 0.0f + (((float) Math.cos((((double) f4) * 5.8d) + (this.f226IIIIIIII * 1.7d))) * f3 * 0.05f);
                    fSin3 = 0.0f + (((float) Math.sin((((double) f4) * 7.1d) + (this.f226IIIIIIII * 2.3d))) * f3 * 0.03f);
                } else if (this.IIIIIIll == 2) {
                    float fExp2 = (float) (Math.exp(((double) (-fClamp2)) * 5.0d) * Math.sin(((double) f4) * 3.0d));
                    fSin = 0.0f + (fExp2 * f3 * 3.0f);
                    fExp += ((float) (Math.exp(((double) (-fClamp2)) * 4.0d) * Math.cos(((double) f4) * 2.5d))) * f3 * this.f225IIIIIIlI * 2.0f;
                    fCos2 = 0.0f + (fExp2 * f3 * 0.08f);
                } else {
                    float fSin4 = (float) Math.sin((f4 * 1.5f) + this.f226IIIIIIII);
                    float fSin5 = ((float) Math.sin((f4 * 3.3f) + (this.f226IIIIIIII * 1.5f))) * 0.6f;
                    float fSin6 = ((float) Math.sin((f4 * 6.7f) + (this.f226IIIIIIII * 2.7f))) * 0.25f;
                    float fCos3 = (float) Math.cos((f4 * 1.7f) + (this.f226IIIIIIII * 0.7f));
                    float fCos4 = ((float) Math.cos((f4 * 3.1f) + (this.f226IIIIIIII * 1.9f))) * 0.6f;
                    fSin = 0.0f + ((fSin4 + fSin5 + fSin6) * f3 * 1.2f);
                    fCos = 0.0f + ((fCos3 + fCos4 + (((float) Math.cos((f4 * 5.9f) + (this.f226IIIIIIII * 3.1f))) * 0.25f)) * f3 * 1.0f);
                    fExp += ((fSin4 * fCos4) + fSin6) * f3 * this.f225IIIIIIlI * 1.2f;
                    fSin2 = 0.0f + (fCos3 * f3 * 0.03f);
                    fCos2 = 0.0f + (fSin4 * f3 * 0.04f);
                    fSin3 = 0.0f + (fCos4 * f3 * 0.02f);
                }
            }
            if (fSin2 != 0.0f || fCos2 != 0.0f || fSin3 != 0.0f) {
                poseStack.translate(fSin2, fCos2, fSin3);
            }
            if (fExp != 0.0f) {
                poseStack.rotate(Axis.ZP.rotationDegrees(fExp));
            }
            if (fSin != 0.0f) {
                poseStack.rotate(Axis.XP.rotationDegrees(fSin));
            }
            if (fCos != 0.0f) {
                poseStack.rotate(Axis.YP.rotationDegrees(fCos));
            }
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m243IIIIIIII() {
        return (!this.f221IIIIIIII && this.f227IIIIIIll == 0.0f && this.IIIIIlII == 0.0f) ? false : true;
    }
}
