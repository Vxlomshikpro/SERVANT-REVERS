package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneInputManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/KeyboardInputMixin.class */
@Mixin({KeyboardInput.class})
public abstract class KeyboardInputMixin extends ClientInput {
    @Inject(method = {"tick"}, at = {@At("RETURN")})
    private void servantmod$suppressMovement(CallbackInfo callbackInfo) {
        if (CutsceneInputManager.getInstance().isInputLocked()) {
            this.keyPresses = Input.EMPTY;
            this.moveVector = new Vec2(0.0f, 0.0f);
        }
    }
}
