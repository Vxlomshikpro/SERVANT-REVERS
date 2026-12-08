package ru.kameshekf.servantmod.v121.internal;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.class_2561;
import net.minecraft.class_7157;
import ru.kameshekf.servantmod.client.engine.NativeEngine;
import ru.kameshekf.servantmod.compat.LegacyPackController;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/PermissionChecker.class */
@Environment(EnvType.CLIENT)
public final class PermissionChecker {
    private PermissionChecker() {
    }

    public static void IIIIIIII() {
        LegacyPackController.register();
    }

    private static void IIIIIIII(CommandDispatcher<FabricClientCommandSource> commandDispatcher, String str) {
        commandDispatcher.register(ClientCommandManager.literal(str).executes(commandContext -> {
            IIIIIIII((FabricClientCommandSource) commandContext.getSource());
            return 1;
        }).then(ClientCommandManager.literal(NativeEngine.s(8205)).executes(commandContext2 -> {
            IIIIIIII((FabricClientCommandSource) commandContext2.getSource());
            return 1;
        })).then(ClientCommandManager.literal(NativeEngine.s(8206)).executes(commandContext3 -> {
            if (HWIDCollector.IIIIIIII()) {
                ((FabricClientCommandSource) commandContext3.getSource()).sendFeedback(class_2561.method_43470(NativeEngine.s(8213)));
                return 1;
            }
            ((FabricClientCommandSource) commandContext3.getSource()).sendFeedback(class_2561.method_43470(NativeEngine.s(8214)));
            HWIDCollector.IIIIIIII(true);
            return 1;
        })).then(ClientCommandManager.literal(NativeEngine.s(8207)).executes(commandContext4 -> {
            if (!HWIDCollector.IIIIIIII()) {
                ((FabricClientCommandSource) commandContext4.getSource()).sendFeedback(class_2561.method_43470(NativeEngine.s(8211)));
                return 1;
            }
            ((FabricClientCommandSource) commandContext4.getSource()).sendFeedback(class_2561.method_43470(NativeEngine.s(8212)));
            HWIDCollector.IIIIIIII(false);
            return 1;
        })));
    }

    private static void IIIIIIII(FabricClientCommandSource fabricClientCommandSource) {
        fabricClientCommandSource.sendFeedback(class_2561.method_43470("§b[ServantMod] Ресурспак: " + (HWIDCollector.IIIIIIII() ? NativeEngine.s(8208) : NativeEngine.s(8209))));
        fabricClientCommandSource.sendFeedback(class_2561.method_43470(NativeEngine.s(8210)));
    }

    private static /* synthetic */ void IIIIIIII(CommandDispatcher commandDispatcher, class_7157 class_7157Var) {
        IIIIIIII((CommandDispatcher<FabricClientCommandSource>) commandDispatcher, NativeEngine.s(8215));
        IIIIIIII((CommandDispatcher<FabricClientCommandSource>) commandDispatcher, NativeEngine.s(8216));
        IIIIIIII((CommandDispatcher<FabricClientCommandSource>) commandDispatcher, NativeEngine.s(8217));
    }
}
