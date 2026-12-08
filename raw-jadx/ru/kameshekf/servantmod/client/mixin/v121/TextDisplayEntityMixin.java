package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_8113;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.internal.IlllIlIllIIlIIIIlllIlIII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/TextDisplayEntityMixin.class */
@Mixin({class_8113.class_8123.class})
@Environment(EnvType.CLIENT)
public class TextDisplayEntityMixin {
    @Inject(method = {"method_48915"}, at = {@At("RETURN")}, cancellable = true)
    private void onGetText(CallbackInfoReturnable<class_2561> callbackInfoReturnable) {
        class_2561 class_2561Var = (class_2561) callbackInfoReturnable.getReturnValue();
        if (class_2561Var != null) {
            callbackInfoReturnable.setReturnValue(IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_2561Var));
        }
    }
}
