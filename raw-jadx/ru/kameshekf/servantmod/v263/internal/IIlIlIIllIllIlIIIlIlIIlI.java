package ru.kameshekf.servantmod.v263.internal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import java.util.zip.CRC32;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI.class */
public final class IIlIlIIllIllIlIIIlIlIIlI {
    private static final byte IIIIIIll = 1;
    private static final byte IIIIIlII = 2;
    private static final byte IIIIIlIl = 3;
    private static final byte IIIIIllI = 4;
    private static final byte IIIIIlll = 5;
    public static final byte IIIIIIII = 6;
    public static final byte IIIIIIIl = 7;
    public static final byte IIIIIIlI = 8;
    private static final byte IIIIlIII = 9;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile byte[] f152IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static long f153IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private static final long f157IIIIIIlI = 15000;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f154IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile boolean f155IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile long f156IIIIIIIl = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Map<String, IIIIIlIlIllllllIlIlIIllI> f158IIIIIIII = new ConcurrentHashMap();

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private static volatile boolean f159IIIIIIlI = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f160IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private static volatile long f161IIIIIIll = 0;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI.class */
    static final class IIIIIlIlIllllllIlIlIIllI extends Record {
        final String hash;
        final long cachedAt;
        final long quickCheck;

        IIIIIlIlIllllllIlIlIIllI(String str, long j, long j2) {
            this.hash = str;
            this.cachedAt = j;
            this.quickCheck = j2;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, IIIIIlIlIllllllIlIlIIllI.class), IIIIIlIlIllllllIlIlIIllI.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->quickCheck:J").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, IIIIIlIlIllllllIlIlIIllI.class), IIIIIlIlIllllllIlIlIIllI.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->quickCheck:J").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, IIIIIlIlIllllllIlIlIIllI.class, Object.class), IIIIIlIlIllllllIlIlIIllI.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$IIIIIlIlIllllllIlIlIIllI;->quickCheck:J").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public String hash() {
            return this.hash;
        }

        public long cachedAt() {
            return this.cachedAt;
        }

        public long quickCheck() {
            return this.quickCheck;
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI.class */
    static final class llIIlIIIIlIIlllIllllIIlI extends Record {
        final String id;
        final String name;
        final String version;
        final String file;
        final long size;
        final String sha256;

        llIIlIIIIlIIlllIllllIIlI(String str, String str2, String str3, String str4, long j, String str5) {
            this.id = str;
            this.name = str2;
            this.version = str3;
            this.file = str4;
            this.size = j;
            this.sha256 = str5;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, llIIlIIIIlIIlllIllllIIlI.class), llIIlIIIIlIIlllIllllIIlI.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, llIIlIIIIlIIlllIllllIIlI.class), llIIlIIIIlIIlllIllllIIlI.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, llIIlIIIIlIIlllIllllIIlI.class, Object.class), llIIlIIIIlIIlllIllllIIlI.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$llIIlIIIIlIIlllIllllIIlI;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public String id() {
            return this.id;
        }

        public String name() {
            return this.name;
        }

        public String version() {
            return this.version;
        }

        public String file() {
            return this.file;
        }

        public long size() {
            return this.size;
        }

        public String sha256() {
            return this.sha256;
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII.class */
    public static final class lllIIlllIllllIIIIlllIlII extends Record {
        private final String id;
        private final String name;
        private final String file;
        private final long size;
        private final String sha256;
        private final boolean enabled;

        public lllIIlllIllllIIIIlllIlII(String str, String str2, String str3, long j, String str4, boolean z) {
            this.id = str;
            this.name = str2;
            this.file = str3;
            this.size = j;
            this.sha256 = str4;
            this.enabled = z;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, lllIIlllIllllIIIIlllIlII.class), lllIIlllIllllIIIIlllIlII.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, lllIIlllIllllIIIIlllIlII.class), lllIIlllIllllIIIIlllIlII.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, lllIIlllIllllIIIIlllIlII.class, Object.class), lllIIlllIllllIIIIlllIlII.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/internal/IIlIlIIllIllIlIIIlIlIIlI$lllIIlllIllllIIIIlllIlII;->enabled:Z").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public String id() {
            return this.id;
        }

        public String name() {
            return this.name;
        }

        public String file() {
            return this.file;
        }

        public long size() {
            return this.size;
        }

        public String sha256() {
            return this.sha256;
        }

        public boolean enabled() {
            return this.enabled;
        }
    }

    public static void IIIIIIII() {
        IlIIlIIllllllIIIIlIlIlII.IIIIIIII();
        ClientPlayNetworking.registerGlobalReceiver(IIlIlllllllIIlllIllllIII.ID, (iIlIlllllllIIlllIllllIII, context) -> {
            byte[] bArrData = iIlIlllllllIIlllIllllIII.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            IIIIIIII(bArrData, context);
        });
    }

    private static void IIIIIIII(byte[] bArr, ClientPlayNetworking.Context context) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                byte b = dataInputStream.readByte();
                if (b == 1) {
                    byte[] bArr2 = new byte[32];
                    dataInputStream.readFully(bArr2);
                    long j = dataInputStream.readLong();
                    boolean z = dataInputStream.readBoolean();
                    synchronized (IIlIlIIllIllIlIIIlIlIIlI.class) {
                        f152IIIIIIII = (byte[]) bArr2.clone();
                        f153IIIIIIII = 0L;
                    }
                    IIIIIIII(bArr2, j, z, context);
                } else if (b == 4) {
                    boolean z2 = dataInputStream.readBoolean();
                    boolean z3 = dataInputStream.readBoolean();
                    f154IIIIIIII = z2;
                    f155IIIIIIIl = z3;
                } else if (b == 8) {
                    new Thread(() -> {
                        try {
                            IIIIIlIl();
                            IIIIIIIl();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }, NativeEngine.s(12643)).start();
                }
                dataInputStream.close();
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void IIIIIIII(byte[] bArr, long j, boolean z, ClientPlayNetworking.Context context) {
        String string;
        try {
            String scoreboardName = null;
            User user = Minecraft.getInstance().getUser();
            if (user != null) {
                scoreboardName = user.getName();
            }
            if ((scoreboardName == null || scoreboardName.isEmpty()) && context.player() != null) {
                scoreboardName = context.player().getScoreboardName();
            }
            UUID profileId = null;
            if (context.player() != null) {
                profileId = context.player().getUUID();
            }
            if (profileId == null && context.client().player != null) {
                profileId = context.client().player.getUUID();
            }
            if (profileId == null && user != null) {
                profileId = user.getProfileId();
            }
            String property = System.getProperty(NativeEngine.s(12644));
            boolean z2 = (property == null || property.trim().isEmpty()) ? false : true;
            if (scoreboardName == null || scoreboardName.trim().isEmpty()) {
                string = profileId != null ? profileId.toString() : "";
            } else {
                string = scoreboardName.trim().toLowerCase(Locale.ROOT);
            }
            String str = string;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.write(bArr);
            dataOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            dataOutputStream.writeLong(j);
            dataOutputStream.flush();
            byte[] bArrM170IIIIIIII = m170IIIIIIII();
            byte[] bArrIIIIIIII = IIIIIIII(byteArrayOutputStream.toByteArray(), bArrM170IIIIIIII);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.writeByte(2);
            dataOutputStream2.writeLong(System.currentTimeMillis());
            dataOutputStream2.write(bArrIIIIIIII);
            dataOutputStream2.writeBoolean(z2);
            if (z2) {
                dataOutputStream2.writeUTF(property.trim());
            }
            dataOutputStream2.writeUTF(profileId != null ? profileId.toString() : str);
            IlIIlIIllllllIIIIlIlIlII.IIIlIIlIIlIlIllIlIIlIlII iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII = IlIIlIIllllllIIIIlIlIlII.IIIIIIII(bArr, j, bArrM170IIIIIIII);
            dataOutputStream2.writeBoolean(true);
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.masterHwid());
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.cpuHash());
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.boardHash());
            Arrays.fill(bArrM170IIIIIIII, (byte) 0);
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.diskHash());
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.osHash());
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.macHash());
            dataOutputStream2.writeInt(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.cores());
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.osName());
            dataOutputStream2.writeUTF(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.osArch());
            dataOutputStream2.write(iIIlIIlIIlIlIllIlIIlIlIIIIIIIIII.signature());
            dataOutputStream2.flush();
            ClientPlayNetworking.send(new IIlIlllllllIIlllIllllIII(byteArrayOutputStream2.toByteArray()));
            if (z) {
                CompletableFuture.runAsync(() -> {
                    IIIIIlIl();
                    IIIIIIIl();
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void IIIIIIII(byte[] bArr) throws IOException {
        if (f152IIIIIIII == null) {
            throw new IOException(NativeEngine.s(12645));
        }
        long j = f153IIIIIIII + 1;
        f153IIIIIIII = j;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(NativeEngine.s(12646));
        dataOutputStream.write(f152IIIIIIII);
        dataOutputStream.writeLong(j);
        dataOutputStream.write(bArr);
        try {
            byte[] bArrM161IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m161IIIIIIII(byteArrayOutputStream.toByteArray());
            if (bArrM161IIIIIIII == null || bArrM161IIIIIIII.length != 32) {
                throw new IOException(NativeEngine.s(12648));
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.writeByte(9);
            dataOutputStream2.writeLong(j);
            dataOutputStream2.writeInt(bArr.length);
            dataOutputStream2.write(bArr);
            dataOutputStream2.write(bArrM161IIIIIIII);
            ClientPlayNetworking.send(new IIlIlllllllIIlllIllllIII(byteArrayOutputStream2.toByteArray()));
        } catch (Throwable th) {
            throw new IOException(NativeEngine.s(12647), th);
        }
    }

    private static synchronized void IIIIIlIl() {
        try {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (ModContainer modContainer : FabricLoader.getInstance().getAllMods()) {
                try {
                    String id = modContainer.getMetadata().getId();
                    String name = modContainer.getMetadata().getName();
                    String friendlyString = modContainer.getMetadata().getVersion().getFriendlyString();
                    String string = null;
                    long size = -1;
                    String strM169IIIIIIII = null;
                    try {
                        ModOrigin origin = modContainer.getOrigin();
                        if (origin.getKind() == ModOrigin.Kind.PATH) {
                            List paths = origin.getPaths();
                            if (paths != null && !paths.isEmpty()) {
                                Path path = (Path) paths.get(0);
                                if (Files.isRegularFile(path, new LinkOption[0])) {
                                    string = path.getFileName().toString();
                                    size = Files.size(path);
                                    strM169IIIIIIII = m169IIIIIIII(path);
                                    if (strM169IIIIIIII != null) {
                                        hashSet.add(strM169IIIIIIII);
                                    }
                                    hashSet.add(string.toLowerCase(Locale.ROOT));
                                }
                            }
                        } else if (origin.getKind() == ModOrigin.Kind.NESTED) {
                            String parentModId = origin.getParentModId();
                            if (!NativeEngine.s(12649).equals(parentModId) || !id.startsWith(NativeEngine.s(12650))) {
                                string = "[nested:" + parentModId + "]";
                            }
                        }
                    } catch (Throwable th) {
                    }
                    arrayList.add(new llIIlIIIIlIIlllIllllIIlI(id, name, friendlyString, string, size, strM169IIIIIIII));
                } catch (Throwable th2) {
                }
            }
            try {
                Path pathResolve = FabricLoader.getInstance().getGameDir().resolve(NativeEngine.s(12651));
                if (Files.isDirectory(pathResolve, new LinkOption[0])) {
                    Stream<Path> streamWalk = Files.walk(pathResolve, 2, new FileVisitOption[0]);
                    try {
                        streamWalk.filter(path2 -> {
                            return Files.isRegularFile(path2, new LinkOption[0]);
                        }).forEach(path3 -> {
                            try {
                                String string2 = path3.getFileName().toString();
                                String lowerCase = string2.toLowerCase(Locale.ROOT);
                                if ((lowerCase.endsWith(NativeEngine.s(12659)) || lowerCase.endsWith(NativeEngine.s(12660)) || lowerCase.endsWith(NativeEngine.s(12654))) && !hashSet.contains(lowerCase)) {
                                    long size2 = Files.size(path3);
                                    String strM169IIIIIIII2 = m169IIIIIIII(path3);
                                    if (strM169IIIIIIII2 != null && hashSet.contains(strM169IIIIIIII2)) {
                                        return;
                                    }
                                    arrayList.add(new llIIlIIIIlIIlllIllllIIlI(string2.replace(NativeEngine.s(12659), "").replace(NativeEngine.s(12661), "").replace(NativeEngine.s(12654), ""), string2, NativeEngine.s(12599), string2, size2, strM169IIIIIIII2));
                                    if (strM169IIIIIIII2 != null) {
                                        hashSet.add(strM169IIIIIIII2);
                                    }
                                    hashSet.add(lowerCase);
                                }
                            } catch (Throwable th3) {
                            }
                        });
                        if (streamWalk != null) {
                            streamWalk.close();
                        }
                    } catch (Throwable th3) {
                        if (streamWalk != null) {
                            try {
                                streamWalk.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
            }
            int size2 = arrayList.size();
            if (size2 <= 80) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(size2);
                IIIIIIII(dataOutputStream, arrayList);
                dataOutputStream.flush();
                IIIIIIII(byteArrayOutputStream.toByteArray());
            } else {
                int i = 0;
                while (i < size2) {
                    int iMin = Math.min(i + 50, size2);
                    boolean z = i == 0;
                    boolean z2 = iMin >= size2;
                    List listSubList = arrayList.subList(i, iMin);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
                    dataOutputStream2.writeByte(5);
                    dataOutputStream2.writeBoolean(z);
                    dataOutputStream2.writeBoolean(z2);
                    dataOutputStream2.writeInt(listSubList.size());
                    IIIIIIII(dataOutputStream2, (List<llIIlIIIIlIIlllIllllIIlI>) listSubList);
                    dataOutputStream2.flush();
                    IIIIIIII(byteArrayOutputStream2.toByteArray());
                    if (!z2) {
                        try {
                            Thread.sleep(25L);
                        } catch (InterruptedException e) {
                        }
                    }
                    i += 50;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void IIIIIIII(DataOutputStream dataOutputStream, List<llIIlIIIIlIIlllIllllIIlI> list) throws IOException {
        for (llIIlIIIIlIIlllIllllIIlI lliiliiiiliilllilllliili : list) {
            dataOutputStream.writeUTF(lliiliiiiliilllilllliili.id != null ? lliiliiiiliilllilllliili.id : "");
            dataOutputStream.writeUTF(lliiliiiiliilllilllliili.name != null ? lliiliiiiliilllilllliili.name : lliiliiiiliilllilllliili.id != null ? lliiliiiiliilllilllliili.id : "");
            dataOutputStream.writeUTF(lliiliiiiliilllilllliili.version != null ? lliiliiiiliilllilllliili.version : NativeEngine.s(12652));
            dataOutputStream.writeBoolean(lliiliiiiliilllilllliili.file != null);
            if (lliiliiiiliilllilllliili.file != null) {
                dataOutputStream.writeUTF(lliiliiiiliilllilllliili.file);
            }
            dataOutputStream.writeLong(lliiliiiiliilllilllliili.size);
            dataOutputStream.writeBoolean(lliiliiiiliilllilllliili.sha256 != null);
            if (lliiliiiiliilllilllliili.sha256 != null) {
                dataOutputStream.writeUTF(lliiliiiiliilllilllliili.sha256);
            }
        }
    }

    public static void IIIIIIIl() {
        try {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashMap map = new HashMap();
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft != null && minecraft.getResourcePackRepository() != null) {
                PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
                try {
                    hashSet2.addAll(resourcePackRepository.getSelectedIds());
                } catch (Throwable th) {
                }
                for (Pack pack : resourcePackRepository.getAvailablePacks()) {
                    if (pack != null) {
                        String id = pack.getId();
                        String string = pack.getTitle() != null ? pack.getTitle().getString() : id;
                        map.put(id, string);
                        if (id.startsWith(NativeEngine.s(12653))) {
                            map.put(id.substring(5), string);
                        }
                    }
                }
            }
            Path pathResolve = FabricLoader.getInstance().getGameDir().resolve(NativeEngine.s(12553));
            if (Files.isDirectory(pathResolve, new LinkOption[0])) {
                DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(pathResolve);
                try {
                    for (Path path : directoryStreamNewDirectoryStream) {
                        try {
                            String string2 = path.getFileName().toString();
                            String lowerCase = string2.toLowerCase(Locale.ROOT);
                            if (Files.isRegularFile(path, new LinkOption[0]) && lowerCase.endsWith(NativeEngine.s(12654))) {
                                long size = Files.size(path);
                                String strM169IIIIIIII = m169IIIIIIII(path);
                                arrayList.add(new lllIIlllIllllIIIIlllIlII("file/" + string2, (String) map.getOrDefault("file/" + string2, (String) map.getOrDefault(string2, string2)), string2, size, strM169IIIIIIII, hashSet2.contains("file/" + string2) || hashSet2.contains(string2) || hashSet2.contains("file/" + lowerCase) || hashSet2.contains(lowerCase)));
                                if (strM169IIIIIIII != null) {
                                    hashSet.add(strM169IIIIIIII);
                                }
                                hashSet.add(lowerCase);
                            } else if (Files.isDirectory(path, new LinkOption[0])) {
                                Path pathResolve2 = path.resolve(NativeEngine.s(12372));
                                String strM169IIIIIIII2 = Files.exists(pathResolve2, new LinkOption[0]) ? m169IIIIIIII(pathResolve2) : null;
                                arrayList.add(new lllIIlllIllllIIIIlllIlII("file/" + string2, (String) map.getOrDefault("file/" + string2, (String) map.getOrDefault(string2, string2)), string2, Files.exists(pathResolve2, new LinkOption[0]) ? Files.size(pathResolve2) : 0L, strM169IIIIIIII2, hashSet2.contains("file/" + string2) || hashSet2.contains(string2) || hashSet2.contains("file/" + lowerCase) || hashSet2.contains(lowerCase)));
                                if (strM169IIIIIIII2 != null) {
                                    hashSet.add(strM169IIIIIIII2);
                                }
                                hashSet.add(lowerCase);
                            }
                        } catch (Throwable th2) {
                        }
                    }
                    if (directoryStreamNewDirectoryStream != null) {
                        directoryStreamNewDirectoryStream.close();
                    }
                } catch (Throwable th3) {
                    if (directoryStreamNewDirectoryStream != null) {
                        try {
                            directoryStreamNewDirectoryStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            }
            if (minecraft != null && minecraft.getResourcePackRepository() != null) {
                try {
                    for (Pack pack2 : minecraft.getResourcePackRepository().getAvailablePacks()) {
                        if (pack2 != null) {
                            String id2 = pack2.getId();
                            String lowerCase2 = id2.toLowerCase(Locale.ROOT);
                            if (lowerCase2.startsWith(NativeEngine.s(12653))) {
                                lowerCase2 = lowerCase2.substring(5);
                            }
                            if (!hashSet.contains(lowerCase2) && (id2.startsWith(NativeEngine.s(12653)) || id2.startsWith(NativeEngine.s(12655)) || NativeEngine.s(12656).equals(id2) || NativeEngine.s(12308).equals(id2) || !FabricLoader.getInstance().isModLoaded(id2))) {
                                arrayList.add(new lllIIlllIllllIIIIlllIlII(id2, pack2.getTitle() != null ? pack2.getTitle().getString() : id2, id2, 0L, null, hashSet2.contains(id2)));
                                hashSet.add(lowerCase2);
                            }
                        }
                    }
                } catch (Throwable th5) {
                }
            }
            int size2 = arrayList.size();
            if (size2 <= 60) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeByte(6);
                dataOutputStream.writeInt(size2);
                IIIIIIIl(dataOutputStream, arrayList);
                dataOutputStream.flush();
                ClientPlayNetworking.send(new IIlIlllllllIIlllIllllIII(byteArrayOutputStream.toByteArray()));
            } else {
                int i = 0;
                while (i < size2) {
                    int iMin = Math.min(i + 40, size2);
                    boolean z = i == 0;
                    boolean z2 = iMin >= size2;
                    List listSubList = arrayList.subList(i, iMin);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
                    dataOutputStream2.writeByte(7);
                    dataOutputStream2.writeBoolean(z);
                    dataOutputStream2.writeBoolean(z2);
                    dataOutputStream2.writeInt(listSubList.size());
                    IIIIIIIl(dataOutputStream2, listSubList);
                    dataOutputStream2.flush();
                    ClientPlayNetworking.send(new IIlIlllllllIIlllIllllIII(byteArrayOutputStream2.toByteArray()));
                    if (!z2) {
                        try {
                            Thread.sleep(25L);
                        } catch (InterruptedException e) {
                        }
                    }
                    i += 40;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void IIIIIIIl(DataOutputStream dataOutputStream, List<lllIIlllIllllIIIIlllIlII> list) throws IOException {
        for (lllIIlllIllllIIIIlllIlII llliilllilllliiiilllilii : list) {
            dataOutputStream.writeUTF(llliilllilllliiiilllilii.id() != null ? llliilllilllliiiilllilii.id() : "");
            dataOutputStream.writeUTF(llliilllilllliiiilllilii.name() != null ? llliilllilllliiiilllilii.name() : llliilllilllliiiilllilii.id() != null ? llliilllilllliiiilllilii.id() : "");
            dataOutputStream.writeUTF(llliilllilllliiiilllilii.file() != null ? llliilllilllliiiilllilii.file() : "");
            dataOutputStream.writeLong(llliilllilllliiiilllilii.size());
            dataOutputStream.writeBoolean(llliilllilllliiiilllilii.sha256() != null);
            if (llliilllilllliiiilllilii.sha256() != null) {
                dataOutputStream.writeUTF(llliilllilllliiiilllilii.sha256());
            }
            dataOutputStream.writeBoolean(llliilllilllliiiilllilii.enabled());
        }
    }

    public static void IIIIIIlI() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.getConnection() == null) {
            return;
        }
        f158IIIIIIII.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f156IIIIIIIl < 500) {
            return;
        }
        f156IIIIIIIl = jCurrentTimeMillis;
        CompletableFuture.runAsync(() -> {
            IIIIIIIl();
        });
    }

    private static long IIIIIIII(Path path) {
        try {
            InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
            try {
                byte[] bArr = new byte[4096];
                int i = inputStreamNewInputStream.read(bArr);
                if (i <= 0) {
                    if (inputStreamNewInputStream != null) {
                        inputStreamNewInputStream.close();
                    }
                    return 0L;
                }
                CRC32 crc32 = new CRC32();
                crc32.update(bArr, 0, i);
                long value = crc32.getValue();
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
                return value;
            } catch (Throwable th) {
                if (inputStreamNewInputStream != null) {
                    try {
                        inputStreamNewInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            return -1L;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m169IIIIIIII(Path path) {
        try {
            long size = Files.size(path);
            Files.getLastModifiedTime(path, new LinkOption[0]).toMillis();
            long jIIIIIIII = IIIIIIII(path);
            String string = path.toAbsolutePath().toString();
            String str = string + ":" + size + ":" + string;
            long jCurrentTimeMillis = System.currentTimeMillis();
            IIIIIlIlIllllllIlIlIIllI iIIIIlIlIllllllIlIlIIllI = f158IIIIIIII.get(str);
            if (iIIIIlIlIllllllIlIlIIllI != null && jCurrentTimeMillis - iIIIIlIlIllllllIlIlIIllI.cachedAt < f157IIIIIIlI && iIIIIlIlIllllllIlIlIIllI.quickCheck == jIIIIIIII) {
                return iIIIIlIlIllllllIlIlIIllI.hash;
            }
            InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(12317));
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamNewInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                    return null;
                }
                String strIIIIIIII = IlIIlIIllllllIIIIlIlIlII.IIIIIIII(messageDigest.digest());
                f158IIIIIIII.put(str, new IIIIIlIlIllllllIlIlIIllI(strIIIIIIII, jCurrentTimeMillis, jIIIIIIII));
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
                return strIIIIIIII;
            } catch (Throwable th) {
                if (inputStreamNewInputStream != null) {
                    try {
                        inputStreamNewInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static byte[] m170IIIIIIII() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            byte[] bArrM160IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m160IIIIIIII();
            if (bArrM160IIIIIIII != null && bArrM160IIIIIIII.length == 32) {
                boolean z = true;
                for (byte b : bArrM160IIIIIIII) {
                    if (b != 0) {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    return bArrM160IIIIIIII;
                }
            }
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(12317));
            messageDigest.update(IlIIlIIllllllIIIIlIlIlII.m183IIIIIIII().getBytes(StandardCharsets.UTF_8));
            messageDigest.update(NativeEngine.s(12657).getBytes(StandardCharsets.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            Mac mac = Mac.getInstance(NativeEngine.s(12641));
            mac.init(new SecretKeySpec(bArrDigest, NativeEngine.s(12641)));
            mac.update(NativeEngine.s(12658).getBytes(StandardCharsets.UTF_8));
            return mac.doFinal(new byte[]{1});
        } catch (Exception e) {
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        }
    }

    private static byte[] IIIIIIII(byte[] bArr, byte[] bArr2) {
        try {
            byte[] bArrM161IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m161IIIIIIII(bArr);
            if (bArrM161IIIIIIII != null && bArrM161IIIIIIII.length == 32) {
                return bArrM161IIIIIIII;
            }
        } catch (Throwable th) {
        }
        try {
            Mac mac = Mac.getInstance(NativeEngine.s(12641));
            mac.init(new SecretKeySpec(bArr2, NativeEngine.s(12641)));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new RuntimeException(NativeEngine.s(12642), e);
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m171IIIIIIII() {
        return f154IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static boolean m172IIIIIIIl() {
        return f155IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public static boolean m173IIIIIIlI() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                return IIIllIlllllllIIIlIlIIIIl.m162IIIIIIIl();
            } catch (Throwable th) {
            }
        }
        if (!f159IIIIIIlI) {
            return false;
        }
        if (System.currentTimeMillis() <= f161IIIIIIll) {
            return (f160IIIIIIII == null || f160IIIIIIII.isEmpty()) ? false : true;
        }
        IIIIIIll();
        return false;
    }

    public static void IIIIIIII(String str, long j) {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                IIIllIlllllllIIIlIlIIIIl.IIIIIIII(str, j);
            } catch (Throwable th) {
            }
        }
        f159IIIIIIlI = true;
        f160IIIIIIII = str != null ? str : UUID.randomUUID().toString();
        f161IIIIIIll = System.currentTimeMillis() + (j > 0 ? j : 10000L);
    }

    public static void IIIIIIll() {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                IIIllIlllllllIIIlIlIIIIl.m163IIIIIIIl();
            } catch (Throwable th) {
            }
        }
        f159IIIIIIlI = false;
        f160IIIIIIII = null;
        f161IIIIIIll = 0L;
    }

    public static void IIIIIlII() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(22);
            dataOutputStream.writeLong(System.currentTimeMillis());
            String name = null;
            User user = Minecraft.getInstance().getUser();
            if (user != null) {
                name = user.getName();
            }
            dataOutputStream.writeUTF(name != null ? name : "");
            ClientPlayNetworking.send(new IIlIlllllllIIlllIllllIII(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
