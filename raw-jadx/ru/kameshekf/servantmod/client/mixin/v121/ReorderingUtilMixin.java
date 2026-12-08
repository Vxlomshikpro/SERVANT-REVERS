package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_5491;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.internal.IIIlIlll;
import ru.kameshekf.servantmod.v121.internal.IlllIlIllIIlIIIIlllIlIII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/ReorderingUtilMixin.class */
@Mixin({class_5491.class})
@Environment(EnvType.CLIENT)
public class ReorderingUtilMixin {
    @Inject(method = {"method_30922"}, at = {@At("RETURN")}, cancellable = true)
    private static void onReorder(class_5348 class_5348Var, boolean z, CallbackInfoReturnable<class_5481> callbackInfoReturnable) {
        String string;
        class_5481 class_5481Var;
        if (!IIIlIlll.IIIIIIII() || class_5348Var == null || (string = class_5348Var.getString()) == null || !IlllIlIllIIlIIIIlllIlIII.m76IIIIIIII(string) || (class_5481Var = (class_5481) callbackInfoReturnable.getReturnValue()) == null) {
            return;
        }
        callbackInfoReturnable.setReturnValue(IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_5481Var));
    }
}
