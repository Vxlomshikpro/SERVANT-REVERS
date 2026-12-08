package ru.kameshekf.servantmod.network;

import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/network/ResourcePackHandshakePayload.class */
public final class ResourcePackHandshakePayload extends Record implements CustomPacketPayload {
    private final byte[] data;
    public static final CustomPacketPayload.Type<ResourcePackHandshakePayload> ID = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("servant", "rp_handshake"));
    public static final StreamCodec<ByteBuf, ResourcePackHandshakePayload> CODEC = CustomPacketPayload.codec((val, buf) -> {
        buf.writeBytes(val.data);
    }, buf2 -> {
        byte[] bytes = new byte[buf2.readableBytes()];
        buf2.readBytes(bytes);
        return new ResourcePackHandshakePayload(bytes);
    });

    public ResourcePackHandshakePayload(byte[] data) {
        this.data = data;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ResourcePackHandshakePayload.class), ResourcePackHandshakePayload.class, "data", "FIELD:Lru/kameshekf/servantmod/network/ResourcePackHandshakePayload;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ResourcePackHandshakePayload.class), ResourcePackHandshakePayload.class, "data", "FIELD:Lru/kameshekf/servantmod/network/ResourcePackHandshakePayload;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ResourcePackHandshakePayload.class, Object.class), ResourcePackHandshakePayload.class, "data", "FIELD:Lru/kameshekf/servantmod/network/ResourcePackHandshakePayload;->data:[B").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public byte[] data() {
        return this.data;
    }

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
