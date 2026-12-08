package ru.kameshekf.servantmod.v121;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import ru.kameshekf.servantmod.v121.internal.ModListRecord;
import ru.kameshekf.servantmod.v121.internal.HardwareRecord;
import ru.kameshekf.servantmod.v121.internal.ModRecord;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/Servantmod.class */
public class Servantmod implements ModInitializer {
    public static final String MOD_ID = "servantmod";

    public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(HardwareRecord.ID, HardwareRecord.CODEC);
        PayloadTypeRegistry.playS2C().register(ModListRecord.ID, ModListRecord.CODEC);
        PayloadTypeRegistry.playC2S().register(ModListRecord.ID, ModListRecord.CODEC);
        PayloadTypeRegistry.playS2C().register(ModRecord.ID, ModRecord.CODEC);
        PayloadTypeRegistry.playC2S().register(ModRecord.ID, ModRecord.CODEC);
    }
}
