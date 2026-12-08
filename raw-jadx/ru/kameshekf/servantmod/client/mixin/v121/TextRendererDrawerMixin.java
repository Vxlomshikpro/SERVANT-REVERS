package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11768;
import net.minecraft.class_2583;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.internal.IlllIlIllIIlIIIIlllIlIII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/TextRendererDrawerMixin.class */
@Mixin(targets = {"net/minecraft/class_327$class_5232"})
@Environment(EnvType.CLIENT)
public class TextRendererDrawerMixin {

    @Shadow
    float field_24251;

    @Unique
    private float servant$appliedBounce = 0.0f;

    @Inject(method = {"method_72733(ILnet/minecraft/class_2583;Lnet/minecraft/class_11768;)Z"}, at = {@At("HEAD")})
    private void onAcceptHead(int i, class_2583 class_2583Var, class_11768 class_11768Var, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        String strMethod_10955;
        if (class_2583Var == null || (strMethod_10955 = class_2583Var.method_10955()) == null || !strMethod_10955.startsWith("servant_bounce:")) {
            return;
        }
        float fIIIIIIII = IlllIlIllIIlIIIIlllIlIII.IIIIIIII(strMethod_10955);
        this.servant$appliedBounce = fIIIIIIII;
        this.field_24251 += fIIIIIIII;
    }

    @Inject(method = {"method_72733(ILnet/minecraft/class_2583;Lnet/minecraft/class_11768;)Z"}, at = {@At("RETURN")})
    private void onAcceptReturn(int i, class_2583 class_2583Var, class_11768 class_11768Var, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (this.servant$appliedBounce != 0.0f) {
            this.field_24251 -= this.servant$appliedBounce;
            this.servant$appliedBounce = 0.0f;
        }
    }
}
