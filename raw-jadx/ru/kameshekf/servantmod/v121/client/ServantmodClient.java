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
import ru.kameshekf.servantmod.v121.internal.IIIIlllI;
import ru.kameshekf.servantmod.v121.internal.IIIlIIll;
import ru.kameshekf.servantmod.v121.internal.IIIlIlll;
import ru.kameshekf.servantmod.v121.internal.IlIlIIlllllIIIlllllIIIIl;
import ru.kameshekf.servantmod.v121.internal.IlIllIIIIlllIlIIlIIIIlII;
import ru.kameshekf.servantmod.v121.internal.IlIllIlIIIIIIlIllIIIIIIl;
import ru.kameshekf.servantmod.v121.internal.lIIIIlIIIIIIlIIlIlIIlIII;
import ru.kameshekf.servantmod.v121.internal.lIIIlllllIlllIIIllIlIlll;
import ru.kameshekf.servantmod.v121.internal.lIIlIIIIllllIIIIIIIlIIIl;
import ru.kameshekf.servantmod.v121.internal.lIIllIlIIlIIIlIlIIIlIIIl;
import ru.kameshekf.servantmod.v121.internal.lIlIIIIlIlIIlIIIIllIlllI;
import ru.kameshekf.servantmod.v121.internal.lIlIllIIIIllllllIIIIllIl;
import ru.kameshekf.servantmod.v121.internal.llllIlIIllIllIllllllIlII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/client/ServantmodClient.class */
@Environment(EnvType.CLIENT)
public class ServantmodClient implements ClientModInitializer {
    public void onInitializeClient() {
        llllIlIIllIllIllllllIlII.IIIIIIII();
        lIIIlllllIlllIIIllIlIlll.IIIIIIII();
        IIIIlllI.m17IIIIIIII();
        lIIIIlIIIIIIlIIlIlIIlIII.IIIIIIII();
        NativeEngine.init();
        class_304 class_304VarRegisterKeyBinding = KeyBindingHelper.registerKeyBinding(new class_304(ru.kameshekf.servantmod.client.engine.NativeEngine.s(8192), class_3675.class_307.field_1668, 75, class_304.class_11900.method_74698(class_2960.method_60655(ru.kameshekf.servantmod.client.engine.NativeEngine.s(8193), ru.kameshekf.servantmod.client.engine.NativeEngine.s(8194)))));
        ClientPlayConnectionEvents.JOIN.register((class_634Var, packetSender, class_310Var) -> {
            if (IIIlIlll.IIIIIIII()) {
                return;
            }
            IIIlIlll.m30IIIIIIII();
            IIIlIIll.IIIIIIII();
        });
        ClientTickEvents.END_CLIENT_TICK.register(class_310Var2 -> {
            if (!IIIlIlll.IIIIIIII()) {
                IIIlIlll.m30IIIIIIII();
                return;
            }
            IlIlIIlllllIIIlllllIIIIl.IIIIIIII().IIIIIIIl();
            lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().IIIIIIIl();
            lIlIIIIlIlIIlIIIIllIlllI.IIIIIIII().IIIIIIIl();
            IlIllIIIIlllIlIIlIIIIlII.IIIIIIII().IIIIIIll();
            lIlIllIIIIllllllIIIIllIl.IIIIIIII().IIIIIIIl();
            NativeEngine.tick(class_310Var2);
            IlIllIlIIIIIIlIllIIIIIIl.IIIIIIII().m73IIIIIIII();
            lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().IIIIIIII(class_310Var2);
            while (class_304VarRegisterKeyBinding.method_1436()) {
                if (class_310Var2.field_1724 != null && class_310Var2.field_1755 == null) {
                    lIIIlllllIlllIIIllIlIlll.IIIIIlII();
                }
            }
        });
        HudRenderCallback.EVENT.register((class_332Var, class_9779Var) -> {
            if (IIIlIlll.IIIIIIII()) {
                NativeEngine.renderHud(class_332Var, class_9779Var);
                lIlIllIIIIllllllIIIIllIl.IIIIIIII().IIIIIIII(class_332Var, class_9779Var);
                IlIllIlIIIIIIlIllIIIIIIl.IIIIIIII().IIIIIIII(class_332Var, class_9779Var);
                lIlIIIIlIlIIlIIIIllIlllI.IIIIIIII().IIIIIIII(class_332Var, class_9779Var);
            }
        });
        WorldRenderEvents.BEFORE_TRANSLUCENT.register(worldRenderContext -> {
            if (IIIlIlll.IIIIIIII()) {
                NativeEngine.renderWorld(worldRenderContext);
            }
        });
    }
}
