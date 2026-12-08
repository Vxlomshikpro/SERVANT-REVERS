package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII.class */
public final class IlIIlIIllllllIIIIlIlIlII {
    private static volatile IIIlIIlIIlIlIllIlIIlIlII IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile IlllIIIlIIIllIIlIIllIIlI f165IIIIIIII = null;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII.class */
    public static final class IIIlIIlIIlIlIllIlIIlIlII extends Record {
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

        public IIIlIIlIIlIlIllIlIIlIlII(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, byte[] bArr) {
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, IIIlIIlIIlIlIllIlIIlIlII.class), IIIlIIlIIlIlIllIlIIlIlII.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, IIIlIIlIIlIlIllIlIIlIlII.class), IIIlIIlIIlIlIllIlIIlIlII.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, IIIlIIlIIlIlIllIlIIlIlII.class, Object.class), IIIlIIlIIlIlIllIlIIlIlII.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IIIlIIlIIlIlIllIlIIlIlII;->signature:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI.class */
    static final class IlllIIIlIIIllIIlIIllIIlI extends Record {
        final String cpuId;
        final String boardId;
        final String diskId;
        final String osId;
        final String macId;
        final int cores;
        final String osName;
        final String osArch;

        IlllIIIlIIIllIIlIIllIIlI(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7) {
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, IlllIIIlIIIllIIlIIllIIlI.class), IlllIIIlIIIllIIlIIllIIlI.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, IlllIIIlIIIllIIlIIllIIlI.class), IlllIIIlIIIllIIlIIllIIlI.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, IlllIIIlIIIllIIlIIllIIlI.class, Object.class), IlllIIIlIIIllIIlIIllIIlI.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IlIIlIIllllllIIIIlIlIlII$IlllIIIlIIIllIIlIIllIIlI;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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
                IIIllIlllllllIIIlIlIIIIl.IIIIIIII();
                m181IIIIIIII();
            } catch (Throwable th) {
            }
        });
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static IlllIIIlIIIllIIlIIllIIlI m181IIIIIIII() {
        String strIIIIIlll;
        String strIIIIIllI;
        String strIIIIlIII;
        String strIIIIIlIl;
        if (f165IIIIIIII != null) {
            return f165IIIIIIII;
        }
        synchronized (IlIIlIIllllllIIIIlIlIlII.class) {
            if (f165IIIIIIII != null) {
                return f165IIIIIIII;
            }
            IIIllIlllllllIIIlIlIIIIl.IIIIIIII();
            String lowerCase = System.getProperty(NativeEngine.s(12560), NativeEngine.s(12599)).toLowerCase(Locale.ROOT);
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            String property = System.getProperty(NativeEngine.s(12560), NativeEngine.s(12599));
            String property2 = System.getProperty(NativeEngine.s(12600), NativeEngine.s(12599));
            String strIIIIllII = IIIIllII();
            if (lowerCase.contains(NativeEngine.s(12366))) {
                strIIIIIlll = IIIIIIlI();
                strIIIIIllI = IIIIIIll();
                strIIIIlIII = IIIIIlII();
                strIIIIIlIl = IIIIIIIl();
            } else if (lowerCase.contains(NativeEngine.s(12362))) {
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
                strIIIIIlll = "CPU-" + iAvailableProcessors + "-" + System.getenv(NativeEngine.s(12601)) + "-" + property2;
            }
            if (strIIIIIllI == null || strIIIIIllI.trim().isEmpty()) {
                strIIIIIllI = "BOARD-" + System.getProperty(NativeEngine.s(12602)) + "-" + System.getenv(NativeEngine.s(12603));
            }
            if (strIIIIlIII == null || strIIIIlIII.trim().isEmpty()) {
                strIIIIlIII = "DISK-" + IIIIllIl();
            }
            if (strIIIIIlIl == null || strIIIIIlIl.trim().isEmpty()) {
                strIIIIIlIl = "OS-" + System.getProperty(NativeEngine.s(12604)) + "-" + System.getProperty(NativeEngine.s(12356));
            }
            if (strIIIIllII == null || strIIIIllII.trim().isEmpty()) {
                strIIIIllII = "02:00:00:" + IIIIIIII(iAvailableProcessors) + ":" + IIIIIIII(property2.hashCode() >> 8) + ":" + IIIIIIII(property.hashCode());
            }
            f165IIIIIIII = new IlllIIIlIIIllIIlIIllIIlI(strIIIIIlll.trim(), strIIIIIllI.trim(), strIIIIlIII.trim(), strIIIIIlIl.trim(), strIIIIllII.trim(), iAvailableProcessors, property, property2);
            return f165IIIIIIII;
        }
    }

    public static IIIlIIlIIlIlIllIlIIlIlII IIIIIIII(byte[] bArr, long j, byte[] bArr2) {
        IlllIIIlIIIllIIlIIllIIlI illlIIIlIIIllIIlIIllIIlIM181IIIIIIII = m181IIIIIIII();
        String strIIIIIIII = IIIIIIII(illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.cpuId);
        String strIIIIIIII2 = IIIIIIII(illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.boardId);
        String strIIIIIIII3 = IIIIIIII(illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.diskId);
        String strIIIIIIII4 = IIIIIIII(illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.osId);
        String strIIIIIIII5 = IIIIIIII(illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.macId);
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
        return new IIIlIIlIIlIlIllIlIIlIlII(strIIIIIIII6, strIIIIIIII, strIIIIIIII2, strIIIIIIII3, strIIIIIIII4, strIIIIIIII5, illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.cores, illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.osName, illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.osArch, IIIIIIIl(byteArrayOutputStream.toByteArray(), bArr2));
    }

    private static byte[] IIIIIIIl(byte[] bArr, byte[] bArr2) {
        return NativeEngine.computeHmacNative(bArr);
    }

    private static String IIIIIIIl() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                String strIIIIIIIl = IIIllIlllllllIIIlIlIIIIl.IIIIIIIl();
                if (strIIIIIIIl != null && !strIIIIIIIl.trim().isEmpty()) {
                    return strIIIIIIIl.trim();
                }
            } catch (Throwable th) {
            }
        }
        return "GUID-" + System.getProperty(NativeEngine.s(12604), "") + "-" + System.getProperty(NativeEngine.s(12356), "");
    }

    private static String IIIIIIlI() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                String strM159IIIIIIlI = IIIllIlllllllIIIlIlIIIIl.m159IIIIIIlI();
                if (strM159IIIIIIlI != null && !strM159IIIIIIlI.trim().isEmpty()) {
                    return strM159IIIIIIlI.trim();
                }
            } catch (Throwable th) {
            }
        }
        String str = System.getenv(NativeEngine.s(12601));
        return (str == null || str.isEmpty()) ? "CPU-" + Runtime.getRuntime().availableProcessors() + "-" + System.getProperty(NativeEngine.s(12600), NativeEngine.s(12605)) : str;
    }

    private static String IIIIIIll() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                String strIIIIIlII = IIIllIlllllllIIIlIlIIIIl.IIIIIlII();
                if (strIIIIIlII != null && !strIIIIIlII.trim().isEmpty() && !strIIIIIlII.equalsIgnoreCase(NativeEngine.s(12395))) {
                    return strIIIIIlII.trim();
                }
            } catch (Throwable th) {
            }
        }
        String str = System.getenv(NativeEngine.s(12603));
        return "BOARD-" + (str != null ? str : NativeEngine.s(12606)) + "-" + System.getProperty(NativeEngine.s(12602), NativeEngine.s(12599));
    }

    private static String IIIIIlII() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                String strIIIIIIll = IIIllIlllllllIIIlIlIIIIl.IIIIIIll();
                if (strIIIIIIll != null && !strIIIIIIll.trim().isEmpty()) {
                    return strIIIIIIll.trim();
                }
            } catch (Throwable th) {
            }
        }
        return IIIIllIl();
    }

    private static String IIIIIlIl() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            String strIIIIIIIl = IIIllIlllllllIIIlIlIIIIl.IIIIIIIl();
            if (strIIIIIIIl != null && !strIIIIIIIl.trim().isEmpty()) {
                return strIIIIIIIl.trim();
            }
        }
        try {
            Path path = Paths.get(NativeEngine.s(12607), new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                return Files.readString(path).trim();
            }
            Path path2 = Paths.get(NativeEngine.s(12608), new String[0]);
            if (Files.exists(path2, new LinkOption[0])) {
                return Files.readString(path2).trim();
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String IIIIIllI() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            String strIIIIIlII = IIIllIlllllllIIIlIlIIIIl.IIIIIlII();
            if (strIIIIIlII != null && !strIIIIIlII.trim().isEmpty() && !strIIIIIlII.equalsIgnoreCase(NativeEngine.s(12395))) {
                return strIIIIIlII.trim();
            }
        }
        try {
            String[] strArr = {NativeEngine.s(12609), NativeEngine.s(12610), NativeEngine.s(12611), NativeEngine.s(12612), NativeEngine.s(12613), NativeEngine.s(12614)};
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                try {
                    Path path = Paths.get(str, new String[0]);
                    if (Files.exists(path, new LinkOption[0]) && Files.isReadable(path)) {
                        String strTrim = Files.readString(path).trim();
                        if (!strTrim.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append(NativeEngine.s(12615));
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
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            String strM159IIIIIIlI = IIIllIlllllllIIIlIlIIIIl.m159IIIIIIlI();
            if (strM159IIIIIIlI != null && !strM159IIIIIIlI.trim().isEmpty()) {
                return strM159IIIIIIlI.trim();
            }
        }
        try {
            Path path = Paths.get(NativeEngine.s(12616), new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                for (String str : Files.readAllLines(path)) {
                    if (str.startsWith(NativeEngine.s(12617)) || str.startsWith(NativeEngine.s(12618)) || str.startsWith(NativeEngine.s(12619))) {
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
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            String strIIIIIIll = IIIllIlllllllIIIlIlIIIIl.IIIIIIll();
            if (strIIIIIIll != null && !strIIIIIIll.trim().isEmpty()) {
                return strIIIIIIll.trim();
            }
        }
        try {
            Path path = Paths.get(NativeEngine.s(12620), new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                Iterator<String> it = Files.readAllLines(path).iterator();
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (!strTrim.startsWith(NativeEngine.s(12621)) && strTrim.contains(NativeEngine.s(12622))) {
                        return strTrim.substring(strTrim.indexOf(NativeEngine.s(12622)) + 5).split(NativeEngine.s(12623))[0].replace(NativeEngine.s(12624), "").replace(NativeEngine.s(12625), "").trim();
                    }
                }
            }
            Path path2 = Paths.get(NativeEngine.s(12626), new String[0]);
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
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(NativeEngine.s(12627), NativeEngine.s(12628), NativeEngine.s(12629), NativeEngine.s(12630)).start().getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return null;
                    }
                    if (line.contains(NativeEngine.s(12631))) {
                        String[] strArrSplit = line.split(NativeEngine.s(12632));
                        if (strArrSplit.length > 1) {
                            String strTrim = strArrSplit[1].replace(NativeEngine.s(12624), "").trim();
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
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(NativeEngine.s(12633), NativeEngine.s(12634), NativeEngine.s(12635)).start().getInputStream()));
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
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(NativeEngine.s(12636), NativeEngine.s(12637), NativeEngine.s(12529)).start().getInputStream()));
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
            } while (!line.contains(NativeEngine.s(12638)));
            String strTrim = line.replace(NativeEngine.s(12638), "").trim();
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
                            sb.append(IIIIIIII(hardwareAddress[i]));
                            if (i < hardwareAddress.length - 1) {
                                sb.append(NativeEngine.s(12448));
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
            return String.valueOf(new File(NativeEngine.s(12552)).getTotalSpace());
        } catch (Throwable th) {
            return NativeEngine.s(12639);
        }
    }

    public static String IIIIIIII(String str) {
        try {
            return IIIIIIII(MessageDigest.getInstance(NativeEngine.s(12317)).digest(str.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException(NativeEngine.s(12640), e);
        }
    }

    public static String IIIIIIII(byte[] bArr, byte[] bArr2) {
        return IIIIIIII(m182IIIIIIII(bArr, bArr2));
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m182IIIIIIII(byte[] bArr, byte[] bArr2) {
        try {
            Mac mac = Mac.getInstance(NativeEngine.s(12641));
            mac.init(new SecretKeySpec(bArr2, NativeEngine.s(12641)));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new RuntimeException(NativeEngine.s(12642), e);
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m183IIIIIIII() {
        IlllIIIlIIIllIIlIIllIIlI illlIIIlIIIllIIlIIllIIlIM181IIIIIIII = m181IIIIIIII();
        return IIIIIIII(illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.cpuId + ":" + illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.boardId + ":" + illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.diskId + ":" + illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.osId + ":" + illlIIIlIIIllIIlIIllIIlIM181IIIIIIII.macId);
    }

    private static String IIIIIIII(int i) {
        int i2 = i & 255;
        int i3 = i2 >>> 4;
        int i4 = i2 & 15;
        return new String(new char[]{(char) (i3 < 10 ? 48 + i3 : 97 + (i3 - 10)), (char) (i4 < 10 ? 48 + i4 : 97 + (i4 - 10))});
    }

    public static String IIIIIIII(byte[] bArr) {
        return NativeEngine.bytesToHex(bArr);
    }
}
