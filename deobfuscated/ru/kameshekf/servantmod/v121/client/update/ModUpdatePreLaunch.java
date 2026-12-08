package ru.kameshekf.servantmod.v121.client.update;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import ru.kameshekf.servantmod.v121.internal.ConfigManager;
import ru.kameshekf.servantmod.v121.internal.ScenarioPacket;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/client/update/ModUpdatePreLaunch.class */
@Environment(EnvType.CLIENT)
public class ModUpdatePreLaunch implements PreLaunchEntrypoint {
    public void onPreLaunch() {
        ScenarioPacket.IIIIIIII();
        ConfigManager.IIIIIIII();
    }
}
