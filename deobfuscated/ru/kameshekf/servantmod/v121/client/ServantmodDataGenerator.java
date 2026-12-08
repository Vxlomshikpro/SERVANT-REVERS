package ru.kameshekf.servantmod.v121.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/client/ServantmodDataGenerator.class */
@Environment(EnvType.CLIENT)
public class ServantmodDataGenerator implements DataGeneratorEntrypoint {
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        fabricDataGenerator.createPack();
    }
}
