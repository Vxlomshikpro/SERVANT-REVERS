package ru.kameshekf.servantmod.v263;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import ru.kameshekf.servantmod.v263.network.ResourcePackHandshakePayload;
import ru.kameshekf.servantmod.v263.network.SecurityPayload;
import ru.kameshekf.servantmod.v263.network.ServantPayload;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/Servantmod.class */
public class Servantmod implements ModInitializer {
    public static final String MOD_ID = "servantmod";

    public void onInitialize() {
        PayloadTypeRegistry.clientboundPlay().register(ServantPayload.ID, ServantPayload.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(SecurityPayload.ID, SecurityPayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(SecurityPayload.ID, SecurityPayload.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(ResourcePackHandshakePayload.ID, ResourcePackHandshakePayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(ResourcePackHandshakePayload.ID, ResourcePackHandshakePayload.CODEC);
    }
}
