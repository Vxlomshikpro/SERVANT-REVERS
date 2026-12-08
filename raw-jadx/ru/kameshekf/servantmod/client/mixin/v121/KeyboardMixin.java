package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.IlIlIlIllllIIIIllllIIIIl;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/KeyboardMixin.class */
@Mixin({class_309.class})
@Environment(EnvType.CLIENT)
public class KeyboardMixin {

    @Shadow
    @Final
    private class_310 field_1678;

    @Inject(method = {"method_1466"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$lockKeyboard(long j, int i, class_11908 class_11908Var, CallbackInfo callbackInfo) {
        if (!IlIlIlIllllIIIIllllIIIIl.IIIIIIII().m63IIIIIIII() || i == 0 || this.field_1678.field_1755 != null || class_11908Var.comp_4795() == 256) {
            return;
        }
        callbackInfo.cancel();
    }
}
