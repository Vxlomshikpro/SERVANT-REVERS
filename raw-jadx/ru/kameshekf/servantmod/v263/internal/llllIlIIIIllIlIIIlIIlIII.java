package ru.kameshekf.servantmod.v263.internal;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llllIlIIIIllIlIIIlIIlIII.class */
public final class llllIlIIIIllIlIIIlIIlIII {
    private llllIlIIIIllIlIIIlIIlIII() {
    }

    public static void IIIIIIII() {
        ClientCommandRegistrationCallback.EVENT.register((commandDispatcher, commandBuildContext) -> {
            IIIIIIII((CommandDispatcher<FabricClientCommandSource>) commandDispatcher, NativeEngine.s(12327));
            IIIIIIII((CommandDispatcher<FabricClientCommandSource>) commandDispatcher, NativeEngine.s(12328));
            IIIIIIII((CommandDispatcher<FabricClientCommandSource>) commandDispatcher, NativeEngine.s(12329));
        });
    }

    private static void IIIIIIII(CommandDispatcher<FabricClientCommandSource> commandDispatcher, String str) {
        commandDispatcher.register(ClientCommands.literal(str).executes(commandContext -> {
            IIIIIIII((FabricClientCommandSource) commandContext.getSource());
            return 1;
        }).then(ClientCommands.literal(NativeEngine.s(12333)).executes(commandContext2 -> {
            IIIIIIII((FabricClientCommandSource) commandContext2.getSource());
            return 1;
        })).then(ClientCommands.literal(NativeEngine.s(12331)).executes(commandContext3 -> {
            if (lIlIIllllIIlIIlllllIIIlI.IIIIIIIl()) {
                ((FabricClientCommandSource) commandContext3.getSource()).sendFeedback(Component.literal(NativeEngine.s(12393)));
                return 1;
            }
            ((FabricClientCommandSource) commandContext3.getSource()).sendFeedback(Component.literal(NativeEngine.s(12394)));
            lIlIIllllIIlIIlllllIIIlI.IIIIIIII(true);
            return 1;
        })).then(ClientCommands.literal(NativeEngine.s(12330)).executes(commandContext4 -> {
            if (!IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
                ((FabricClientCommandSource) commandContext4.getSource()).sendFeedback(Component.literal(NativeEngine.s(12337)));
                return 0;
            }
            ((FabricClientCommandSource) commandContext4.getSource()).sendFeedback(Component.literal(NativeEngine.s(12392)));
            lIlIIllllIIlIIlllllIIIlI.IIIIIIII(false);
            return 1;
        })).then(ClientCommands.literal(NativeEngine.s(12332)).executes(commandContext5 -> {
            if (!IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
                ((FabricClientCommandSource) commandContext5.getSource()).sendFeedback(Component.literal(NativeEngine.s(12337)));
                return 0;
            }
            ((FabricClientCommandSource) commandContext5.getSource()).sendFeedback(Component.literal(NativeEngine.s(12391)));
            lIlIIllllIIlIIlllllIIIlI.IIIIIIlI();
            return 1;
        })));
    }

    private static void IIIIIIII(FabricClientCommandSource fabricClientCommandSource) {
        fabricClientCommandSource.sendFeedback(Component.literal("§b[ServantMod] Ресурспак: " + (lIlIIllllIIlIIlllllIIIlI.IIIIIIIl() ? NativeEngine.s(12341) : NativeEngine.s(12342))));
        fabricClientCommandSource.sendFeedback(Component.literal(NativeEngine.s(12390)));
    }
}
