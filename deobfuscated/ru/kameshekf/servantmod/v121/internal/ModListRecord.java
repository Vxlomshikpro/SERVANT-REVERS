package ru.kameshekf.servantmod.v121.internal;

import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2960;
import net.minecraft.class_8710;
import net.minecraft.class_9139;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/ModListRecord.class */
public final class ModListRecord extends Record implements class_8710 {
    private final byte[] data;
    public static final class_8710.class_9154<ModListRecord> ID = new class_8710.class_9154<>(class_2960.method_60655(NativeEngine.s(8557), NativeEngine.s(8559)));
    public static final class_9139<ByteBuf, ModListRecord> CODEC = class_8710.method_56484((iIIIIllIllIIIlIIlIIIllIl, byteBuf) -> {
        byteBuf.writeBytes(iIIIIllIllIIIlIIlIIIllIl.data);
    }, byteBuf2 -> {
        byte[] bArr = new byte[byteBuf2.readableBytes()];
        byteBuf2.readBytes(bArr);
        return new ModListRecord(bArr);
    });

    public ModListRecord(byte[] bArr) {
        this.data = bArr;
    }

    public class_8710.class_9154<? extends class_8710> method_56479() {
        return ID;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ModListRecord.class), ModListRecord.class, "data", "FIELD:Lru/kameshekf/servantmod/v121/internal/ModListRecord;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ModListRecord.class), ModListRecord.class, "data", "FIELD:Lru/kameshekf/servantmod/v121/internal/ModListRecord;->data:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ModListRecord.class, Object.class), ModListRecord.class, "data", "FIELD:Lru/kameshekf/servantmod/v121/internal/ModListRecord;->data:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
    }

    public byte[] data() {
        return this.data;
    }
}
