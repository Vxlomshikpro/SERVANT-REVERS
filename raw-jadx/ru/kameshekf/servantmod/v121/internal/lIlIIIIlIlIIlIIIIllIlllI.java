package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_9779;
import net.minecraft.class_9848;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIlIIIIlIlIIlIIIIllIlllI.class */
@Environment(EnvType.CLIENT)
public class lIlIIIIlIlIIlIIIIllIlllI {
    private static final lIlIIIIlIlIIlIIIIllIlllI IIIIIIII = new lIlIIIIlIlIIlIIIIllIlllI();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f114IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f115IIIIIIII = 16777215;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f116IIIIIIII = 0.8f;
    private int IIIIIIIl = 5;
    private int IIIIIIlI = 10;
    private int IIIIIIll = 20;
    private int IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private boolean f117IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f118IIIIIIIl = 0.12f;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f119IIIIIIlI = 0.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private float f120IIIIIIll = 0.0f;
    private int IIIIIlIl = 0;
    private int IIIIIllI = 0;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private boolean f121IIIIIIlI = false;
    private int IIIIIlll = 16766720;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private float f122IIIIIlII = 0.6f;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private float f123IIIIIlIl = 0.25f;

    /* JADX INFO: renamed from: IIIIIllI, reason: collision with other field name */
    private float f124IIIIIllI = 1.0f;
    private int IIIIlIII = 0;
    private int IIIIlIIl = 0;

    public static lIlIIIIlIlIIlIIIIllIlllI IIIIIIII() {
        return IIIIIIII;
    }

