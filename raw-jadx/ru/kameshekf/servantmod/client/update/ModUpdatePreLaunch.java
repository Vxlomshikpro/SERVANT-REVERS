package ru.kameshekf.servantmod.client.update;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import ru.kameshekf.servantmod.client.mixin.ServantMixinPlugin;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/update/ModUpdatePreLaunch.class */
public class ModUpdatePreLaunch implements PreLaunchEntrypoint {
    public void onPreLaunch() {
        try {
            Class<?> cls = Class.forName(ServantMixinPlugin.isMc26OrNewer() ? "ru.kameshekf.servantmod.v263.client.update.ModUpdatePreLaunch" : "ru.kameshekf.servantmod.v121.client.update.ModUpdatePreLaunch");
            cls.getMethod("onPreLaunch", new Class[0]).invoke(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
