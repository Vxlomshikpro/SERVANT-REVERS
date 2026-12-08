package ru.kameshekf.servantmod.v263.internal;

import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/ResourcePackHandshakePayload.class */
public final class ResourcePackHandshakePayload extends Record implements CustomPacketPayload {
    private final byte[] data;
    public static final CustomPacketPayload.Type<ResourcePackHandshakePayload> ID = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(NativeEngine.s(12348), NativeEngine.s(12350)));
    public static final StreamCodec<ByteBuf, ResourcePackHandshakePayload> CODEC = CustomPacketPayload.codec((iIlIlllllllIIlllIllllIII, byteBuf) -> {
        byteBuf.writeBytes(iIlIlllllllIIlllIllllIII.data);
    }, byteBuf2 -> {
        byte[] bArr = new byte[byteBuf2.readableBytes()];
        byteBuf2.readBytes(bArr);
        return new ResourcePackHandshakePayload(bArr);
    });

    public ResourcePackHandshakePayload(byte[] bArr) {
        this.data = bArr;
    }

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ResourcePackHandshakePayload.class), ResourcePackHandshakePayload.class, "data", "FIELD:Lru/kameshekf/servantmod/v263/internal/ResourcePackHandshakePayload;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ResourcePackHandshakePayload.class), ResourcePackHandshakePayload.class, "data", "FIELD:Lru/kameshekf/servantmod/v263/internal/ResourcePackHandshakePayload;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ResourcePackHandshakePayload.class, Object.class), ResourcePackHandshakePayload.class, "data", "FIELD:Lru/kameshekf/servantmod/v263/internal/ResourcePackHandshakePayload;->data:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
    }

    public byte[] data() {
        return this.data;
    }
}
