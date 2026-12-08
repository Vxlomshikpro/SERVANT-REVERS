package ru.kameshekf.servantmod.v263.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import ru.kameshekf.servantmod.v263.client.atmosphere.AtmosphereManager;
import ru.kameshekf.servantmod.v263.client.command.ServantPackCommand;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneCameraManager;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;
import ru.kameshekf.servantmod.v263.client.effect.CustomEffectManager;
import ru.kameshekf.servantmod.v263.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v263.client.image.CustomImageManager;
import ru.kameshekf.servantmod.v263.client.network.ClientPacketHandler;
import ru.kameshekf.servantmod.v263.client.overlay.CinematicOverlayManager;
import ru.kameshekf.servantmod.v263.client.resource.EncryptedPackClientHandler;
import ru.kameshekf.servantmod.v263.client.resource.EncryptedPackSyncManager;
import ru.kameshekf.servantmod.v263.client.resource.NativeResourceBridge;
import ru.kameshekf.servantmod.v263.client.security.ClientSecurityManager;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;
import ru.kameshekf.servantmod.v263.client.shake.CameraShakeManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/ServantmodClient.class */
public class ServantmodClient implements ClientModInitializer {
    private static boolean startupPackChecked = false;

    public void onInitializeClient() {
        ClientPacketHandler.register();
        ClientSecurityManager.register();
        EncryptedPackClientHandler.register();
        EncryptedPackSyncManager.syncAndMountAtStartup();
        if (!NativeResourceBridge.isPackMounted()) {
            EncryptedPackSyncManager.syncAndMountPack(true);
        }
        EncryptedPackClientHandler.ensurePackEnabledAtStartup();
        ServantPackCommand.register();
        NativeEngine.init();
        KeyMapping keyMappingRegisterKeyMapping = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.servantmod.gui_constructor", InputConstants.Type.KEYBOARD, 14, KeyMapping.Category.register(Identifier.fromNamespaceAndPath("servantmod", "general"))));
        ClientPlayConnectionEvents.JOIN.register((clientPacketListener, packetSender, minecraft) -> {
            if (!ServerSafetyGuard.isAllowedServer()) {
                ServerSafetyGuard.disableAllEffects();
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(minecraft2 -> {
            if (!startupPackChecked) {
                startupPackChecked = true;
                EncryptedPackClientHandler.ensurePackEnabledAtStartup();
            }
            if (!ServerSafetyGuard.isAllowedServer()) {
                ServerSafetyGuard.disableAllEffects();
                return;
            }
            CameraShakeManager.getInstance().tick();
            AtmosphereManager.getInstance().tick();
            CinematicOverlayManager.getInstance().tick();
            DistortionManager.getInstance().tick();
            CustomEffectManager.getInstance().tick();
            NativeEngine.tick(minecraft2);
            CustomImageManager.getInstance().tick();
            CutsceneCameraManager.getInstance().tick(minecraft2);
            while (keyMappingRegisterKeyMapping.consumeClick()) {
                if (minecraft2.player != null && minecraft2.gui.screen() == null) {
                    ClientSecurityManager.requestGuiConstructor();
                }
            }
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("servantmod", "hud_overlay"), (guiGraphicsExtractor, deltaTracker) -> {
            if (ServerSafetyGuard.isAllowedServer()) {
                NativeEngine.renderHud(guiGraphicsExtractor, deltaTracker);
                CustomEffectManager.getInstance().render(guiGraphicsExtractor, deltaTracker);
                CustomImageManager.getInstance().render(guiGraphicsExtractor, deltaTracker);
                CinematicOverlayManager.getInstance().render(guiGraphicsExtractor, deltaTracker);
            }
        });
        LevelRenderEvents.COLLECT_SUBMITS.register(levelRenderContext -> {
            if (ServerSafetyGuard.isAllowedServer()) {
                NativeEngine.renderWorld(levelRenderContext);
            }
        });
    }
}
