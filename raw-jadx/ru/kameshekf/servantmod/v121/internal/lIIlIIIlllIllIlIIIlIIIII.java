package ru.kameshekf.servantmod.v121.internal;

import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2960;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIlIIIlllIllIlIIIlIIIII.class */
public final class lIIlIIIlllIllIlIIIlIIIII extends Record implements class_8710 {
    private final byte[] data;
    public static final class_8710.class_9154<lIIlIIIlllIllIlIIIlIIIII> ID = new class_8710.class_9154<>(class_2960.method_60655(NativeEngine.s(8557), NativeEngine.s(8560)));
    public static final class_9139<ByteBuf, lIIlIIIlllIllIlIIIlIIIII> CODEC = class_8710.method_56484((liiliiilllilliliiiliiiii, byteBuf) -> {
        byteBuf.writeBytes(liiliiilllilliliiiliiiii.data);
    }, byteBuf2 -> {
        byte[] bArr = new byte[byteBuf2.readableBytes()];
        byteBuf2.readBytes(bArr);
        return new lIIlIIIlllIllIlIIIlIIIII(bArr);
    });

    public lIIlIIIlllIllIlIIIlIIIII(byte[] bArr) {
        this.data = bArr;
    }

    public class_8710.class_9154<? extends class_8710> method_56479() {
        return ID;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, lIIlIIIlllIllIlIIIlIIIII.class), lIIlIIIlllIllIlIIIlIIIII.class, "data", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIlIIIlllIllIlIIIlIIIII;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, lIIlIIIlllIllIlIIIlIIIII.class), lIIlIIIlllIllIlIIIlIIIII.class, "data", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIlIIIlllIllIlIIIlIIIII;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, lIIlIIIlllIllIlIIIlIIIII.class, Object.class), lIIlIIIlllIllIlIIIlIIIII.class, "data", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIlIIIlllIllIlIIIlIIIII;->data:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
    }

    public byte[] data() {
        return this.data;
    }
}
