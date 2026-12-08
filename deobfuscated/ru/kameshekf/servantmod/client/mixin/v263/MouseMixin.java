package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneInputManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/MouseMixin.class */
@Mixin({MouseHandler.class})
public class MouseMixin {
    @Inject(method = {"turnPlayer"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$lockMouseLook(double d, CallbackInfo callbackInfo) {
        if (CutsceneInputManager.getInstance().isInputLocked()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"onButton"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$lockMouseClick(long j, MouseButtonInfo mouseButtonInfo, int i, CallbackInfo callbackInfo) {
        if (CutsceneInputManager.getInstance().isInputLocked()) {
            callbackInfo.cancel();
        }
    }
}
