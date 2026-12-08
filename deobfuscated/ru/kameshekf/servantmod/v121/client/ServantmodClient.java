package ru.kameshekf.servantmod.v121.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import ru.kameshekf.servantmod.v121.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v121.internal.HWIDCollector;
import ru.kameshekf.servantmod.v121.internal.PayloadBuilder;
import ru.kameshekf.servantmod.v121.internal.SecurityReceiver;
import ru.kameshekf.servantmod.v121.internal.PayloadSerializer;
import ru.kameshekf.servantmod.v121.internal.DistortionEffectStateV121;
import ru.kameshekf.servantmod.v121.internal.AtmosphereConfig;
import ru.kameshekf.servantmod.v121.internal.PermissionChecker;
import ru.kameshekf.servantmod.v121.internal.ActionCodes;
import ru.kameshekf.servantmod.v121.internal.CameraShakeState;
import ru.kameshekf.servantmod.v121.internal.DistortionManager;
import ru.kameshekf.servantmod.v121.internal.IdentifierHelper;
import ru.kameshekf.servantmod.v121.internal.DistortionManagerV121;
import ru.kameshekf.servantmod.v121.internal.BoolFlag;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/client/ServantmodClient.class */
@Environment(EnvType.CLIENT)
public class ServantmodClient implements ClientModInitializer {
    public void onInitializeClient() {
        BoolFlag.IIIIIIII();
        ActionCodes.IIIIIIII();
        HWIDCollector.m17IIIIIIII();
        PermissionChecker.IIIIIIII();
        NativeEngine.init();
        class_304 class_304VarRegisterKeyBinding = KeyBindingHelper.registerKeyBinding(new class_304(ru.kameshekf.servantmod.client.engine.NativeEngine.s(8192), class_3675.class_307.field_1668, 75, class_304.class_11900.method_74698(class_2960.method_60655(ru.kameshekf.servantmod.client.engine.NativeEngine.s(8193), ru.kameshekf.servantmod.client.engine.NativeEngine.s(8194)))));
        ClientPlayConnectionEvents.JOIN.register((class_634Var, packetSender, class_310Var) -> {
            if (SecurityReceiver.IIIIIIII()) {
                return;
            }
            SecurityReceiver.m30IIIIIIII();
            PayloadBuilder.IIIIIIII();
        });
        ClientTickEvents.END_CLIENT_TICK.register(class_310Var2 -> {
            if (!SecurityReceiver.IIIIIIII()) {
                SecurityReceiver.m30IIIIIIII();
                return;
            }
            PayloadSerializer.IIIIIIII().IIIIIIIl();
            DistortionManager.IIIIIIII().IIIIIIIl();
            IdentifierHelper.IIIIIIII().IIIIIIIl();
            DistortionEffectStateV121.IIIIIIII().IIIIIIll();
            DistortionManagerV121.IIIIIIII().IIIIIIIl();
            NativeEngine.tick(class_310Var2);
            AtmosphereConfig.IIIIIIII().m73IIIIIIII();
            CameraShakeState.IIIIIIII().IIIIIIII(class_310Var2);
            while (class_304VarRegisterKeyBinding.method_1436()) {
                if (class_310Var2.field_1724 != null && class_310Var2.field_1755 == null) {
                    ActionCodes.IIIIIlII();
                }
            }
        });
        HudRenderCallback.EVENT.register((class_332Var, class_9779Var) -> {
            if (SecurityReceiver.IIIIIIII()) {
                NativeEngine.renderHud(class_332Var, class_9779Var);
                DistortionManagerV121.IIIIIIII().IIIIIIII(class_332Var, class_9779Var);
                AtmosphereConfig.IIIIIIII().IIIIIIII(class_332Var, class_9779Var);
                IdentifierHelper.IIIIIIII().IIIIIIII(class_332Var, class_9779Var);
            }
        });
        WorldRenderEvents.BEFORE_TRANSLUCENT.register(worldRenderContext -> {
            if (SecurityReceiver.IIIIIIII()) {
                NativeEngine.renderWorld(worldRenderContext);
            }
        });
    }
}
