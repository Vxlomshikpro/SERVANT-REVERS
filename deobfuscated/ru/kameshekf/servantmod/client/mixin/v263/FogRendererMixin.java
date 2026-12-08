package ru.kameshekf.servantmod.client.mixin.v263;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v263.client.atmosphere.AtmosphereManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/FogRendererMixin.class */
@Mixin({FogRenderer.class})
public class FogRendererMixin {
    @Inject(method = {"computeFogColor"}, at = {@At("RETURN")})
    private void servantmod$overrideFogColor(Camera camera, float f, ClientLevel clientLevel, int i, float f2, Vector4f vector4f, CallbackInfo callbackInfo) {
        if (AtmosphereManager.getInstance().isCustomFogActive() && vector4f != null) {
            vector4f.set(AtmosphereManager.getInstance().getCustomFogVector4f(f));
        }
    }

    @Inject(method = {"updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, at = {@At("HEAD")}, cancellable = true)
    private void servantmod$overrideFogBuffer(ByteBuffer byteBuffer, int i, Vector4f vector4f, float f, float f2, float f3, float f4, float f5, float f6, CallbackInfo callbackInfo) {
        if (AtmosphereManager.getInstance().isCustomFogActive()) {
            float gameTimeDeltaPartialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
            Vector4f customFogVector4f = AtmosphereManager.getInstance().getCustomFogVector4f(gameTimeDeltaPartialTick);
            float fogStartDistance = AtmosphereManager.getInstance().getFogStartDistance(gameTimeDeltaPartialTick);
            float fogEndDistance = AtmosphereManager.getInstance().getFogEndDistance(gameTimeDeltaPartialTick);
            byteBuffer.position(i);
            Std140Builder.intoBuffer(byteBuffer).putVec4(customFogVector4f).putFloat(fogStartDistance).putFloat(fogEndDistance).putFloat(fogStartDistance).putFloat(fogEndDistance).putFloat(fogEndDistance).putFloat(fogEndDistance);
            callbackInfo.cancel();
        }
    }
}
