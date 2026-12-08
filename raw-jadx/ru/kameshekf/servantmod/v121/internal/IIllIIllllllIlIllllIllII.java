package ru.kameshekf.servantmod.v121.internal;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.net.NetworkInterface;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII.class */
@Environment(EnvType.CLIENT)
public final class IIllIIllllllIlIllllIllII {
    private static volatile IlIllllllIlIllllIlllIlII IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile lllllIlIIlllllIllIIIIlll f20IIIIIIII = null;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII.class */
    @Environment(EnvType.CLIENT)
    public static final class IlIllllllIlIllllIlllIlII extends Record {
        private final String masterHwid;
        private final String cpuHash;
        private final String boardHash;
        private final String diskHash;
        private final String osHash;
        private final String macHash;
        private final int cores;
        private final String osName;
        private final String osArch;
        private final byte[] signature;

        public IlIllllllIlIllllIlllIlII(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, byte[] bArr) {
            this.masterHwid = str;
            this.cpuHash = str2;
            this.boardHash = str3;
            this.diskHash = str4;
            this.osHash = str5;
            this.macHash = str6;
            this.cores = i;
            this.osName = str7;
            this.osArch = str8;
            this.signature = bArr;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, IlIllllllIlIllllIlllIlII.class), IlIllllllIlIllllIlllIlII.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->cores:I", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, IlIllllllIlIllllIlllIlII.class), IlIllllllIlIllllIlllIlII.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->cores:I", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, IlIllllllIlIllllIlllIlII.class, Object.class), IlIllllllIlIllllIlllIlII.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->cores:I", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$IlIllllllIlIllllIlllIlII;->signature:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public String masterHwid() {
            return this.masterHwid;
        }

        public String cpuHash() {
            return this.cpuHash;
        }

        public String boardHash() {
            return this.boardHash;
        }

        public String diskHash() {
            return this.diskHash;
        }

        public String osHash() {
            return this.osHash;
        }

        public String macHash() {
            return this.macHash;
        }

        public int cores() {
            return this.cores;
        }

        public String osName() {
            return this.osName;
        }

        public String osArch() {
            return this.osArch;
        }

        public byte[] signature() {
            return this.signature;
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll.class */
    @Environment(EnvType.CLIENT)
    static final class lllllIlIIlllllIllIIIIlll extends Record {
        final String cpuId;
        final String boardId;
        final String diskId;
        final String osId;
        final String macId;
        final int cores;
        final String osName;
        final String osArch;

        lllllIlIIlllllIllIIIIlll(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7) {
            this.cpuId = str;
            this.boardId = str2;
            this.diskId = str3;
            this.osId = str4;
            this.macId = str5;
            this.cores = i;
            this.osName = str6;
            this.osArch = str7;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, lllllIlIIlllllIllIIIIlll.class), lllllIlIIlllllIllIIIIlll.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->cores:I", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, lllllIlIIlllllIllIIIIlll.class), lllllIlIIlllllIllIIIIlll.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->cores:I", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, lllllIlIIlllllIllIIIIlll.class, Object.class), lllllIlIIlllllIllIIIIlll.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->cores:I", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/IIllIIllllllIlIllllIllII$lllllIlIIlllllIllIIIIlll;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public String cpuId() {
            return this.cpuId;
        }

        public String boardId() {
            return this.boardId;
        }

        public String diskId() {
            return this.diskId;
        }

        public String osId() {
            return this.osId;
        }

        public String macId() {
            return this.macId;
        }

        public int cores() {
            return this.cores;
        }

        public String osName() {
            return this.osName;
        }

        public String osArch() {
            return this.osArch;
        }
    }

    public static void IIIIIIII() {
        CompletableFuture.runAsync(() -> {
            try {
                IlIIIIIIIlIIIIlllIIIlIll.IIIIIIII();
                m34IIIIIIII();
            } catch (Throwable th) {
            }
        });
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static lllllIlIIlllllIllIIIIlll m34IIIIIIII() {
        String strIIIIIlll;
        String strIIIIIllI;
        String strIIIIlIII;
        String strIIIIIlIl;
        if (f20IIIIIIII != null) {
            return f20IIIIIIII;
        }
        synchronized (IIllIIllllllIlIllllIllII.class) {
            if (f20IIIIIIII != null) {
                return f20IIIIIIII;
            }
            IlIIIIIIIlIIIIlllIIIlIll.IIIIIIII();
            String lowerCase = System.getProperty(NativeEngine.s(8399), NativeEngine.s(8400)).toLowerCase(Locale.ROOT);
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            String property = System.getProperty(NativeEngine.s(8399), NativeEngine.s(8400));
            String property2 = System.getProperty(NativeEngine.s(8401), NativeEngine.s(8400));
            String strIIIIllII = IIIIllII();
            if (lowerCase.contains(NativeEngine.s(8402))) {
                strIIIIIlll = IIIIIIlI();
                strIIIIIllI = IIIIIIll();
                strIIIIlIII = IIIIIlII();
                strIIIIIlIl = IIIIIIIl();
            } else if (lowerCase.contains(NativeEngine.s(8403))) {
                strIIIIIlll = IIIIlIlI();
                strIIIIIllI = IIIIlIIl();
                strIIIIlIII = IIIIlIll();
                strIIIIIlIl = strIIIIIllI;
            } else {
                strIIIIIlll = IIIIIlll();
                strIIIIIllI = IIIIIllI();
                strIIIIlIII = IIIIlIII();
                strIIIIIlIl = IIIIIlIl();
            }
            if (strIIIIIlll == null || strIIIIIlll.trim().isEmpty()) {
                strIIIIIlll = "CPU-" + iAvailableProcessors + "-" + System.getenv(NativeEngine.s(8404)) + "-" + property2;
            }
            if (strIIIIIllI == null || strIIIIIllI.trim().isEmpty()) {
                strIIIIIllI = "BOARD-" + System.getProperty(NativeEngine.s(8405)) + "-" + System.getenv(NativeEngine.s(8406));
            }
            if (strIIIIlIII == null || strIIIIlIII.trim().isEmpty()) {
                strIIIIlIII = "DISK-" + IIIIllIl();
            }
            if (strIIIIIlIl == null || strIIIIIlIl.trim().isEmpty()) {
                strIIIIIlIl = "OS-" + System.getProperty(NativeEngine.s(8407)) + "-" + System.getProperty(NativeEngine.s(8408));
            }
            if (strIIIIllII == null || strIIIIllII.trim().isEmpty()) {
                strIIIIllII = "02:00:00:" + String.format(NativeEngine.s(8409), Integer.valueOf(iAvailableProcessors & 255), Integer.valueOf((property2.hashCode() >> 8) & 255), Integer.valueOf(property.hashCode() & 255));
            }
            f20IIIIIIII = new lllllIlIIlllllIllIIIIlll(strIIIIIlll.trim(), strIIIIIllI.trim(), strIIIIlIII.trim(), strIIIIIlIl.trim(), strIIIIllII.trim(), iAvailableProcessors, property, property2);
            return f20IIIIIIII;
        }
    }

    public static IlIllllllIlIllllIlllIlII IIIIIIII(byte[] bArr, long j, byte[] bArr2) {
        lllllIlIIlllllIllIIIIlll llllliliilllllilliiiilllM34IIIIIIII = m34IIIIIIII();
        String strIIIIIIII = IIIIIIII(llllliliilllllilliiiilllM34IIIIIIII.cpuId);
        String strIIIIIIII2 = IIIIIIII(llllliliilllllilliiiilllM34IIIIIIII.boardId);
        String strIIIIIIII3 = IIIIIIII(llllliliilllllilliiiilllM34IIIIIIII.diskId);
        String strIIIIIIII4 = IIIIIIII(llllliliilllllilliiiilllM34IIIIIIII.osId);
        String strIIIIIIII5 = IIIIIIII(llllliliilllllilliiiilllM34IIIIIIII.macId);
        String strIIIIIIII6 = IIIIIIII(IIIIIIIl((strIIIIIIII + ":" + strIIIIIIII2 + ":" + strIIIIIIII3 + ":" + strIIIIIIII4 + ":" + strIIIIIIII5).getBytes(StandardCharsets.UTF_8), bArr2));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(strIIIIIIII6.getBytes(StandardCharsets.UTF_8));
            byteArrayOutputStream.write(bArr);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(j);
            dataOutputStream.flush();
        } catch (IOException e) {
        }
        return new IlIllllllIlIllllIlllIlII(strIIIIIIII6, strIIIIIIII, strIIIIIIII2, strIIIIIIII3, strIIIIIIII4, strIIIIIIII5, llllliliilllllilliiiilllM34IIIIIIII.cores, llllliliilllllilliiiilllM34IIIIIIII.osName, llllliliilllllilliiiilllM34IIIIIIII.osArch, IIIIIIIl(byteArrayOutputStream.toByteArray(), bArr2));
    }

    private static byte[] IIIIIIIl(byte[] bArr, byte[] bArr2) {
        return NativeEngine.computeHmacNative(bArr);
    }

    private static String IIIIIIIl() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                String strIIIIIIIl = IlIIIIIIIlIIIIlllIIIlIll.IIIIIIIl();
                if (strIIIIIIIl != null && !strIIIIIIIl.trim().isEmpty()) {
                    return strIIIIIIIl.trim();
                }
            } catch (Throwable th) {
            }
        }
        return "GUID-" + System.getProperty(NativeEngine.s(8407), "") + "-" + System.getProperty(NativeEngine.s(8408), "");
    }

    private static String IIIIIIlI() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                String strM41IIIIIIlI = IlIIIIIIIlIIIIlllIIIlIll.m41IIIIIIlI();
                if (strM41IIIIIIlI != null && !strM41IIIIIIlI.trim().isEmpty()) {
                    return strM41IIIIIIlI.trim();
                }
            } catch (Throwable th) {
            }
        }
        String str = System.getenv(NativeEngine.s(8404));
        return (str == null || str.isEmpty()) ? "CPU-" + Runtime.getRuntime().availableProcessors() + "-" + System.getProperty(NativeEngine.s(8401), NativeEngine.s(8410)) : str;
    }

    private static String IIIIIIll() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                String strIIIIIlII = IlIIIIIIIlIIIIlllIIIlIll.IIIIIlII();
                if (strIIIIIlII != null && !strIIIIIlII.trim().isEmpty() && !strIIIIIlII.equalsIgnoreCase(NativeEngine.s(8218))) {
                    return strIIIIIlII.trim();
                }
            } catch (Throwable th) {
            }
        }
        String str = System.getenv(NativeEngine.s(8406));
        return "BOARD-" + (str != null ? str : NativeEngine.s(8411)) + "-" + System.getProperty(NativeEngine.s(8405), NativeEngine.s(8400));
    }

    private static String IIIIIlII() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                String strIIIIIIll = IlIIIIIIIlIIIIlllIIIlIll.IIIIIIll();
                if (strIIIIIIll != null && !strIIIIIIll.trim().isEmpty()) {
                    return strIIIIIIll.trim();
                }
            } catch (Throwable th) {
            }
        }
        return IIIIllIl();
    }

    private static String IIIIIlIl() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            String strIIIIIIIl = IlIIIIIIIlIIIIlllIIIlIll.IIIIIIIl();
            if (strIIIIIIIl != null && !strIIIIIIIl.trim().isEmpty()) {
                return strIIIIIIIl.trim();
            }
        }
        try {
            Path path = Paths.get(NativeEngine.s(8412), new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                return Files.readString(path).trim();
            }
            Path path2 = Paths.get(NativeEngine.s(8413), new String[0]);
            if (Files.exists(path2, new LinkOption[0])) {
                return Files.readString(path2).trim();
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String IIIIIllI() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            String strIIIIIlII = IlIIIIIIIlIIIIlllIIIlIll.IIIIIlII();
            if (strIIIIIlII != null && !strIIIIIlII.trim().isEmpty() && !strIIIIIlII.equalsIgnoreCase(NativeEngine.s(8218))) {
                return strIIIIIlII.trim();
            }
        }
        try {
            String[] strArr = {NativeEngine.s(8414), NativeEngine.s(8415), NativeEngine.s(8416), NativeEngine.s(8417), NativeEngine.s(8418), NativeEngine.s(8419)};
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                try {
                    Path path = Paths.get(str, new String[0]);
                    if (Files.exists(path, new LinkOption[0]) && Files.isReadable(path)) {
                        String strTrim = Files.readString(path).trim();
                        if (!strTrim.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append(NativeEngine.s(8420));
                            }
                            sb.append(strTrim);
                        }
                    }
                } catch (Throwable th) {
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th2) {
            return null;
        }
    }

    private static String IIIIIlll() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            String strM41IIIIIIlI = IlIIIIIIIlIIIIlllIIIlIll.m41IIIIIIlI();
            if (strM41IIIIIIlI != null && !strM41IIIIIIlI.trim().isEmpty()) {
                return strM41IIIIIIlI.trim();
            }
        }
        try {
            Path path = Paths.get(NativeEngine.s(8421), new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                for (String str : Files.readAllLines(path)) {
                    if (str.startsWith(NativeEngine.s(8422)) || str.startsWith(NativeEngine.s(8423)) || str.startsWith(NativeEngine.s(8424))) {
                        return str.trim();
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String IIIIlIII() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            String strIIIIIIll = IlIIIIIIIlIIIIlllIIIlIll.IIIIIIll();
            if (strIIIIIIll != null && !strIIIIIIll.trim().isEmpty()) {
                return strIIIIIIll.trim();
            }
        }
        try {
            Path path = Paths.get(NativeEngine.s(8425), new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                Iterator<String> it = Files.readAllLines(path).iterator();
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (!strTrim.startsWith(NativeEngine.s(8426)) && strTrim.contains(NativeEngine.s(8427))) {
                        return strTrim.substring(strTrim.indexOf(NativeEngine.s(8427)) + 5).split(NativeEngine.s(8428))[0].replace(NativeEngine.s(8429), "").replace(NativeEngine.s(8430), "").trim();
                    }
                }
            }
            Path path2 = Paths.get(NativeEngine.s(8431), new String[0]);
            if (Files.isDirectory(path2, new LinkOption[0])) {
                Stream<Path> list = Files.list(path2);
                try {
                    Optional optionalFindFirst = list.map(path3 -> {
                        return path3.getFileName().toString();
                    }).sorted().findFirst();
                    if (optionalFindFirst.isPresent()) {
                        String str = (String) optionalFindFirst.get();
                        if (list != null) {
                            list.close();
                        }
                        return str;
                    }
                    if (list != null) {
                        list.close();
                    }
                } catch (Throwable th) {
                    if (list != null) {
                        try {
                            list.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
                return null;
            }
            return null;
        } catch (Throwable th3) {
            return null;
        }
    }

    private static String IIIIlIIl() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(NativeEngine.s(8432), NativeEngine.s(8433), NativeEngine.s(8434), NativeEngine.s(8435)).start().getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return null;
                    }
                    if (line.contains(NativeEngine.s(8436))) {
                        String[] strArrSplit = line.split(NativeEngine.s(8437));
                        if (strArrSplit.length > 1) {
                            String strTrim = strArrSplit[1].replace(NativeEngine.s(8429), "").trim();
                            bufferedReader.close();
                            return strTrim;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                return null;
            }
        } catch (Throwable th3) {
            return null;
        }
    }

    private static String IIIIlIlI() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(NativeEngine.s(8438), NativeEngine.s(8439), NativeEngine.s(8440)).start().getInputStream()));
            try {
                String line = bufferedReader.readLine();
                if (line == null || line.isEmpty()) {
                    bufferedReader.close();
                    return null;
                }
                String strTrim = line.trim();
                bufferedReader.close();
                return strTrim;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            return null;
        }
        return null;
    }

    private static String IIIIlIll() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(NativeEngine.s(8441), NativeEngine.s(8442), NativeEngine.s(8352)).start().getInputStream()));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return null;
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                return null;
            } while (!line.contains(NativeEngine.s(8443)));
            String strTrim = line.replace(NativeEngine.s(8443), "").trim();
            bufferedReader.close();
            return strTrim;
        } catch (Throwable th3) {
            return null;
        }
    }

    private static String IIIIllII() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return null;
            }
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (!networkInterfaceNextElement.isLoopback() && !networkInterfaceNextElement.isVirtual() && networkInterfaceNextElement.isUp() && (hardwareAddress = networkInterfaceNextElement.getHardwareAddress()) != null && hardwareAddress.length != 0) {
                    boolean z = true;
                    for (byte b : hardwareAddress) {
                        if (b != 0) {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < hardwareAddress.length; i++) {
                            sb.append(String.format(NativeEngine.s(8444), Byte.valueOf(hardwareAddress[i])));
                            if (i < hardwareAddress.length - 1) {
                                sb.append(NativeEngine.s(8271));
                            }
                        }
                        return sb.toString();
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String IIIIllIl() {
        try {
            return String.valueOf(new File(NativeEngine.s(8365)).getTotalSpace());
        } catch (Throwable th) {
            return NativeEngine.s(8445);
        }
    }

    public static String IIIIIIII(String str) {
        try {
            return IIIIIIII(MessageDigest.getInstance(NativeEngine.s(8360)).digest(str.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException(NativeEngine.s(8446), e);
        }
    }

    public static String IIIIIIII(byte[] bArr, byte[] bArr2) {
        return IIIIIIII(m35IIIIIIII(bArr, bArr2));
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m35IIIIIIII(byte[] bArr, byte[] bArr2) {
        try {
            Mac mac = Mac.getInstance(NativeEngine.s(8447));
            mac.init(new SecretKeySpec(bArr2, NativeEngine.s(8447)));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new RuntimeException(NativeEngine.s(8448), e);
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m36IIIIIIII() {
        lllllIlIIlllllIllIIIIlll llllliliilllllilliiiilllM34IIIIIIII = m34IIIIIIII();
        return IIIIIIII(llllliliilllllilliiiilllM34IIIIIIII.cpuId + ":" + llllliliilllllilliiiilllM34IIIIIIII.boardId + ":" + llllliliilllllilliiiilllM34IIIIIIII.diskId + ":" + llllliliilllllilliiiilllM34IIIIIIII.osId);
    }

    public static String IIIIIIII(byte[] bArr) {
        return NativeEngine.bytesToHex(bArr);
    }
}
