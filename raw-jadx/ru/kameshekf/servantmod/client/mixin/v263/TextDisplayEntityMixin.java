package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v263.client.text.BounceTextHelper;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/TextDisplayEntityMixin.class */
@Mixin({Display.TextDisplay.class})
public class TextDisplayEntityMixin {
    @Inject(method = {"getText"}, at = {@At("RETURN")}, cancellable = true)
    private void onGetText(CallbackInfoReturnable<Component> callbackInfoReturnable) {
        Component component = (Component) callbackInfoReturnable.getReturnValue();
        if (component != null) {
            callbackInfoReturnable.setReturnValue(BounceTextHelper.parseText(component));
        }
    }
}
