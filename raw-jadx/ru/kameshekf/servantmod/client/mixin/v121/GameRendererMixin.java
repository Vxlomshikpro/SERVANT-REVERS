package ru.kameshekf.servantmod.client.mixin.v121;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.client.distortion.PostProcessorBridge;
import ru.kameshekf.servantmod.v121.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v121.internal.IlIlIIlllllIIIlllllIIIIl;
import ru.kameshekf.servantmod.v121.internal.IlIllIIIIlllIlIIlIIIIlII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/GameRendererMixin.class */
@Mixin({class_757.class})
@Environment(EnvType.CLIENT)
public abstract class GameRendererMixin implements PostProcessorBridge {

    @Shadow
    private class_2960 field_53898;

    @Shadow
    private boolean field_4013;

    @Unique
    private boolean servantmod$ownsPostEffect;

    @Shadow
    public abstract void method_62905();

    @Override // ru.kameshekf.servantmod.v121.client.distortion.PostProcessorBridge
    @Invoker("method_3196")
    public abstract float servantmod$callGetFov(class_4184 class_4184Var, float f, boolean z);

    @Inject(method = {"method_3192"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_757;method_3188(Lnet/minecraft/class_9779;)V", shift = At.Shift.AFTER)})
    private void servantmod$afterRenderWorld(class_9779 class_9779Var, boolean z, CallbackInfo callbackInfo) {
        NativeEngine.update(class_9779Var);
    }

    @Inject(method = {"method_3198"}, at = {@At("RETURN")})
    private void servantmod$applyCameraShake(class_4587 class_4587Var, float f, CallbackInfo callbackInfo) {
        IlIlIIlllllIIIlllllIIIIl.IIIIIIII().IIIIIIII(class_4587Var, f);
    }

    @Inject(method = {"method_3196"}, at = {@At("RETURN")}, cancellable = true)
    private void servantmod$applyFovDistortion(class_4184 class_4184Var, float f, boolean z, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        float fIIIIIIII = IlIllIIIIlllIlIIlIIIIlII.IIIIIIII().IIIIIIII(f);
        if (fIIIIIIII != 1.0f) {
            callbackInfoReturnable.setReturnValue(Float.valueOf(((Float) callbackInfoReturnable.getReturnValue()).floatValue() * fIIIIIIII));
        }
    }

    @Override // ru.kameshekf.servantmod.v121.client.distortion.PostProcessorBridge
    public void servantmod$setPostEffect(class_2960 class_2960Var) {
        this.servantmod$ownsPostEffect = Objects.nonNull(class_2960Var);
        if (class_2960Var == null) {
            method_62905();
        } else {
            this.field_53898 = class_2960Var;
            this.field_4013 = true;
        }
    }

    @Override // ru.kameshekf.servantmod.v121.client.distortion.PostProcessorBridge
    public void servantmod$clearPostEffect() {
        this.servantmod$ownsPostEffect = false;
        method_62905();
    }

    @Inject(method = {"method_3167(Lnet/minecraft/class_1297;)V"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$preservePostEffectOnCameraChange(CallbackInfo callbackInfo) {
        if (this.servantmod$ownsPostEffect) {
            callbackInfo.cancel();
        }
    }
}
