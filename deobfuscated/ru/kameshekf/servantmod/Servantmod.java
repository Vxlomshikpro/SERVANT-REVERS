package ru.kameshekf.servantmod;

import net.fabricmc.api.ModInitializer;
import ru.kameshekf.servantmod.client.mixin.ServantMixinPlugin;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/Servantmod.class */
public class Servantmod implements ModInitializer {
    public void onInitialize() {
        try {
            Class<?> cls = Class.forName(ServantMixinPlugin.isMc26OrNewer() ? "ru.kameshekf.servantmod.v263.Servantmod" : "ru.kameshekf.servantmod.v121.Servantmod");
            cls.getMethod("onInitialize", new Class[0]).invoke(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
