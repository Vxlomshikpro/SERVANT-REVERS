package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneInputManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/KeyboardMixin.class */
@Mixin({KeyboardHandler.class})
public class KeyboardMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = {"keyPress"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$lockKeyboard(long j, int i, KeyEvent keyEvent, CallbackInfo callbackInfo) {
        if (CutsceneInputManager.getInstance().isInputLocked() && i != 0 && this.minecraft.gui.screen() == null && keyEvent.key() != 256) {
            callbackInfo.cancel();
        }
    }
}
