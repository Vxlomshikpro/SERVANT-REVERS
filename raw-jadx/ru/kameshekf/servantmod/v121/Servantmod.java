package ru.kameshekf.servantmod.v121;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import ru.kameshekf.servantmod.v121.internal.IIIIIllIllIIIlIIlIIIllIl;
import ru.kameshekf.servantmod.v121.internal.lIIlIIIlllIllIlIIIlIIIII;
import ru.kameshekf.servantmod.v121.internal.llIIIIIlIlIIIIIlllllIllI;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/Servantmod.class */
public class Servantmod implements ModInitializer {
    public static final String MOD_ID = "servantmod";

    public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(lIIlIIIlllIllIlIIIlIIIII.ID, lIIlIIIlllIllIlIIIlIIIII.CODEC);
        PayloadTypeRegistry.playS2C().register(IIIIIllIllIIIlIIlIIIllIl.ID, IIIIIllIllIIIlIIlIIIllIl.CODEC);
        PayloadTypeRegistry.playC2S().register(IIIIIllIllIIIlIIlIIIllIl.ID, IIIIIllIllIIIlIIlIIIllIl.CODEC);
        PayloadTypeRegistry.playS2C().register(llIIIIIlIlIIIIIlllllIllI.ID, llIIIIIlIlIIIIIlllllIllI.CODEC);
        PayloadTypeRegistry.playC2S().register(llIIIIIlIlIIIIIlllllIllI.ID, llIIIIIlIlIIIIIlllllIllI.CODEC);
    }
}
