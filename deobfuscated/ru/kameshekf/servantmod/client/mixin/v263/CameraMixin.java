package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneCameraManager;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/CameraMixin.class */
@Mixin({Camera.class})
public abstract class CameraMixin {

    @Shadow
    private boolean detached;

    @Shadow
    protected abstract void setPosition(double d, double d2, double d3);

    @Shadow
    protected abstract void setRotation(float f, float f2);

    @Inject(method = {"alignWithEntity"}, at = {@At("RETURN")})
    private void servantmod$overrideCamera(float f, CallbackInfo callbackInfo) {
        if (CutsceneCameraManager.getInstance().isOverrideActive()) {
            this.detached = CutsceneCameraManager.getInstance().isThirdPerson();
            double camX = CutsceneCameraManager.getInstance().getCamX();
            double camY = CutsceneCameraManager.getInstance().getCamY();
            double camZ = CutsceneCameraManager.getInstance().getCamZ();
            float yaw = CutsceneCameraManager.getInstance().getYaw();
            float pitch = CutsceneCameraManager.getInstance().getPitch();
            setPosition(camX, camY, camZ);
            setRotation(yaw, pitch);
        }
    }

    @Inject(method = {"calculateFov"}, at = {@At("RETURN")}, cancellable = true)
    private void servantmod$applyFovDistortion(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        float fovMultiplier = DistortionManager.getInstance().getFovMultiplier(f);
        if (fovMultiplier != 1.0f) {
            callbackInfoReturnable.setReturnValue(Float.valueOf(((Float) callbackInfoReturnable.getReturnValue()).floatValue() * fovMultiplier));
        }
    }
}
