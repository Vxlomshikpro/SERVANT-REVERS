package ru.kameshekf.servantmod.v263.internal;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIllIIllIIlllIIIlllIIIII.class */
public class lIllIIllIIlllIIIlllIIIII {
    private static final lIllIIllIIlllIIIlllIIIII IIIIIIII = new lIllIIllIIlllIIIlllIIIII();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f230IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f231IIIIIIII = 16777215;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f232IIIIIIII = 0.8f;
    private int IIIIIIIl = 5;
    private int IIIIIIlI = 10;
    private int IIIIIIll = 20;
    private int IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private boolean f233IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f234IIIIIIIl = 0.12f;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f235IIIIIIlI = 0.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private float f236IIIIIIll = 0.0f;
    private int IIIIIlIl = 0;
    private int IIIIIllI = 0;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private boolean f237IIIIIIlI = false;
    private int IIIIIlll = 16766720;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private float f238IIIIIlII = 0.6f;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private float f239IIIIIlIl = 0.25f;

    /* JADX INFO: renamed from: IIIIIllI, reason: collision with other field name */
    private float f240IIIIIllI = 1.0f;
    private int IIIIlIII = 0;
    private int IIIIlIIl = 0;

    public static lIllIIllIIlllIIIlllIIIII IIIIIIII() {
        return IIIIIIII;
    }

    private lIllIIllIIlllIIIlllIIIII() {
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, int i4, int i5, int i6) {
        this.f231IIIIIIII = ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255);
        this.f232IIIIIIII = Mth.clamp(f, 0.0f, 1.0f);
        this.IIIIIIIl = Math.max(0, i4);
        this.IIIIIIlI = Math.max(0, i5);
        this.IIIIIIll = Math.max(1, i6);
        this.IIIIIlII = 0;
        this.f230IIIIIIII = true;
    }

    public synchronized void IIIIIIII(boolean z, float f, int i) {
        this.f233IIIIIIIl = z;
        this.f234IIIIIIIl = z ? Mth.clamp(f, 0.02f, 0.35f) : 0.0f;
        this.f235IIIIIIlI = this.f236IIIIIIll;
        if (i > 0) {
            this.IIIIIlIl = i;
            this.IIIIIllI = 0;
        } else {
            this.f236IIIIIIll = this.f234IIIIIIIl;
            this.IIIIIlIl = 0;
            this.IIIIIllI = 0;
        }
    }

    public synchronized void IIIIIIII(boolean z, int i, int i2, int i3, float f, float f2, float f3, int i4) {
        this.f237IIIIIIlI = z;
        if (z) {
            this.IIIIIlll = ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255);
            this.f238IIIIIlII = Mth.clamp(f, 0.0f, 1.0f);
            this.f239IIIIIlIl = Mth.clamp(f2, 0.05f, 0.5f);
            this.f240IIIIIllI = f3;
            this.IIIIlIII = i4;
            this.IIIIlIIl = 0;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m245IIIIIIII() {
        this.f237IIIIIIlI = false;
        this.IIIIlIII = 0;
        this.IIIIlIIl = 0;
    }

    public synchronized void IIIIIIIl() {
        if (this.f230IIIIIIII) {
            this.IIIIIlII++;
            if (this.IIIIIlII >= this.IIIIIIIl + this.IIIIIIlI + this.IIIIIIll) {
                this.f230IIIIIIII = false;
            }
        }
        if (this.IIIIIlIl > 0 && this.IIIIIllI < this.IIIIIlIl) {
            this.IIIIIllI++;
            float f = this.IIIIIllI / this.IIIIIlIl;
            this.f236IIIIIIll = Mth.lerp(f * f * (3.0f - (2.0f * f)), this.f235IIIIIIlI, this.f234IIIIIIIl);
        } else if (this.IIIIIlIl > 0) {
            this.f236IIIIIIll = this.f234IIIIIIIl;
            this.IIIIIlIl = 0;
            this.IIIIIllI = 0;
        }
        if (!this.f237IIIIIIlI || this.IIIIlIII <= 0) {
            return;
        }
        this.IIIIlIIl++;
        if (this.IIIIlIIl >= this.IIIIlIII) {
            m245IIIIIIII();
        }
    }

    public synchronized void IIIIIIII(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        float fClamp;
        if (IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            int iGuiWidth = guiGraphicsExtractor.guiWidth();
            int iGuiHeight = guiGraphicsExtractor.guiHeight();
            if (this.f230IIIIIIII) {
                float gameTimeDeltaPartialTick = this.IIIIIlII + deltaTracker.getGameTimeDeltaPartialTick(false);
                if (this.IIIIIIIl <= 0 || gameTimeDeltaPartialTick >= this.IIIIIIIl) {
                    fClamp = gameTimeDeltaPartialTick < ((float) (this.IIIIIIIl + this.IIIIIIlI)) ? this.f232IIIIIIII : (1.0f - Mth.clamp((gameTimeDeltaPartialTick - (this.IIIIIIIl + this.IIIIIIlI)) / this.IIIIIIll, 0.0f, 1.0f)) * this.f232IIIIIIII;
                } else {
                    fClamp = (gameTimeDeltaPartialTick / this.IIIIIIIl) * this.f232IIIIIIII;
                }
                int iClamp = (int) (Mth.clamp(fClamp, 0.0f, 1.0f) * 255.0f);
                if (iClamp > 0) {
                    guiGraphicsExtractor.fill(0, 0, iGuiWidth, iGuiHeight, (iClamp << 24) | this.f231IIIIIIII);
                }
            }
            if (this.f237IIIIIIlI) {
                float gameTimeDeltaPartialTick2 = deltaTracker.getGameTimeDeltaPartialTick(false);
                float fSin = this.f238IIIIIlII;
                if (this.f240IIIIIllI > 0.0f) {
                    fSin *= 0.7f + (0.3f * ((float) Math.sin((this.IIIIlIIl + gameTimeDeltaPartialTick2) * 0.15f * this.f240IIIIIllI)));
                }
                float fClamp2 = Mth.clamp(fSin, 0.0f, 1.0f);
                if (fClamp2 > 0.01f) {
                    guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, Identifier.withDefaultNamespace(NativeEngine.s(12454)), 0, 0, 0.0f, 0.0f, iGuiWidth, iGuiHeight, iGuiWidth, iGuiHeight, ARGB.colorFromFloat(fClamp2, ((this.IIIIIlll >> 16) & 255) / 255.0f, ((this.IIIIIlll >> 8) & 255) / 255.0f, (this.IIIIIlll & 255) / 255.0f));
                }
            }
            float fLerp = this.f236IIIIIIll;
            if (this.IIIIIlIl > 0 && this.IIIIIllI < this.IIIIIlIl) {
                float fClamp3 = Mth.clamp((this.IIIIIllI + deltaTracker.getGameTimeDeltaPartialTick(false)) / this.IIIIIlIl, 0.0f, 1.0f);
                fLerp = Mth.lerp(fClamp3 * fClamp3 * (3.0f - (2.0f * fClamp3)), this.f235IIIIIIlI, this.f234IIIIIIIl);
            }
            if (fLerp > 0.001f) {
                int i = (int) (iGuiHeight * fLerp);
                guiGraphicsExtractor.fill(0, 0, iGuiWidth, i, -16777216);
                guiGraphicsExtractor.fill(0, iGuiHeight - i, iGuiWidth, iGuiHeight, -16777216);
            }
        }
    }

    public synchronized void IIIIIIII(int i) {
        this.f230IIIIIIII = false;
        m245IIIIIIII();
        IIIIIIII(false, 0.0f, i);
    }
}
