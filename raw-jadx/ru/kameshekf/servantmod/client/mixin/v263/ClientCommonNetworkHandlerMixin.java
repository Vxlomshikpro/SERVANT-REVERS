package ru.kameshekf.servantmod.client.mixin.v263;

import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.common.ClientboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/ClientCommonNetworkHandlerMixin.class */
@Mixin({ClientCommonPacketListenerImpl.class})
public abstract class ClientCommonNetworkHandlerMixin {

    @Shadow
    @Final
    protected Connection connection;

    @Inject(method = {"handleKeepAlive"}, at = {@At("HEAD")}, cancellable = true)
    private void onKeepAliveImmediate(ClientboundKeepAlivePacket clientboundKeepAlivePacket, CallbackInfo callbackInfo) {
        if (this.connection != null && this.connection.isConnected()) {
            this.connection.send(new ServerboundKeepAlivePacket(clientboundKeepAlivePacket.getId()));
            callbackInfo.cancel();
        }
    }
}
