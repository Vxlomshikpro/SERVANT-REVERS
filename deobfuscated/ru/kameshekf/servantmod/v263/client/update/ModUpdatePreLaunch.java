package ru.kameshekf.servantmod.v263.client.update;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import ru.kameshekf.servantmod.v263.client.resource.EncryptedPackSyncManager;
import ru.kameshekf.servantmod.v263.client.resource.NativeResourceBridge;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/update/ModUpdatePreLaunch.class */
public class ModUpdatePreLaunch implements PreLaunchEntrypoint {
    public void onPreLaunch() {
        ModUpdater.recoverPendingSwapIfNeeded();
        ModUpdater.checkAndApplyUpdate();
        EncryptedPackSyncManager.syncAndMountAtStartup();
        if (!NativeResourceBridge.isPackMounted()) {
            EncryptedPackSyncManager.syncAndMountPack(true);
        }
    }
}
