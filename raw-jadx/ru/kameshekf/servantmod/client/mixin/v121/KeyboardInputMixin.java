package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.IlIlIlIllllIIIIllllIIIIl;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/KeyboardInputMixin.class */
@Mixin({class_743.class})
@Environment(EnvType.CLIENT)
public abstract class KeyboardInputMixin extends class_744 {
    @Inject(method = {"method_3129"}, at = {@At("RETURN")})
    private void servantmod$suppressMovement(CallbackInfo callbackInfo) {
        if (IlIlIlIllllIIIIllllIIIIl.IIIIIIII().m63IIIIIIII()) {
            this.field_54155 = class_10185.field_54098;
            this.field_55868 = new class_241(0.0f, 0.0f);
        }
    }
}
