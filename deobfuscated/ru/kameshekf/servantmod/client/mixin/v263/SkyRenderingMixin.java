package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.atmosphere.AtmosphereManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/SkyRenderingMixin.class */
@Mixin({SkyRenderer.class})
public class SkyRenderingMixin {
    @Inject(method = {"extractRenderState"}, at = {@At("RETURN")})
    private void servantmod$applyCustomSky(ClientLevel clientLevel, float f, Camera camera, SkyRenderState skyRenderState, CallbackInfo callbackInfo) {
        AtmosphereManager.getInstance().applySkyState(skyRenderState, f);
    }
}
