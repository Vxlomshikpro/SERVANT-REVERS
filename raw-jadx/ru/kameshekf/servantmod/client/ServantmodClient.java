package ru.kameshekf.servantmod.client;

import net.fabricmc.api.ClientModInitializer;
import ru.kameshekf.servantmod.client.mixin.ServantMixinPlugin;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/ServantmodClient.class */
public class ServantmodClient implements ClientModInitializer {
    public void onInitializeClient() {
        try {
            Class<?> cls = Class.forName(ServantMixinPlugin.isMc26OrNewer() ? "ru.kameshekf.servantmod.v263.client.ServantmodClient" : "ru.kameshekf.servantmod.v121.client.ServantmodClient");
            cls.getMethod("onInitializeClient", new Class[0]).invoke(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
