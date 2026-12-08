package ru.kameshekf.servantmod.v263.client.security;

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
import ru.kameshekf.servantmod.v263.network.SecurityPayload;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientSecurityManager.class */
public final class ClientSecurityManager {
    private static final byte ACTION_CHALLENGE = 1;
    private static final byte ACTION_RESPONSE = 2;
    private static final byte ACTION_MOD_LIST = 3;
    private static final byte ACTION_RESULT = 4;
    private static final byte ACTION_MOD_LIST_BATCH = 5;
    public static final byte ACTION_PACK_LIST = 6;
    public static final byte ACTION_PACK_LIST_BATCH = 7;
    public static final byte ACTION_REQUEST_SCAN = 8;
    private static final byte ACTION_SIGNED_MOD_LIST = 9;
    private static volatile byte[] modListNonce;
    private static long modListSequence;
    private static final long HASH_CACHE_TTL_MS = 15000;
    private static volatile boolean verifiedByServer = false;
    private static volatile boolean officialLauncherVerified = false;
    private static volatile long lastPackSendTime = 0;
    private static final Map<String, HashCacheEntry> packHashCache = new ConcurrentHashMap();
    private static volatile boolean guiConstructorAuthorized = false;
    private static volatile String guiSessionToken = null;
    private static volatile long guiSessionExpiry = 0;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord.class */
    public static final class PackRecord extends Record {
        private final String id;
        private final String name;
        private final String file;
        private final long size;
        private final String sha256;
        private final boolean enabled;

