package ru.kameshekf.servantmod.client.mixin.v121;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_4184;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9922;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.DistortionEffectStateV121;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/WorldRendererMixin.class */
@Mixin({class_761.class})
@Environment(EnvType.CLIENT)
public abstract class WorldRendererMixin {

    @Shadow
    private class_9960 field_53081;

    @Inject(method = {"method_22710"}, at = {@At("HEAD")})
    private void servantmod$onRenderHead(class_9922 class_9922Var, class_9779 class_9779Var, boolean z, class_4184 class_4184Var, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean z2, CallbackInfo callbackInfo) {
        DistortionEffectStateV121.IIIIIIII().IIIIIIII(matrix4f, matrix4f2, class_4184Var);
    }

    @Inject(method = {"method_62200"}, at = {@At("RETURN")})
    private void servantmod$onRenderSky(class_9909 class_9909Var, class_4184 class_4184Var, GpuBufferSlice gpuBufferSlice, CallbackInfo callbackInfo) {
        DistortionEffectStateV121.IIIIIIII().IIIIIIII(class_9909Var, this.field_53081, class_4184Var);
    }
}
