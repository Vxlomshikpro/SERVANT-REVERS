package ru.kameshekf.servantmod.v263.client.shake;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/shake/CameraShakeManager.class */
public class CameraShakeManager {
    private static final CameraShakeManager INSTANCE = new CameraShakeManager();
    private boolean active = false;
    private float intensity = 0.0f;
    private int durationTicks = 0;
    private int elapsedTicks = 0;
    private float frequency = 1.0f;
    private int decayType = 0;
    private int shakeType = 0;
    private float rollIntensity = 1.0f;
    private long seed = 0;
    private float currentRoll = 0.0f;
    private float targetRoll = 0.0f;
    private float startRoll = 0.0f;
    private int rollTransitionTotalTicks = 0;
    private int rollTransitionElapsedTicks = 0;

    public static CameraShakeManager getInstance() {
        return INSTANCE;
    }

    private CameraShakeManager() {
    }

    public synchronized void startShake(float f, int i, float f2, int i2, int i3, float f3) {
        this.intensity = Math.max(0.0f, f);
        this.durationTicks = Math.max(1, i);
        this.elapsedTicks = 0;
        this.frequency = f2 <= 0.0f ? 1.0f : f2;
        this.decayType = i2;
        this.shakeType = i3;
        this.rollIntensity = f3 <= 0.0f ? 1.0f : f3;
        this.seed = System.currentTimeMillis() % 100000;
        this.active = true;
    }

    public synchronized void stopShake() {
        this.active = false;
        this.intensity = 0.0f;
        this.elapsedTicks = 0;
    }

    public synchronized void setStaticRoll(float f, int i) {
        this.targetRoll = f;
        this.startRoll = this.currentRoll;
        if (i <= 0) {
            this.currentRoll = f;
            this.rollTransitionTotalTicks = 0;
            this.rollTransitionElapsedTicks = 0;
        } else {
            this.rollTransitionTotalTicks = i;
            this.rollTransitionElapsedTicks = 0;
        }
    }

    public synchronized void tick() {
        if (this.active) {
            this.elapsedTicks++;
            if (this.elapsedTicks >= this.durationTicks) {
                stopShake();
            }
        }
        if (this.rollTransitionTotalTicks > 0 && this.rollTransitionElapsedTicks < this.rollTransitionTotalTicks) {
            this.rollTransitionElapsedTicks++;
            float f = this.rollTransitionElapsedTicks / this.rollTransitionTotalTicks;
            this.currentRoll = Mth.lerp(f * f * (3.0f - (2.0f * f)), this.startRoll, this.targetRoll);
        } else if (this.rollTransitionTotalTicks > 0) {
            this.currentRoll = this.targetRoll;
            this.rollTransitionTotalTicks = 0;
            this.rollTransitionElapsedTicks = 0;
        }
    }

    public synchronized void applyToMatrixStack(PoseStack poseStack, float f) {
        float f2;
        if (!ServerSafetyGuard.isAllowedServer()) {
            return;
        }
        float fExp = this.currentRoll;
        if (this.rollTransitionTotalTicks > 0 && this.rollTransitionElapsedTicks < this.rollTransitionTotalTicks) {
            float fClamp = Mth.clamp((this.rollTransitionElapsedTicks + f) / this.rollTransitionTotalTicks, 0.0f, 1.0f);
            fExp = Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.startRoll, this.targetRoll);
        }
        float f3 = 0.0f;
        float fCos = 0.0f;
        float fSin = 0.0f;
        float fCos2 = 0.0f;
        float fSin2 = 0.0f;
        if (this.active && this.durationTicks > 0) {
            float fClamp2 = Mth.clamp((this.elapsedTicks + f) / this.durationTicks, 0.0f, 1.0f);
            if (this.decayType == 1) {
                f2 = (1.0f - fClamp2) * (1.0f - fClamp2);
            } else if (this.decayType == 2) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f - fClamp2;
            }
            float f4 = this.intensity * f2;
            float f5 = (this.elapsedTicks + f) * 0.8f * this.frequency;
            if (this.shakeType == 1) {
                float fSin3 = (float) (Math.sin((((double) f5) * 3.7d) + this.seed) + (Math.sin(((double) f5) * 7.9d) * 0.5d));
                f3 = 0.0f + (fSin3 * f4 * 1.8f);
                fCos = 0.0f + (((float) (Math.cos((((double) f5) * 4.1d) + (this.seed * 1.3d)) + (Math.cos(((double) f5) * 8.3d) * 0.5d))) * f4 * 1.8f);
                fExp += ((float) (Math.sin((((double) f5) * 5.3d) + (this.seed * 2.1d)) + (Math.cos(((double) f5) * 9.7d) * 0.4d))) * f4 * this.rollIntensity * 1.5f;
                fSin = 0.0f + (((float) Math.sin((((double) f5) * 6.2d) + this.seed)) * f4 * 0.04f);
                fCos2 = 0.0f + (((float) Math.cos((((double) f5) * 5.8d) + (this.seed * 1.7d))) * f4 * 0.05f);
                fSin2 = 0.0f + (((float) Math.sin((((double) f5) * 7.1d) + (this.seed * 2.3d))) * f4 * 0.03f);
            } else if (this.shakeType == 2) {
                float fExp2 = (float) (Math.exp(((double) (-fClamp2)) * 5.0d) * Math.sin(((double) f5) * 3.0d));
                f3 = 0.0f + (fExp2 * f4 * 3.0f);
                fExp += ((float) (Math.exp(((double) (-fClamp2)) * 4.0d) * Math.cos(((double) f5) * 2.5d))) * f4 * this.rollIntensity * 2.0f;
                fCos2 = 0.0f + (fExp2 * f4 * 0.08f);
            } else {
                float fSin4 = (float) Math.sin((f5 * 1.5f) + this.seed);
                float fSin5 = ((float) Math.sin((f5 * 3.3f) + (this.seed * 1.5f))) * 0.6f;
                float fSin6 = ((float) Math.sin((f5 * 6.7f) + (this.seed * 2.7f))) * 0.25f;
                float fCos3 = (float) Math.cos((f5 * 1.7f) + (this.seed * 0.7f));
                float fCos4 = ((float) Math.cos((f5 * 3.1f) + (this.seed * 1.9f))) * 0.6f;
                f3 = 0.0f + ((fSin4 + fSin5 + fSin6) * f4 * 1.2f);
                fCos = 0.0f + ((fCos3 + fCos4 + (((float) Math.cos((f5 * 5.9f) + (this.seed * 3.1f))) * 0.25f)) * f4 * 1.0f);
                fExp += ((fSin4 * fCos4) + fSin6) * f4 * this.rollIntensity * 1.2f;
                fSin = 0.0f + (fCos3 * f4 * 0.03f);
                fCos2 = 0.0f + (fSin4 * f4 * 0.04f);
                fSin2 = 0.0f + (fCos4 * f4 * 0.02f);
            }
        }
        if (fSin != 0.0f || fCos2 != 0.0f || fSin2 != 0.0f) {
            poseStack.translate(fSin, fCos2, fSin2);
        }
        if (fExp != 0.0f) {
            poseStack.rotate(Axis.ZP.rotationDegrees(fExp));
        }
        if (f3 != 0.0f) {
            poseStack.rotate(Axis.XP.rotationDegrees(f3));
        }
        if (fCos != 0.0f) {
            poseStack.rotate(Axis.YP.rotationDegrees(fCos));
        }
    }

    public boolean isActive() {
        return (!this.active && this.currentRoll == 0.0f && this.targetRoll == 0.0f) ? false : true;
    }
}
