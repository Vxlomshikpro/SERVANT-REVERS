package ru.kameshekf.servantmod.client.mixin.v1210;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_12076;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.lIIllIlIIlIIIlIlIIIlIIIl;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v1210/SkyRenderingMixin.class */
@Mixin({class_9975.class})
@Environment(EnvType.CLIENT)
public class SkyRenderingMixin {
    @Inject(method = {"method_74926"}, at = {@At("RETURN")})
    private void servantmod$applyCustomSky(class_638 class_638Var, float f, class_243 class_243Var, class_12076 class_12076Var, CallbackInfo callbackInfo) {
        lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().IIIIIIII(class_12076Var, f);
    }
}
