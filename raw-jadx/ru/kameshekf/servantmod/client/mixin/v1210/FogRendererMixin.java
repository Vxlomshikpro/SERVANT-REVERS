package ru.kameshekf.servantmod.client.mixin.v1210;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_758;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.internal.lIIllIlIIlIIIlIlIIIlIIIl;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v1210/FogRendererMixin.class */
@Mixin({class_758.class})
@Environment(EnvType.CLIENT)
public class FogRendererMixin {
    @Inject(method = {"method_62185"}, at = {@At("RETURN")}, cancellable = true)
    private void servantmod$overrideFogColor(class_4184 class_4184Var, float f, class_638 class_638Var, int i, float f2, boolean z, CallbackInfoReturnable<Vector4f> callbackInfoReturnable) {
        if (lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().m98IIIIIIIl()) {
            callbackInfoReturnable.setReturnValue(lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().IIIIIIII(f));
        }
    }

    @Inject(method = {"method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$overrideFogBuffer(ByteBuffer byteBuffer, int i, Vector4f vector4f, float f, float f2, float f3, float f4, float f5, float f6, CallbackInfo callbackInfo) {
        if (lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().m98IIIIIIIl()) {
            float fMethod_60637 = class_310.method_1551().method_61966().method_60637(false);
            Vector4f vector4fIIIIIIII = lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().IIIIIIII(fMethod_60637);
            float fM99IIIIIIII = lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().m99IIIIIIII(fMethod_60637);
            float fIIIIIIIl = lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().IIIIIIIl(fMethod_60637);
            byteBuffer.position(i);
            Std140Builder.intoBuffer(byteBuffer).putVec4(vector4fIIIIIIII).putFloat(fM99IIIIIIII).putFloat(fIIIIIIIl).putFloat(fM99IIIIIIII).putFloat(fIIIIIIIl).putFloat(fIIIIIIIl).putFloat(fIIIIIIIl);
            callbackInfo.cancel();
        }
    }
}
