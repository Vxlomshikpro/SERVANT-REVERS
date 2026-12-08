package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2535;
import net.minecraft.class_2670;
import net.minecraft.class_2827;
import net.minecraft.class_8673;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/ClientCommonNetworkHandlerMixin.class */
@Mixin({class_8673.class})
@Environment(EnvType.CLIENT)
public abstract class ClientCommonNetworkHandlerMixin {

    @Shadow
    @Final
    protected class_2535 field_45589;

    @Inject(method = {"method_52782"}, at = {@At("HEAD")}, cancellable = true)
    private void onKeepAliveImmediate(class_2670 class_2670Var, CallbackInfo callbackInfo) {
        if (this.field_45589 == null || !this.field_45589.method_10758()) {
            return;
        }
        this.field_45589.method_10743(new class_2827(class_2670Var.method_11517()));
        callbackInfo.cancel();
    }
}
