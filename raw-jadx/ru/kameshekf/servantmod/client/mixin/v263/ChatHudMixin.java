package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.kameshekf.servantmod.v263.client.text.BounceTextHelper;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/ChatHudMixin.class */
@Mixin({ChatComponent.class})
public class ChatHudMixin {
    @ModifyVariable(method = {"addMessage"}, at = {@At("HEAD")}, argsOnly = true)
    private Component onAddMessage(Component component) {
        return BounceTextHelper.parseText(component);
    }
}
