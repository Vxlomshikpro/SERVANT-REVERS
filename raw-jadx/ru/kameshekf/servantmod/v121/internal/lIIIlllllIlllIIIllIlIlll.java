package ru.kameshekf.servantmod.v121.internal;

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
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_3283;
import net.minecraft.class_3288;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll.class */
@Environment(EnvType.CLIENT)
public final class lIIIlllllIlllIIIllIlIlll {
    private static final byte IIIIIIll = 1;
    private static final byte IIIIIlII = 2;
    private static final byte IIIIIlIl = 3;
    private static final byte IIIIIllI = 4;
    private static final byte IIIIIlll = 5;
    public static final byte IIIIIIII = 6;
    public static final byte IIIIIIIl = 7;
    public static final byte IIIIIIlI = 8;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f86IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile boolean f87IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile long f88IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Map<String, String> f89IIIIIIII = new ConcurrentHashMap();

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private static volatile boolean f90IIIIIIlI = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f91IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile long f92IIIIIIIl = 0;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll.class */
    @Environment(EnvType.CLIENT)
    public static final class IllllIlIlIIlllllllIlIIll extends Record {
        private final String id;
        private final String name;
        private final String file;
        private final long size;
        private final String sha256;
        private final boolean enabled;

        public IllllIlIlIIlllllllIlIIll(String str, String str2, String str3, long j, String str4, boolean z) {
            this.id = str;
            this.name = str2;
            this.file = str3;
            this.size = j;
            this.sha256 = str4;
            this.enabled = z;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, IllllIlIlIIlllllllIlIIll.class), IllllIlIlIIlllllllIlIIll.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->size:J", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, IllllIlIlIIlllllllIlIIll.class), IllllIlIlIIlllllllIlIIll.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->size:J", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, IllllIlIlIIlllllllIlIIll.class, Object.class), IllllIlIlIIlllllllIlIIll.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->size:J", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$IllllIlIlIIlllllllIlIIll;->enabled:Z").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI.class */
    @Environment(EnvType.CLIENT)
    static final class lIlIIllIIIllllllllIlIIlI extends Record {
        final String id;
        final String name;
        final String version;
        final String file;
        final long size;
        final String sha256;

        lIlIIllIIIllllllllIlIIlI(String str, String str2, String str3, String str4, long j, String str5) {
            this.id = str;
            this.name = str2;
            this.version = str3;
            this.file = str4;
            this.size = j;
            this.sha256 = str5;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, lIlIIllIIIllllllllIlIIlI.class), lIlIIllIIIllllllllIlIIlI.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->size:J", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, lIlIIllIIIllllllllIlIIlI.class), lIlIIllIIIllllllllIlIIlI.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->size:J", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, lIlIIllIIIllllllllIlIIlI.class, Object.class), lIlIIllIIIllllllllIlIIlI.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->size:J", "FIELD:Lru/kameshekf/servantmod/v121/internal/lIIIlllllIlllIIIllIlIlll$lIlIIllIIIllllllllIlIIlI;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    public static void IIIIIIII() {
        IIllIIllllllIlIllllIllII.IIIIIIII();
        ClientPlayNetworking.registerGlobalReceiver(IIIIIllIllIIIlIIlIIIllIl.ID, (iIIIIllIllIIIlIIlIIIllIl, context) -> {
            byte[] bArrData = iIIIIllIllIIIlIIlIIIllIl.data();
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
                    IIIIIIII(bArr2, dataInputStream.readLong(), dataInputStream.readBoolean(), context);
                } else if (b == 4) {
                    boolean z = dataInputStream.readBoolean();
                    boolean z2 = dataInputStream.readBoolean();
                    f86IIIIIIII = z;
                    f87IIIIIIIl = z2;
                } else if (b == 8) {
                    new Thread(() -> {
                        try {
                            IIIIIlIl();
                            IIIIIIIl();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }, NativeEngine.s(8449)).start();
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
            String strMethod_5820 = null;
            class_320 class_320VarMethod_1548 = class_310.method_1551().method_1548();
            if (class_320VarMethod_1548 != null) {
                strMethod_5820 = class_320VarMethod_1548.method_1676();
            }
            if ((strMethod_5820 == null || strMethod_5820.isEmpty()) && context.player() != null) {
                strMethod_5820 = context.player().method_5820();
            }
            UUID uuidMethod_44717 = null;
            if (context.player() != null) {
                uuidMethod_44717 = context.player().method_5667();
            }
            if (uuidMethod_44717 == null && context.client().field_1724 != null) {
                uuidMethod_44717 = context.client().field_1724.method_5667();
            }
            if (uuidMethod_44717 == null && class_320VarMethod_1548 != null) {
                uuidMethod_44717 = class_320VarMethod_1548.method_44717();
            }
            String property = System.getProperty(NativeEngine.s(8450));
            boolean z2 = (property == null || property.trim().isEmpty()) ? false : true;
            if (strMethod_5820 == null || strMethod_5820.trim().isEmpty()) {
                string = uuidMethod_44717 != null ? uuidMethod_44717.toString() : "";
            } else {
                string = strMethod_5820.trim().toLowerCase(Locale.ROOT);
            }
            String str = string;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.write(bArr);
            dataOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            dataOutputStream.writeLong(j);
            dataOutputStream.flush();
            byte[] bArrM80IIIIIIII = m80IIIIIIII();
            byte[] bArrIIIIIIII = IIIIIIII(byteArrayOutputStream.toByteArray(), bArrM80IIIIIIII);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.writeByte(2);
            dataOutputStream2.writeLong(System.currentTimeMillis());
            dataOutputStream2.write(bArrIIIIIIII);
            dataOutputStream2.writeBoolean(z2);
            if (z2) {
                dataOutputStream2.writeUTF(property.trim());
            }
            dataOutputStream2.writeUTF(uuidMethod_44717 != null ? uuidMethod_44717.toString() : str);
            IIllIIllllllIlIllllIllII.IlIllllllIlIllllIlllIlII ilIllllllIlIllllIlllIlIIIIIIIIII = IIllIIllllllIlIllllIllII.IIIIIIII(bArr, j, bArrM80IIIIIIII);
            dataOutputStream2.writeBoolean(true);
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.masterHwid());
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.cpuHash());
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.boardHash());
            Arrays.fill(bArrM80IIIIIIII, (byte) 0);
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.diskHash());
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.osHash());
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.macHash());
            dataOutputStream2.writeInt(ilIllllllIlIllllIlllIlIIIIIIIIII.cores());
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.osName());
            dataOutputStream2.writeUTF(ilIllllllIlIllllIlllIlIIIIIIIIII.osArch());
            dataOutputStream2.write(ilIllllllIlIllllIlllIlIIIIIIIIII.signature());
            dataOutputStream2.flush();
            ClientPlayNetworking.send(new IIIIIllIllIIIlIIlIIIllIl(byteArrayOutputStream2.toByteArray()));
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

    private static void IIIIIlIl() {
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
                    String strIIIIIIII = null;
                    try {
                        ModOrigin origin = modContainer.getOrigin();
                        if (origin.getKind() == ModOrigin.Kind.PATH) {
                            List paths = origin.getPaths();
                            if (paths != null && !paths.isEmpty()) {
                                Path path = (Path) paths.get(0);
                                if (Files.isRegularFile(path, new LinkOption[0])) {
                                    string = path.getFileName().toString();
                                    size = Files.size(path);
                                    strIIIIIIII = IIIIIIII(path);
                                    if (strIIIIIIII != null) {
                                        hashSet.add(strIIIIIIII);
                                    }
                                    hashSet.add(string.toLowerCase(Locale.ROOT));
                                }
                            }
                        } else if (origin.getKind() == ModOrigin.Kind.NESTED) {
                            String parentModId = origin.getParentModId();
                            if (!NativeEngine.s(8451).equals(parentModId) || !id.startsWith(NativeEngine.s(8452))) {
                                string = "[nested:" + parentModId + "]";
                            }
                        } else {
                            NativeEngine.s(8453);
                            modContainer.getMetadata().getType();
                            if (0 != 0) {
                            }
                        }
                    } catch (Throwable th) {
                    }
                    arrayList.add(new lIlIIllIIIllllllllIlIIlI(id, name, friendlyString, string, size, strIIIIIIII));
                } catch (Throwable th2) {
                }
            }
            try {
                Path pathResolve = FabricLoader.getInstance().getGameDir().resolve(NativeEngine.s(8454));
                if (Files.isDirectory(pathResolve, new LinkOption[0])) {
                    Stream<Path> streamWalk = Files.walk(pathResolve, 2, new FileVisitOption[0]);
                    try {
                        streamWalk.filter(path2 -> {
                            return Files.isRegularFile(path2, new LinkOption[0]);
                        }).forEach(path3 -> {
                            try {
                                String string2 = path3.getFileName().toString();
                                String lowerCase = string2.toLowerCase(Locale.ROOT);
                                if ((lowerCase.endsWith(NativeEngine.s(8461)) || lowerCase.endsWith(NativeEngine.s(8462)) || lowerCase.endsWith(NativeEngine.s(8458))) && !hashSet.contains(lowerCase)) {
                                    long size2 = Files.size(path3);
                                    String strIIIIIIII2 = IIIIIIII(path3);
                                    if (strIIIIIIII2 != null && hashSet.contains(strIIIIIIII2)) {
                                        return;
                                    }
                                    arrayList.add(new lIlIIllIIIllllllllIlIIlI(string2.replace(NativeEngine.s(8461), "").replace(NativeEngine.s(8463), "").replace(NativeEngine.s(8458), ""), string2, NativeEngine.s(8400), string2, size2, strIIIIIIII2));
                                    if (strIIIIIIII2 != null) {
                                        hashSet.add(strIIIIIIII2);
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
                ClientPlayNetworking.send(new IIIIIllIllIIIlIIlIIIllIl(byteArrayOutputStream.toByteArray()));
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
                    IIIIIIII(dataOutputStream2, (List<lIlIIllIIIllllllllIlIIlI>) listSubList);
                    dataOutputStream2.flush();
                    ClientPlayNetworking.send(new IIIIIllIllIIIlIIlIIIllIl(byteArrayOutputStream2.toByteArray()));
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

    private static void IIIIIIII(DataOutputStream dataOutputStream, List<lIlIIllIIIllllllllIlIIlI> list) throws IOException {
        for (lIlIIllIIIllllllllIlIIlI liliilliiilllllllliliili : list) {
            dataOutputStream.writeUTF(liliilliiilllllllliliili.id != null ? liliilliiilllllllliliili.id : "");
            dataOutputStream.writeUTF(liliilliiilllllllliliili.name != null ? liliilliiilllllllliliili.name : liliilliiilllllllliliili.id != null ? liliilliiilllllllliliili.id : "");
            dataOutputStream.writeUTF(liliilliiilllllllliliili.version != null ? liliilliiilllllllliliili.version : NativeEngine.s(8455));
            dataOutputStream.writeBoolean(liliilliiilllllllliliili.file != null);
            if (liliilliiilllllllliliili.file != null) {
                dataOutputStream.writeUTF(liliilliiilllllllliliili.file);
            }
            dataOutputStream.writeLong(liliilliiilllllllliliili.size);
            dataOutputStream.writeBoolean(liliilliiilllllllliliili.sha256 != null);
            if (liliilliiilllllllliliili.sha256 != null) {
                dataOutputStream.writeUTF(liliilliiilllllllliliili.sha256);
            }
        }
    }

    public static void IIIIIIIl() {
        try {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashMap map = new HashMap();
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            if (class_310VarMethod_1551 != null && class_310VarMethod_1551.method_1520() != null) {
                class_3283 class_3283VarMethod_1520 = class_310VarMethod_1551.method_1520();
                try {
                    hashSet2.addAll(class_3283VarMethod_1520.method_29210());
                } catch (Throwable th) {
                }
                for (class_3288 class_3288Var : class_3283VarMethod_1520.method_14441()) {
                    if (class_3288Var != null) {
                        String strMethod_14463 = class_3288Var.method_14463();
                        String string = class_3288Var.method_14457() != null ? class_3288Var.method_14457().getString() : strMethod_14463;
                        map.put(strMethod_14463, string);
                        if (strMethod_14463.startsWith(NativeEngine.s(8456))) {
                            map.put(strMethod_14463.substring(5), string);
                        }
                    }
                }
            }
            Path pathResolve = FabricLoader.getInstance().getGameDir().resolve(NativeEngine.s(8457));
            if (Files.isDirectory(pathResolve, new LinkOption[0])) {
                DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(pathResolve);
                try {
                    for (Path path : directoryStreamNewDirectoryStream) {
                        try {
                            String string2 = path.getFileName().toString();
                            String lowerCase = string2.toLowerCase(Locale.ROOT);
                            if (Files.isRegularFile(path, new LinkOption[0]) && lowerCase.endsWith(NativeEngine.s(8458))) {
                                long size = Files.size(path);
                                String strIIIIIIII = IIIIIIII(path);
                                arrayList.add(new IllllIlIlIIlllllllIlIIll("file/" + string2, (String) map.getOrDefault("file/" + string2, (String) map.getOrDefault(string2, string2)), string2, size, strIIIIIIII, hashSet2.contains("file/" + string2) || hashSet2.contains(string2) || hashSet2.contains("file/" + lowerCase) || hashSet2.contains(lowerCase)));
                                if (strIIIIIIII != null) {
                                    hashSet.add(strIIIIIIII);
                                }
                                hashSet.add(lowerCase);
                            } else if (Files.isDirectory(path, new LinkOption[0])) {
                                Path pathResolve2 = path.resolve(NativeEngine.s(8393));
                                String strIIIIIIII2 = Files.exists(pathResolve2, new LinkOption[0]) ? IIIIIIII(pathResolve2) : null;
                                arrayList.add(new IllllIlIlIIlllllllIlIIll("file/" + string2, (String) map.getOrDefault("file/" + string2, (String) map.getOrDefault(string2, string2)), string2, Files.exists(pathResolve2, new LinkOption[0]) ? Files.size(pathResolve2) : 0L, strIIIIIIII2, hashSet2.contains("file/" + string2) || hashSet2.contains(string2) || hashSet2.contains("file/" + lowerCase) || hashSet2.contains(lowerCase)));
                                if (strIIIIIIII2 != null) {
                                    hashSet.add(strIIIIIIII2);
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
            if (class_310VarMethod_1551 != null && class_310VarMethod_1551.method_1520() != null) {
                try {
                    for (class_3288 class_3288Var2 : class_310VarMethod_1551.method_1520().method_14441()) {
                        if (class_3288Var2 != null) {
                            String strMethod_14464 = class_3288Var2.method_14463();
                            String lowerCase2 = strMethod_14464.toLowerCase(Locale.ROOT);
                            if (lowerCase2.startsWith(NativeEngine.s(8456))) {
                                lowerCase2 = lowerCase2.substring(5);
                            }
                            if (!hashSet.contains(lowerCase2) && (strMethod_14464.startsWith(NativeEngine.s(8456)) || strMethod_14464.startsWith(NativeEngine.s(8459)) || NativeEngine.s(8460).equals(strMethod_14464) || NativeEngine.s(8363).equals(strMethod_14464) || !FabricLoader.getInstance().isModLoaded(strMethod_14464))) {
                                arrayList.add(new IllllIlIlIIlllllllIlIIll(strMethod_14464, class_3288Var2.method_14457() != null ? class_3288Var2.method_14457().getString() : strMethod_14464, strMethod_14464, 0L, null, hashSet2.contains(strMethod_14464)));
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
                ClientPlayNetworking.send(new IIIIIllIllIIIlIIlIIIllIl(byteArrayOutputStream.toByteArray()));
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
                    ClientPlayNetworking.send(new IIIIIllIllIIIlIIlIIIllIl(byteArrayOutputStream2.toByteArray()));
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

    private static void IIIIIIIl(DataOutputStream dataOutputStream, List<IllllIlIlIIlllllllIlIIll> list) throws IOException {
        for (IllllIlIlIIlllllllIlIIll illllIlIlIIlllllllIlIIll : list) {
            dataOutputStream.writeUTF(illllIlIlIIlllllllIlIIll.id() != null ? illllIlIlIIlllllllIlIIll.id() : "");
            dataOutputStream.writeUTF(illllIlIlIIlllllllIlIIll.name() != null ? illllIlIlIIlllllllIlIIll.name() : illllIlIlIIlllllllIlIIll.id() != null ? illllIlIlIIlllllllIlIIll.id() : "");
            dataOutputStream.writeUTF(illllIlIlIIlllllllIlIIll.file() != null ? illllIlIlIIlllllllIlIIll.file() : "");
            dataOutputStream.writeLong(illllIlIlIIlllllllIlIIll.size());
            dataOutputStream.writeBoolean(illllIlIlIIlllllllIlIIll.sha256() != null);
            if (illllIlIlIIlllllllIlIIll.sha256() != null) {
                dataOutputStream.writeUTF(illllIlIlIIlllllllIlIIll.sha256());
            }
            dataOutputStream.writeBoolean(illllIlIlIIlllllllIlIIll.enabled());
        }
    }

    public static void IIIIIIlI() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 == null || class_310VarMethod_1551.method_1562() == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f88IIIIIIII < 500) {
            return;
        }
        f88IIIIIIII = jCurrentTimeMillis;
        CompletableFuture.runAsync(() -> {
            IIIIIIIl();
        });
    }

    private static String IIIIIIII(Path path) {
        try {
            long size = Files.size(path);
            Files.getLastModifiedTime(path, new LinkOption[0]).toMillis();
            String string = path.toAbsolutePath().toString();
            String str = string + ":" + size + ":" + string;
            String str2 = f89IIIIIIII.get(str);
            if (str2 != null) {
                return str2;
            }
            InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(8360));
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamNewInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                    return null;
                }
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
                for (byte b : bArrDigest) {
                    sb.append(String.format(NativeEngine.s(8444), Byte.valueOf(b)));
                }
                String string2 = sb.toString();
                f89IIIIIIII.put(str, string2);
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
                return string2;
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
    private static byte[] m80IIIIIIII() {
        return new byte[32];
    }

    private static byte[] IIIIIIII(byte[] bArr, byte[] bArr2) {
        return NativeEngine.computeHmacNative(bArr);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m81IIIIIIII() {
        return f86IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static boolean m82IIIIIIIl() {
        return f87IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public static boolean m83IIIIIIlI() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                return IlIIIIIIIlIIIIlllIIIlIll.m44IIIIIIIl();
            } catch (Throwable th) {
            }
        }
        if (!f90IIIIIIlI) {
            return false;
        }
        if (System.currentTimeMillis() <= f92IIIIIIIl) {
            return (f91IIIIIIII == null || f91IIIIIIII.isEmpty()) ? false : true;
        }
        IIIIIIll();
        return false;
    }

    public static void IIIIIIII(String str, long j) {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                IlIIIIIIIlIIIIlllIIIlIll.IIIIIIII(str, j);
            } catch (Throwable th) {
            }
        }
        f90IIIIIIlI = true;
        f91IIIIIIII = str != null ? str : UUID.randomUUID().toString();
        f92IIIIIIIl = System.currentTimeMillis() + (j > 0 ? j : 10000L);
    }

    public static void IIIIIIll() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                IlIIIIIIIlIIIIlllIIIlIll.m45IIIIIIIl();
            } catch (Throwable th) {
            }
        }
        f90IIIIIIlI = false;
        f91IIIIIIII = null;
        f92IIIIIIIl = 0L;
    }

    public static void IIIIIlII() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(22);
            dataOutputStream.writeLong(System.currentTimeMillis());
            String strMethod_1676 = null;
            class_320 class_320VarMethod_1548 = class_310.method_1551().method_1548();
            if (class_320VarMethod_1548 != null) {
                strMethod_1676 = class_320VarMethod_1548.method_1676();
            }
            dataOutputStream.writeUTF(strMethod_1676 != null ? strMethod_1676 : "");
            ClientPlayNetworking.send(new IIIIIllIllIIIlIIlIIIllIl(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
