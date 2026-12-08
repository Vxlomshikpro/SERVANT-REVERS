package ru.kameshekf.servantmod.v263.client.overlay;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/overlay/CinematicOverlayManager.class */
public class CinematicOverlayManager {
    private static final CinematicOverlayManager INSTANCE = new CinematicOverlayManager();
    private boolean flashActive = false;
    private int flashColor = 16777215;
    private float maxAlpha = 0.8f;
    private int fadeInTicks = 5;
    private int stayTicks = 10;
    private int fadeOutTicks = 20;
    private int flashElapsedTicks = 0;
    private boolean cinemaEnabled = false;
    private float targetHeightPercent = 0.12f;
    private float startHeightPercent = 0.0f;
    private float currentHeightPercent = 0.0f;
    private int cinemaTransitionTotalTicks = 0;
    private int cinemaTransitionElapsedTicks = 0;
    private boolean auraActive = false;
    private int auraColor = 16766720;
    private float auraIntensity = 0.6f;
    private float auraDepth = 0.25f;
    private float auraPulseSpeed = 1.0f;
    private int auraDurationTicks = 0;
    private int auraElapsedTicks = 0;

    public static CinematicOverlayManager getInstance() {
        return INSTANCE;
    }

    private CinematicOverlayManager() {
    }

    public synchronized void startFlash(int i, int i2, int i3, float f, int i4, int i5, int i6) {
        this.flashColor = ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255);
        this.maxAlpha = Mth.clamp(f, 0.0f, 1.0f);
        this.fadeInTicks = Math.max(0, i4);
        this.stayTicks = Math.max(0, i5);
        this.fadeOutTicks = Math.max(1, i6);
        this.flashElapsedTicks = 0;
        this.flashActive = true;
    }

    public synchronized void setCinemaBars(boolean z, float f, int i) {
        this.cinemaEnabled = z;
        this.targetHeightPercent = z ? Mth.clamp(f, 0.02f, 0.35f) : 0.0f;
        this.startHeightPercent = this.currentHeightPercent;
        if (i <= 0) {
            this.currentHeightPercent = this.targetHeightPercent;
            this.cinemaTransitionTotalTicks = 0;
            this.cinemaTransitionElapsedTicks = 0;
        } else {
            this.cinemaTransitionTotalTicks = i;
            this.cinemaTransitionElapsedTicks = 0;
        }
    }

    public synchronized void setAuraGlow(boolean z, int i, int i2, int i3, float f, float f2, float f3, int i4) {
        this.auraActive = z;
        if (z) {
            this.auraColor = ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255);
            this.auraIntensity = Mth.clamp(f, 0.0f, 1.0f);
            this.auraDepth = Mth.clamp(f2, 0.05f, 0.5f);
            this.auraPulseSpeed = f3;
            this.auraDurationTicks = i4;
            this.auraElapsedTicks = 0;
        }
    }

    public synchronized void resetAuraGlow() {
        this.auraActive = false;
        this.auraDurationTicks = 0;
        this.auraElapsedTicks = 0;
    }

    public synchronized void tick() {
        if (this.flashActive) {
            this.flashElapsedTicks++;
            if (this.flashElapsedTicks >= this.fadeInTicks + this.stayTicks + this.fadeOutTicks) {
                this.flashActive = false;
            }
        }
        if (this.cinemaTransitionTotalTicks > 0 && this.cinemaTransitionElapsedTicks < this.cinemaTransitionTotalTicks) {
            this.cinemaTransitionElapsedTicks++;
            float f = this.cinemaTransitionElapsedTicks / this.cinemaTransitionTotalTicks;
            this.currentHeightPercent = Mth.lerp(f * f * (3.0f - (2.0f * f)), this.startHeightPercent, this.targetHeightPercent);
        } else if (this.cinemaTransitionTotalTicks > 0) {
            this.currentHeightPercent = this.targetHeightPercent;
            this.cinemaTransitionTotalTicks = 0;
            this.cinemaTransitionElapsedTicks = 0;
        }
        if (this.auraActive && this.auraDurationTicks > 0) {
            this.auraElapsedTicks++;
            if (this.auraElapsedTicks >= this.auraDurationTicks) {
                resetAuraGlow();
            }
        }
    }

    public synchronized void render(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        float fClamp;
        if (ServerSafetyGuard.isAllowedServer()) {
            int iGuiWidth = guiGraphicsExtractor.guiWidth();
            int iGuiHeight = guiGraphicsExtractor.guiHeight();
            if (this.flashActive) {
                float gameTimeDeltaPartialTick = this.flashElapsedTicks + deltaTracker.getGameTimeDeltaPartialTick(false);
                if (this.fadeInTicks > 0 && gameTimeDeltaPartialTick < this.fadeInTicks) {
                    fClamp = (gameTimeDeltaPartialTick / this.fadeInTicks) * this.maxAlpha;
                } else if (gameTimeDeltaPartialTick < this.fadeInTicks + this.stayTicks) {
                    fClamp = this.maxAlpha;
                } else {
                    fClamp = (1.0f - Mth.clamp((gameTimeDeltaPartialTick - (this.fadeInTicks + this.stayTicks)) / this.fadeOutTicks, 0.0f, 1.0f)) * this.maxAlpha;
                }
                int iClamp = (int) (Mth.clamp(fClamp, 0.0f, 1.0f) * 255.0f);
                if (iClamp > 0) {
                    guiGraphicsExtractor.fill(0, 0, iGuiWidth, iGuiHeight, (iClamp << 24) | this.flashColor);
                }
            }
            if (this.auraActive) {
                float gameTimeDeltaPartialTick2 = deltaTracker.getGameTimeDeltaPartialTick(false);
                float fSin = this.auraIntensity;
                if (this.auraPulseSpeed > 0.0f) {
                    fSin *= 0.7f + (0.3f * ((float) Math.sin((this.auraElapsedTicks + gameTimeDeltaPartialTick2) * 0.15f * this.auraPulseSpeed)));
                }
                float fClamp2 = Mth.clamp(fSin, 0.0f, 1.0f);
                if (fClamp2 > 0.01f) {
                    guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, Identifier.withDefaultNamespace("textures/misc/vignette.png"), 0, 0, 0.0f, 0.0f, iGuiWidth, iGuiHeight, iGuiWidth, iGuiHeight, ARGB.colorFromFloat(fClamp2, ((this.auraColor >> 16) & 255) / 255.0f, ((this.auraColor >> 8) & 255) / 255.0f, (this.auraColor & 255) / 255.0f));
                }
            }
            float fLerp = this.currentHeightPercent;
            if (this.cinemaTransitionTotalTicks > 0 && this.cinemaTransitionElapsedTicks < this.cinemaTransitionTotalTicks) {
                float fClamp3 = Mth.clamp((this.cinemaTransitionElapsedTicks + deltaTracker.getGameTimeDeltaPartialTick(false)) / this.cinemaTransitionTotalTicks, 0.0f, 1.0f);
                fLerp = Mth.lerp(fClamp3 * fClamp3 * (3.0f - (2.0f * fClamp3)), this.startHeightPercent, this.targetHeightPercent);
            }
            if (fLerp > 0.001f) {
                int i = (int) (iGuiHeight * fLerp);
                guiGraphicsExtractor.fill(0, 0, iGuiWidth, i, -16777216);
                guiGraphicsExtractor.fill(0, iGuiHeight - i, iGuiWidth, iGuiHeight, -16777216);
            }
        }
    }

    public synchronized void resetAll(int i) {
        this.flashActive = false;
        resetAuraGlow();
        setCinemaBars(false, 0.0f, i);
    }
}
