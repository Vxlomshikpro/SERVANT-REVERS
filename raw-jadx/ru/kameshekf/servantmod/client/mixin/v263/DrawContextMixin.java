package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.kameshekf.servantmod.v263.client.text.BounceTextHelper;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/DrawContextMixin.class */
@Mixin({GuiGraphicsExtractor.class})
public class DrawContextMixin {
    @ModifyVariable(method = {"text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"}, at = {@At("HEAD")}, argsOnly = true)
    private Component onDrawText(Component component) {
        return BounceTextHelper.parseText(component);
    }

    @ModifyVariable(method = {"text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"}, at = {@At("HEAD")}, argsOnly = true)
    private String onDrawTextString(String str) {
        if (BounceTextHelper.hasBounceTag(str)) {
            return BounceTextHelper.parseText(Component.literal(str)).getString();
        }
        return str;
    }

    @ModifyVariable(method = {"text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V"}, at = {@At("HEAD")}, argsOnly = true)
    private FormattedCharSequence onDrawTextOrdered(FormattedCharSequence formattedCharSequence) {
        return BounceTextHelper.wrap(formattedCharSequence);
    }
}