        public PackRecord(String id, String name, String file, long size, String sha256, boolean enabled) {
            this.id = id;
            this.name = name;
            this.file = file;
            this.size = size;
            this.sha256 = sha256;
            this.enabled = enabled;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, PackRecord.class), PackRecord.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, PackRecord.class), PackRecord.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, PackRecord.class, Object.class), PackRecord.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$PackRecord;->enabled:Z").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    public static void register() {
        ClientHWIDProvider.initializeAsync();
        ClientPlayNetworking.registerGlobalReceiver(SecurityPayload.ID, (securityPayload, context) -> {
            byte[] bArrData = securityPayload.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            handleIncomingPacket(bArrData, context);
        });
    }

    private static void handleIncomingPacket(byte[] bArr, ClientPlayNetworking.Context context) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                byte b = dataInputStream.readByte();
                if (b == 1) {
                    byte[] bArr2 = new byte[32];
                    dataInputStream.readFully(bArr2);
                    long j = dataInputStream.readLong();
                    boolean z = dataInputStream.readBoolean();
                    synchronized (ClientSecurityManager.class) {
                        modListNonce = (byte[]) bArr2.clone();
                        modListSequence = 0L;
                    }
                    handleChallenge(bArr2, j, z, context);
                } else if (b == 4) {
                    boolean z2 = dataInputStream.readBoolean();
                    boolean z3 = dataInputStream.readBoolean();
                    verifiedByServer = z2;
                    officialLauncherVerified = z3;
                } else if (b == 8) {
                    new Thread(() -> {
                        try {
                            scanAndSendMods();
                            scanAndSendPacks();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }, "Servant-LiveScan").start();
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

    private static void handleChallenge(byte[] bArr, long j, boolean z, ClientPlayNetworking.Context context) {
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
            String property = System.getProperty("servant.launcher.token");
            boolean z2 = (property == null || property.trim().isEmpty()) ? false : true;
            if (scoreboardName != null && !scoreboardName.trim().isEmpty()) {
                string = scoreboardName.trim().toLowerCase(Locale.ROOT);
            } else {
                string = profileId != null ? profileId.toString() : "";
            }
            String str = string;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.write(bArr);
            dataOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            dataOutputStream.writeLong(j);
            dataOutputStream.flush();
            byte[] bArrDeriveMasterKey = deriveMasterKey();
            byte[] bArrComputeHmacSha256 = computeHmacSha256(byteArrayOutputStream.toByteArray(), bArrDeriveMasterKey);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.writeByte(2);
            dataOutputStream2.writeLong(System.currentTimeMillis());
            dataOutputStream2.write(bArrComputeHmacSha256);
            dataOutputStream2.writeBoolean(z2);
            if (z2) {
                dataOutputStream2.writeUTF(property.trim());
            }
            dataOutputStream2.writeUTF(profileId != null ? profileId.toString() : str);
            ClientHWIDProvider.HWIDData hWIDDataGenerateHwidData = ClientHWIDProvider.generateHwidData(bArr, j, bArrDeriveMasterKey);
            dataOutputStream2.writeBoolean(true);
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.masterHwid());
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.cpuHash());
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.boardHash());
            Arrays.fill(bArrDeriveMasterKey, (byte) 0);
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.diskHash());
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.osHash());
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.macHash());
            dataOutputStream2.writeInt(hWIDDataGenerateHwidData.cores());
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.osName());
            dataOutputStream2.writeUTF(hWIDDataGenerateHwidData.osArch());
            dataOutputStream2.write(hWIDDataGenerateHwidData.signature());
            dataOutputStream2.flush();
            ClientPlayNetworking.send(new SecurityPayload(byteArrayOutputStream2.toByteArray()));
            if (z) {
                CompletableFuture.runAsync(() -> {
                    scanAndSendMods();
                    scanAndSendPacks();
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendSignedModList(byte[] bArr) throws IOException {
        if (modListNonce == null) {
            throw new IOException("Missing mod list challenge");
        }
        long j = modListSequence + 1;
        modListSequence = j;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF("servant-mod-list-v1");
        dataOutputStream.write(modListNonce);
        dataOutputStream.writeLong(j);
        dataOutputStream.write(bArr);
        try {
            byte[] bArrComputeHmacNative = NativeSecurityBridge.computeHmacNative(byteArrayOutputStream.toByteArray());
            if (bArrComputeHmacNative == null || bArrComputeHmacNative.length != 32) {
                throw new IOException("Native mod list signing failed");
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.writeByte(9);
            dataOutputStream2.writeLong(j);
            dataOutputStream2.writeInt(bArr.length);
            dataOutputStream2.write(bArr);
            dataOutputStream2.write(bArrComputeHmacNative);
            ClientPlayNetworking.send(new SecurityPayload(byteArrayOutputStream2.toByteArray()));
        } catch (Throwable th) {
            throw new IOException("Native mod list signing unavailable", th);
        }
    }

    private static synchronized void scanAndSendMods() {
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
                    String strHashFileSha256 = null;
                    try {
                        ModOrigin origin = modContainer.getOrigin();
                        if (origin.getKind() == ModOrigin.Kind.PATH) {
                            List paths = origin.getPaths();
                            if (paths != null && !paths.isEmpty()) {
                                Path path = (Path) paths.get(0);
                                if (Files.isRegularFile(path, new LinkOption[0])) {
                                    string = path.getFileName().toString();
                                    size = Files.size(path);
                                    strHashFileSha256 = hashFileSha256(path);
                                    if (strHashFileSha256 != null) {
                                        hashSet.add(strHashFileSha256);
                                    }
                                    hashSet.add(string.toLowerCase(Locale.ROOT));
                                }
                            }
                        } else if (origin.getKind() == ModOrigin.Kind.NESTED) {
                            String parentModId = origin.getParentModId();
                            if (!"fabric-api".equals(parentModId) || !id.startsWith("fabric-")) {
                                string = "[nested:" + parentModId + "]";
                            }
                        }
                    } catch (Throwable th) {
                    }
                    arrayList.add(new ModRecord(id, name, friendlyString, string, size, strHashFileSha256));
                } catch (Throwable th2) {
                }
            }
            try {
                Path pathResolve = FabricLoader.getInstance().getGameDir().resolve("mods");
                if (Files.isDirectory(pathResolve, new LinkOption[0])) {
                    Stream<Path> streamWalk = Files.walk(pathResolve, 2, new FileVisitOption[0]);
                    try {
                        streamWalk.filter(path2 -> {
                            return Files.isRegularFile(path2, new LinkOption[0]);
                        }).forEach(path3 -> {
                            try {
                                String string2 = path3.getFileName().toString();
                                String lowerCase = string2.toLowerCase(Locale.ROOT);
                                if ((lowerCase.endsWith(".jar") || lowerCase.endsWith(".jar.disabled") || lowerCase.endsWith(".zip")) && !hashSet.contains(lowerCase)) {
                                    long size2 = Files.size(path3);
                                    String strHashFileSha257 = hashFileSha256(path3);
                                    if (strHashFileSha257 != null && hashSet.contains(strHashFileSha257)) {
                                        return;
                                    }
                                    arrayList.add(new ModRecord(string2.replace(".jar", "").replace(".disabled", "").replace(".zip", ""), string2, "unknown", string2, size2, strHashFileSha257));
                                    if (strHashFileSha257 != null) {
                                        hashSet.add(strHashFileSha257);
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
                writeModRecords(dataOutputStream, arrayList);
                dataOutputStream.flush();
                sendSignedModList(byteArrayOutputStream.toByteArray());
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
                    writeModRecords(dataOutputStream2, listSubList);
                    dataOutputStream2.flush();
                    sendSignedModList(byteArrayOutputStream2.toByteArray());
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

    private static void writeModRecords(DataOutputStream dataOutputStream, List<ModRecord> list) throws IOException {
        for (ModRecord modRecord : list) {
            dataOutputStream.writeUTF(modRecord.id != null ? modRecord.id : "");
            dataOutputStream.writeUTF(modRecord.name != null ? modRecord.name : modRecord.id != null ? modRecord.id : "");
            dataOutputStream.writeUTF(modRecord.version != null ? modRecord.version : "1.0");
            dataOutputStream.writeBoolean(modRecord.file != null);
            if (modRecord.file != null) {
                dataOutputStream.writeUTF(modRecord.file);
            }
            dataOutputStream.writeLong(modRecord.size);
            dataOutputStream.writeBoolean(modRecord.sha256 != null);
            if (modRecord.sha256 != null) {
                dataOutputStream.writeUTF(modRecord.sha256);
            }
        }
    }

    public static void scanAndSendPacks() {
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
                        if (id.startsWith("file/")) {
                            map.put(id.substring(5), string);
                        }
                    }
                }
            }
            Path pathResolve = FabricLoader.getInstance().getGameDir().resolve("resourcepacks");
            if (Files.isDirectory(pathResolve, new LinkOption[0])) {
                DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(pathResolve);
                try {
                    for (Path path : directoryStreamNewDirectoryStream) {
                        try {
                            String string2 = path.getFileName().toString();
                            String lowerCase = string2.toLowerCase(Locale.ROOT);
                            if (Files.isRegularFile(path, new LinkOption[0]) && lowerCase.endsWith(".zip")) {
                                long size = Files.size(path);
                                String strHashFileSha256 = hashFileSha256(path);
                                arrayList.add(new PackRecord("file/" + string2, (String) map.getOrDefault("file/" + string2, (String) map.getOrDefault(string2, string2)), string2, size, strHashFileSha256, hashSet2.contains("file/" + string2) || hashSet2.contains(string2) || hashSet2.contains("file/" + lowerCase) || hashSet2.contains(lowerCase)));
                                if (strHashFileSha256 != null) {
                                    hashSet.add(strHashFileSha256);
                                }
                                hashSet.add(lowerCase);
                            } else if (Files.isDirectory(path, new LinkOption[0])) {
                                Path pathResolve2 = path.resolve("pack.mcmeta");
                                String strHashFileSha257 = Files.exists(pathResolve2, new LinkOption[0]) ? hashFileSha256(pathResolve2) : null;
                                arrayList.add(new PackRecord("file/" + string2, (String) map.getOrDefault("file/" + string2, (String) map.getOrDefault(string2, string2)), string2, Files.exists(pathResolve2, new LinkOption[0]) ? Files.size(pathResolve2) : 0L, strHashFileSha257, hashSet2.contains("file/" + string2) || hashSet2.contains(string2) || hashSet2.contains("file/" + lowerCase) || hashSet2.contains(lowerCase)));
                                if (strHashFileSha257 != null) {
                                    hashSet.add(strHashFileSha257);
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
                            if (lowerCase2.startsWith("file/")) {
                                lowerCase2 = lowerCase2.substring(5);
                            }
                            if (!hashSet.contains(lowerCase2) && (id2.startsWith("file/") || id2.startsWith("server") || "vanilla".equals(id2) || "servant_encrypted_pack".equals(id2) || !FabricLoader.getInstance().isModLoaded(id2))) {
                                arrayList.add(new PackRecord(id2, pack2.getTitle() != null ? pack2.getTitle().getString() : id2, id2, 0L, null, hashSet2.contains(id2)));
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
                writePackRecords(dataOutputStream, arrayList);
                dataOutputStream.flush();
                ClientPlayNetworking.send(new SecurityPayload(byteArrayOutputStream.toByteArray()));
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
                    writePackRecords(dataOutputStream2, listSubList);
                    dataOutputStream2.flush();
                    ClientPlayNetworking.send(new SecurityPayload(byteArrayOutputStream2.toByteArray()));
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

    private static void writePackRecords(DataOutputStream dataOutputStream, List<PackRecord> list) throws IOException {
        for (PackRecord packRecord : list) {
            dataOutputStream.writeUTF(packRecord.id() != null ? packRecord.id() : "");
            dataOutputStream.writeUTF(packRecord.name() != null ? packRecord.name() : packRecord.id() != null ? packRecord.id() : "");
            dataOutputStream.writeUTF(packRecord.file() != null ? packRecord.file() : "");
            dataOutputStream.writeLong(packRecord.size());
            dataOutputStream.writeBoolean(packRecord.sha256() != null);
            if (packRecord.sha256() != null) {
                dataOutputStream.writeUTF(packRecord.sha256());
            }
            dataOutputStream.writeBoolean(packRecord.enabled());
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry.class */
    private static final class HashCacheEntry extends Record {
        private final String hash;
        private final long cachedAt;
        private final long quickCheck;

        private HashCacheEntry(String hash, long cachedAt, long quickCheck) {
            this.hash = hash;
            this.cachedAt = cachedAt;
            this.quickCheck = quickCheck;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, HashCacheEntry.class), HashCacheEntry.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->quickCheck:J").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, HashCacheEntry.class), HashCacheEntry.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->quickCheck:J").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, HashCacheEntry.class, Object.class), HashCacheEntry.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$HashCacheEntry;->quickCheck:J").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    public static void onResourcePacksChanged() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.getConnection() == null) {
            return;
        }
        packHashCache.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastPackSendTime < 500) {
            return;
        }
        lastPackSendTime = jCurrentTimeMillis;
        CompletableFuture.runAsync(() -> {
            scanAndSendPacks();
        });
    }

    private static long computeQuickCheck(Path path) {
        try {
            InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
            try {
                byte[] bArr = new byte[4096];
                int i = inputStreamNewInputStream.read(bArr);
                if (i > 0) {
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr, 0, i);
                    long value = crc32.getValue();
                    if (inputStreamNewInputStream != null) {
                        inputStreamNewInputStream.close();
                    }
                    return value;
                }
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
                return 0L;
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

    private static String hashFileSha256(Path path) {
        try {
            long size = Files.size(path);
            Files.getLastModifiedTime(path, new LinkOption[0]).toMillis();
            long jComputeQuickCheck = computeQuickCheck(path);
            String string = path.toAbsolutePath().toString();
            String str = string + ":" + size + ":" + string;
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashCacheEntry hashCacheEntry = packHashCache.get(str);
            if (hashCacheEntry != null && jCurrentTimeMillis - hashCacheEntry.cachedAt < HASH_CACHE_TTL_MS && hashCacheEntry.quickCheck == jComputeQuickCheck) {
                return hashCacheEntry.hash;
            }
            InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamNewInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                    return null;
                }
                String strBytesToHex = ClientHWIDProvider.bytesToHex(messageDigest.digest());
                packHashCache.put(str, new HashCacheEntry(strBytesToHex, jCurrentTimeMillis, jComputeQuickCheck));
                if (inputStreamNewInputStream != null) {
                    inputStreamNewInputStream.close();
                }
                return strBytesToHex;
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

    private static byte[] deriveMasterKey() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            byte[] bArrDeriveMasterKeyNative = NativeSecurityBridge.deriveMasterKeyNative();
            if (bArrDeriveMasterKeyNative != null && bArrDeriveMasterKeyNative.length == 32) {
                boolean z = true;
                for (byte b : bArrDeriveMasterKeyNative) {
                    if (b != 0) {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    return bArrDeriveMasterKeyNative;
                }
            }
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(ClientHWIDProvider.getClientHwid().getBytes(StandardCharsets.UTF_8));
            messageDigest.update("SERVANT_MASTER_KEY_FALLBACK_SEED_2026_SECURE".getBytes(StandardCharsets.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArrDigest, "HmacSHA256"));
            mac.update("servant_session_handshake_key_v2".getBytes(StandardCharsets.UTF_8));
            return mac.doFinal(new byte[]{1});
        } catch (Exception e) {
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        }
    }

    private static byte[] computeHmacSha256(byte[] bArr, byte[] bArr2) {
        try {
            byte[] bArrComputeHmacNative = NativeSecurityBridge.computeHmacNative(bArr);
            if (bArrComputeHmacNative != null && bArrComputeHmacNative.length == 32) {
                return bArrComputeHmacNative;
            }
        } catch (Throwable th) {
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new RuntimeException("HMAC computation failed", e);
        }
    }

    public static boolean isVerifiedByServer() {
        return verifiedByServer;
    }

    public static boolean isOfficialLauncherVerified() {
        return officialLauncherVerified;
    }

    public static boolean isGuiConstructorAuthorized() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                return NativeSecurityBridge.isGuiSessionValidNative();
            } catch (Throwable th) {
            }
        }
        if (!guiConstructorAuthorized) {
            return false;
        }
        if (System.currentTimeMillis() <= guiSessionExpiry) {
            return (guiSessionToken == null || guiSessionToken.isEmpty()) ? false : true;
        }
        invalidateGuiConstructorSession();
        return false;
    }

    public static void authorizeGuiConstructor(String str, long j) {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                NativeSecurityBridge.authorizeGuiSessionNative(str, j);
            } catch (Throwable th) {
            }
        }
        guiConstructorAuthorized = true;
        guiSessionToken = str != null ? str : UUID.randomUUID().toString();
        guiSessionExpiry = System.currentTimeMillis() + (j > 0 ? j : 10000L);
    }

    public static void invalidateGuiConstructorSession() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                NativeSecurityBridge.invalidateGuiSessionNative();
            } catch (Throwable th) {
            }
        }
        guiConstructorAuthorized = false;
        guiSessionToken = null;
        guiSessionExpiry = 0L;
    }

    public static void requestGuiConstructor() {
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
            ClientPlayNetworking.send(new SecurityPayload(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord.class */
    private static final class ModRecord extends Record {
        private final String id;
        private final String name;
        private final String version;
        private final String file;
        private final long size;
        private final String sha256;

        private ModRecord(String id, String name, String version, String file, long size, String sha256) {
            this.id = id;
            this.name = name;
            this.version = version;
            this.file = file;
            this.size = size;
            this.sha256 = sha256;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ModRecord.class), ModRecord.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ModRecord.class), ModRecord.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ModRecord.class, Object.class), ModRecord.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientSecurityManager$ModRecord;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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
}
