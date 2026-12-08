package ru.kameshekf.servantmod.client.mixin.v263;

import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/WorldRendererMixin.class */
@Mixin({LevelRenderer.class})
public abstract class WorldRendererMixin {

    @Shadow
    private LevelTargetBundle targets;

    @Inject(method = {"render"}, at = {@At("HEAD")})
    private void servantmod$onRenderHead(GraphicsResourceAllocator graphicsResourceAllocator, boolean z, CameraRenderState cameraRenderState, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean z2, boolean z3, CallbackInfo callbackInfo) {
        Minecraft minecraft = Minecraft.getInstance();
        Camera cameraMainCamera = (minecraft == null || minecraft.gameRenderer == null) ? null : minecraft.gameRenderer.mainCamera();
        if (cameraRenderState != null) {
            DistortionManager.getInstance().updateMatrices(cameraRenderState.viewRotationMatrix, cameraRenderState.projectionMatrix, cameraMainCamera);
        }
    }

    @Inject(method = {"addSkyPass"}, at = {@At("RETURN")})
    private void servantmod$onRenderSky(FrameGraphBuilder frameGraphBuilder, CameraRenderState cameraRenderState, GpuBufferSlice gpuBufferSlice, CallbackInfo callbackInfo) {
        Minecraft minecraft = Minecraft.getInstance();
        DistortionManager.getInstance().renderSkyDistortion(frameGraphBuilder, this.targets, (minecraft == null || minecraft.gameRenderer == null) ? null : minecraft.gameRenderer.mainCamera());
    }
}
