package ru.kameshekf.servantmod.client.mixin.v263;

import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.Map;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/PostEffectPassMixin.class */
@Mixin({PostPass.class})
public abstract class PostEffectPassMixin {

    @Shadow
    @Final
    private Map<String, GpuBuffer> customUniforms;

    @Shadow
    @Final
    private RenderPipeline pipeline;

    @Inject(method = {"addToFrame"}, at = {@At("HEAD")})
    private void servantmod$onRenderPass(FrameGraphBuilder frameGraphBuilder, Map<?, ?> map, GpuBufferSlice gpuBufferSlice, CallbackInfo callbackInfo) {
        DistortionManager.getInstance().updatePassUniforms(this.pipeline, this.customUniforms);
    }
}
