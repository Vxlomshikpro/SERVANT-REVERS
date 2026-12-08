package ru.kameshekf.servantmod.v263.network;

import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/network/SecurityPayload.class */
public final class SecurityPayload extends Record implements CustomPacketPayload {
    private final byte[] data;
    public static final CustomPacketPayload.Type<SecurityPayload> ID = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("servant", "security"));
    public static final StreamCodec<ByteBuf, SecurityPayload> CODEC = CustomPacketPayload.codec((securityPayload, byteBuf) -> {
        byteBuf.writeBytes(securityPayload.data);
    }, byteBuf2 -> {
        byte[] bArr = new byte[byteBuf2.readableBytes()];
        byteBuf2.readBytes(bArr);
        return new SecurityPayload(bArr);
    });

    public SecurityPayload(byte[] data) {
        this.data = data;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, SecurityPayload.class), SecurityPayload.class, "data", "FIELD:Lru/kameshekf/servantmod/v263/network/SecurityPayload;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, SecurityPayload.class), SecurityPayload.class, "data", "FIELD:Lru/kameshekf/servantmod/v263/network/SecurityPayload;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, SecurityPayload.class, Object.class), SecurityPayload.class, "data", "FIELD:Lru/kameshekf/servantmod/v263/network/SecurityPayload;->data:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
    }

    public byte[] data() {
        return this.data;
    }

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
