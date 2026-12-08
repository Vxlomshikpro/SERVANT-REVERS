package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.resources.language.FormattedBidiReorder;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;
import ru.kameshekf.servantmod.v263.client.text.BounceTextHelper;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/ReorderingUtilMixin.class */
@Mixin({FormattedBidiReorder.class})
public class ReorderingUtilMixin {
    @Inject(method = {"reorder"}, at = {@At("RETURN")}, cancellable = true)
    private static void onReorder(FormattedText formattedText, boolean z, CallbackInfoReturnable<FormattedCharSequence> callbackInfoReturnable) {
        String string;
        FormattedCharSequence formattedCharSequence;
        if (ServerSafetyGuard.isAllowedServer() && formattedText != null && (string = formattedText.getString()) != null && BounceTextHelper.hasBounceTag(string) && (formattedCharSequence = (FormattedCharSequence) callbackInfoReturnable.getReturnValue()) != null) {
            callbackInfoReturnable.setReturnValue(BounceTextHelper.wrap(formattedCharSequence));
        }
    }
}
