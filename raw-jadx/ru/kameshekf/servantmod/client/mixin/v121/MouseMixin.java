package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11910;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.IlIlIlIllllIIIIllllIIIIl;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/MouseMixin.class */
@Mixin({class_312.class})
@Environment(EnvType.CLIENT)
public class MouseMixin {
    @Inject(method = {"method_1606"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$lockMouseLook(double d, CallbackInfo callbackInfo) {
        if (IlIlIlIllllIIIIllllIIIIl.IIIIIIII().m63IIIIIIII()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"method_1601"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$lockMouseClick(long j, class_11910 class_11910Var, int i, CallbackInfo callbackInfo) {
        if (IlIlIlIllllIIIIllllIIIIl.IIIIIIII().m63IIIIIIII()) {
            callbackInfo.cancel();
        }
    }
}
