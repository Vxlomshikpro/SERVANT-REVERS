package ru.kameshekf.servantmod.client.mixin.v121;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_283;
import net.minecraft.class_9909;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.DistortionEffectStateV121;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/PostEffectPassMixin.class */
@Mixin({class_283.class})
@Environment(EnvType.CLIENT)
public abstract class PostEffectPassMixin {

    @Shadow
    @Final
    private Map<String, GpuBuffer> field_60123;

    @Shadow
    @Final
    private RenderPipeline field_56811;

    @Inject(method = {"method_62255"}, at = {@At("HEAD")})
    private void servantmod$onRenderPass(class_9909 class_9909Var, Map<?, ?> map, GpuBufferSlice gpuBufferSlice, CallbackInfo callbackInfo) {
        DistortionEffectStateV121.IIIIIIII().IIIIIIII(this.field_56811, this.field_60123);
    }
}
