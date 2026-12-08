package ru.kameshekf.servantmod.v263.client.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;
import ru.kameshekf.servantmod.v263.client.resource.EncryptedPackClientHandler;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/command/ServantPackCommand.class */
public final class ServantPackCommand {
    private ServantPackCommand() {
    }

    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((commandDispatcher, commandBuildContext) -> {
            registerCommand(commandDispatcher, "servantpack");
            registerCommand(commandDispatcher, "servantrp");
            registerCommand(commandDispatcher, "spack");
        });
    }

    private static void registerCommand(CommandDispatcher<FabricClientCommandSource> commandDispatcher, String str) {
        commandDispatcher.register(ClientCommands.literal(str).executes(commandContext -> {
            showStatus((FabricClientCommandSource) commandContext.getSource());
            return 1;
        }).then(ClientCommands.literal("status").executes(commandContext2 -> {
            showStatus((FabricClientCommandSource) commandContext2.getSource());
            return 1;
        })).then(ClientCommands.literal("off").executes(commandContext3 -> {
            if (EncryptedPackClientHandler.isPackDisabled()) {
                ((FabricClientCommandSource) commandContext3.getSource()).sendFeedback(Component.literal("§e[ServantMod] Ресурспак уже отключен."));
                return 1;
            }
            ((FabricClientCommandSource) commandContext3.getSource()).sendFeedback(Component.literal("§c[ServantMod] Ресурспак отключен. Перезагрузка ресурсов..."));
            EncryptedPackClientHandler.setPackDisabled(true);
            return 1;
        })).then(ClientCommands.literal("on").executes(commandContext4 -> {
            if (!ServerSafetyGuard.isAllowedServer()) {
                ((FabricClientCommandSource) commandContext4.getSource()).sendFeedback(Component.literal("§c[ServantMod] Команда доступна только на серверах Servant."));
                return 0;
            }
            ((FabricClientCommandSource) commandContext4.getSource()).sendFeedback(Component.literal("§a[ServantMod] Ресурспак включен. Загрузка ресурсов..."));
            EncryptedPackClientHandler.setPackDisabled(false);
            return 1;
        })).then(ClientCommands.literal("refresh").executes(commandContext5 -> {
            if (!ServerSafetyGuard.isAllowedServer()) {
                ((FabricClientCommandSource) commandContext5.getSource()).sendFeedback(Component.literal("§c[ServantMod] Команда доступна только на серверах Servant."));
                return 0;
            }
            ((FabricClientCommandSource) commandContext5.getSource()).sendFeedback(Component.literal("§a[ServantMod] Ресурспак перезагружается..."));
            EncryptedPackClientHandler.refreshPack();
            return 1;
        })));
    }

    private static void showStatus(FabricClientCommandSource fabricClientCommandSource) {
        fabricClientCommandSource.sendFeedback(Component.literal("§b[ServantMod] Ресурспак: " + (EncryptedPackClientHandler.isPackDisabled() ? "§cотключен" : "§aвключен")));
        fabricClientCommandSource.sendFeedback(Component.literal("§7Используйте: §f/servantpack <on|off|refresh>"));
    }
}