    private lIlIIIIlIlIIlIIIIllIlllI() {
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, int i4, int i5, int i6) {
        this.f115IIIIIIII = ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255);
        this.f116IIIIIIII = class_3532.method_15363(f, 0.0f, 1.0f);
        this.IIIIIIIl = Math.max(0, i4);
        this.IIIIIIlI = Math.max(0, i5);
        this.IIIIIIll = Math.max(1, i6);
        this.IIIIIlII = 0;
        this.f114IIIIIIII = true;
    }

    public synchronized void IIIIIIII(boolean z, float f, int i) {
        this.f117IIIIIIIl = z;
        this.f118IIIIIIIl = z ? class_3532.method_15363(f, 0.02f, 0.35f) : 0.0f;
        this.f119IIIIIIlI = this.f120IIIIIIll;
        if (i > 0) {
            this.IIIIIlIl = i;
            this.IIIIIllI = 0;
        } else {
            this.f120IIIIIIll = this.f118IIIIIIIl;
            this.IIIIIlIl = 0;
            this.IIIIIllI = 0;
        }
    }

    public synchronized void IIIIIIII(boolean z, int i, int i2, int i3, float f, float f2, float f3, int i4) {
        this.f121IIIIIIlI = z;
        if (z) {
            this.IIIIIlll = ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255);
            this.f122IIIIIlII = class_3532.method_15363(f, 0.0f, 1.0f);
            this.f123IIIIIlIl = class_3532.method_15363(f2, 0.05f, 0.5f);
            this.f124IIIIIllI = f3;
            this.IIIIlIII = i4;
            this.IIIIlIIl = 0;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m101IIIIIIII() {
        this.f121IIIIIIlI = false;
        this.IIIIlIII = 0;
        this.IIIIlIIl = 0;
    }

    public synchronized void IIIIIIIl() {
        if (this.f114IIIIIIII) {
            this.IIIIIlII++;
            if (this.IIIIIlII >= this.IIIIIIIl + this.IIIIIIlI + this.IIIIIIll) {
                this.f114IIIIIIII = false;
            }
        }
        if (this.IIIIIlIl > 0 && this.IIIIIllI < this.IIIIIlIl) {
            this.IIIIIllI++;
            float f = this.IIIIIllI / this.IIIIIlIl;
            this.f120IIIIIIll = class_3532.method_16439(f * f * (3.0f - (2.0f * f)), this.f119IIIIIIlI, this.f118IIIIIIIl);
        } else if (this.IIIIIlIl > 0) {
            this.f120IIIIIIll = this.f118IIIIIIIl;
            this.IIIIIlIl = 0;
            this.IIIIIllI = 0;
        }
        if (!this.f121IIIIIIlI || this.IIIIlIII <= 0) {
            return;
        }
        this.IIIIlIIl++;
        if (this.IIIIlIIl >= this.IIIIlIII) {
            m101IIIIIIII();
        }
    }

    public synchronized void IIIIIIII(class_332 class_332Var, class_9779 class_9779Var) {
        float fMethod_15363;
        if (IIIlIlll.IIIIIIII()) {
            int iMethod_51421 = class_332Var.method_51421();
            int iMethod_51443 = class_332Var.method_51443();
            if (this.f114IIIIIIII) {
                float fMethod_60637 = this.IIIIIlII + class_9779Var.method_60637(false);
                if (this.IIIIIIIl <= 0 || fMethod_60637 >= this.IIIIIIIl) {
                    fMethod_15363 = fMethod_60637 < ((float) (this.IIIIIIIl + this.IIIIIIlI)) ? this.f116IIIIIIII : (1.0f - class_3532.method_15363((fMethod_60637 - (this.IIIIIIIl + this.IIIIIIlI)) / this.IIIIIIll, 0.0f, 1.0f)) * this.f116IIIIIIII;
                } else {
                    fMethod_15363 = (fMethod_60637 / this.IIIIIIIl) * this.f116IIIIIIII;
                }
                int iMethod_15363 = (int) (class_3532.method_15363(fMethod_15363, 0.0f, 1.0f) * 255.0f);
                if (iMethod_15363 > 0) {
                    class_332Var.method_25294(0, 0, iMethod_51421, iMethod_51443, (iMethod_15363 << 24) | this.f115IIIIIIII);
                }
            }
            if (this.f121IIIIIIlI) {
                float fMethod_60638 = class_9779Var.method_60637(false);
                float fSin = this.f122IIIIIlII;
                if (this.f124IIIIIllI > 0.0f) {
                    fSin *= 0.7f + (0.3f * ((float) Math.sin((this.IIIIlIIl + fMethod_60638) * 0.15f * this.f124IIIIIllI)));
                }
                float fMethod_15364 = class_3532.method_15363(fSin, 0.0f, 1.0f);
                if (fMethod_15364 > 0.01f) {
                    class_332Var.method_25291(class_10799.field_56889, class_2960.method_60656(NativeEngine.s(8277)), 0, 0, 0.0f, 0.0f, iMethod_51421, iMethod_51443, iMethod_51421, iMethod_51443, class_9848.method_61318(fMethod_15364, ((this.IIIIIlll >> 16) & 255) / 255.0f, ((this.IIIIIlll >> 8) & 255) / 255.0f, (this.IIIIIlll & 255) / 255.0f));
                }
            }
            float fMethod_16439 = this.f120IIIIIIll;
            if (this.IIIIIlIl > 0 && this.IIIIIllI < this.IIIIIlIl) {
                float fMethod_15365 = class_3532.method_15363((this.IIIIIllI + class_9779Var.method_60637(false)) / this.IIIIIlIl, 0.0f, 1.0f);
                fMethod_16439 = class_3532.method_16439(fMethod_15365 * fMethod_15365 * (3.0f - (2.0f * fMethod_15365)), this.f119IIIIIIlI, this.f118IIIIIIIl);
            }
            if (fMethod_16439 > 0.001f) {
                int i = (int) (iMethod_51443 * fMethod_16439);
                class_332Var.method_25294(0, 0, iMethod_51421, i, -16777216);
                class_332Var.method_25294(0, iMethod_51443 - i, iMethod_51421, iMethod_51443, -16777216);
            }
        }
    }

    public synchronized void IIIIIIII(int i) {
        this.f114IIIIIIII = false;
        m101IIIIIIII();
        IIIIIIII(false, 0.0f, i);
    }
}
