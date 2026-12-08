package ru.kameshekf.servantmod.client.mixin.v263;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.distortion.PostProcessorBridge;
import ru.kameshekf.servantmod.v263.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v263.client.shake.CameraShakeManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/GameRendererMixin.class */
@Mixin({GameRenderer.class})
public abstract class GameRendererMixin implements PostProcessorBridge {

    @Shadow
    private Identifier spectatedEntityPostEffect;

    @Shadow
    private boolean spectatedEntityEffectActive;

    @Unique
    private boolean servantmod$ownsPostEffect;

    @Shadow
    public abstract void clearSpectatedEntityPostEffect();

    @Inject(method = {"checkEntityPostEffect"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$preservePostEffectOnCameraChange(Entity entity, CallbackInfo callbackInfo) {
        if (this.servantmod$ownsPostEffect) {
            callbackInfo.cancel();
        }
    }

    @Override // ru.kameshekf.servantmod.v263.client.distortion.PostProcessorBridge
    public float servantmod$callGetFov(Camera camera, float f, boolean z) {
        if (camera != null) {
            return camera.getFov();
        }
        return 70.0f;
    }

    @Inject(method = {"render"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;renderLevel()V", shift = At.Shift.AFTER)})
    private void servantmod$afterRenderWorld(CallbackInfo callbackInfo) {
        try {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft != null) {
                NativeEngine.update(minecraft.getDeltaTracker());
            }
        } catch (Throwable th) {
        }
    }

    @Inject(method = {"bobHurt"}, at = {@At("RETURN")})
    private void servantmod$applyCameraShake(CameraRenderState cameraRenderState, PoseStack poseStack, CallbackInfo callbackInfo) {
        CameraShakeManager.getInstance().applyToMatrixStack(poseStack, cameraRenderState != null ? cameraRenderState.cameraEntityPartialTicks : 0.0f);
    }

    @Override // ru.kameshekf.servantmod.v263.client.distortion.PostProcessorBridge
    public void servantmod$setPostEffect(Identifier identifier) {
        this.servantmod$ownsPostEffect = identifier != null;
        if (identifier == null) {
            clearSpectatedEntityPostEffect();
        } else {
            this.spectatedEntityPostEffect = identifier;
            this.spectatedEntityEffectActive = true;
        }
    }

    @Override // ru.kameshekf.servantmod.v263.client.distortion.PostProcessorBridge
    public void servantmod$clearPostEffect() {
        this.servantmod$ownsPostEffect = false;
        clearSpectatedEntityPostEffect();
    }
}
