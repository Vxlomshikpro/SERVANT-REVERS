package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.gui.font.glyphs.BakedGlyph;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v263.client.text.BounceTextHelper;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/TextRendererDrawerMixin.class */
@Mixin(targets = {"net.minecraft.client.gui.Font$PreparedTextBuilder"})
public class TextRendererDrawerMixin {

    @Shadow
    float y;

    @Unique
    private float servant$appliedBounce = 0.0f;

    @Inject(method = {"accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z"}, at = {@At("HEAD")})
    private void onAcceptHead(int i, Style style, BakedGlyph bakedGlyph, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        String insertion;
        if (style != null && (insertion = style.getInsertion()) != null && insertion.startsWith("servant_bounce:")) {
            float fCalculateBounce = BounceTextHelper.calculateBounce(insertion);
            this.servant$appliedBounce = fCalculateBounce;
            this.y += fCalculateBounce;
        }
    }

    @Inject(method = {"accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z"}, at = {@At("RETURN")})
    private void onAcceptReturn(int i, Style style, BakedGlyph bakedGlyph, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (this.servant$appliedBounce != 0.0f) {
            this.y -= this.servant$appliedBounce;
            this.servant$appliedBounce = 0.0f;
        }
    }
}
