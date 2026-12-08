package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.gui.Font;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;
import ru.kameshekf.servantmod.v263.client.text.BounceTextHelper;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/TextRendererMixin.class */
@Mixin({Font.class})
public abstract class TextRendererMixin {
    @Shadow
    public abstract Font.PreparedText prepareText(FormattedCharSequence formattedCharSequence, float f, float f2, int i, boolean z, boolean z2, int i2);

    @Inject(method = {"prepareText(Ljava/lang/String;FFIZI)Lnet/minecraft/client/gui/Font$PreparedText;"}, at = {@At("HEAD")}, cancellable = true)
    private void onPrepareString(String str, float f, float f2, int i, boolean z, int i2, CallbackInfoReturnable<Font.PreparedText> callbackInfoReturnable) {
        if (ServerSafetyGuard.isAllowedServer() && BounceTextHelper.hasBounceTag(str)) {
            callbackInfoReturnable.setReturnValue(prepareText(BounceTextHelper.wrap(Language.getInstance().getVisualOrder(BounceTextHelper.parseText(Component.literal(str)))), f, f2, i, z, false, i2));
        }
    }

    @ModifyVariable(method = {"split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"}, at = {@At("HEAD")}, argsOnly = true)
    private FormattedText onWrapLines(FormattedText formattedText) {
        if (!ServerSafetyGuard.isAllowedServer()) {
            return formattedText;
        }
        if (formattedText instanceof Component) {
            return BounceTextHelper.parseText((Component) formattedText);
        }
        if (formattedText != null) {
            String string = formattedText.getString();
            if (BounceTextHelper.hasBounceTag(string)) {
                return BounceTextHelper.parseText(Component.literal(string));
            }
        }
        return formattedText;
    }

    @ModifyVariable(method = {"splitIgnoringLanguage(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"}, at = {@At("HEAD")}, argsOnly = true)
    private FormattedText onWrapLinesWithoutLanguage(FormattedText formattedText) {
        if (!ServerSafetyGuard.isAllowedServer()) {
            return formattedText;
        }
        if (formattedText instanceof Component) {
            return BounceTextHelper.parseText((Component) formattedText);
        }
        if (formattedText != null) {
            String string = formattedText.getString();
            if (BounceTextHelper.hasBounceTag(string)) {
                return BounceTextHelper.parseText(Component.literal(string));
            }
        }
        return formattedText;
    }

    @ModifyVariable(method = {"width(Ljava/lang/String;)I"}, at = {@At("HEAD")}, argsOnly = true)
    private String onGetWidthString(String str) {
        return BounceTextHelper.stripTags(str);
    }

    @ModifyVariable(method = {"width(Lnet/minecraft/network/chat/FormattedText;)I"}, at = {@At("HEAD")}, argsOnly = true)
    private FormattedText onGetWidthVisitable(FormattedText formattedText) {
        return BounceTextHelper.stripTags(formattedText);
    }
}
