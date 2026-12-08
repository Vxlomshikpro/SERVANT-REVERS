package ru.kameshekf.servantmod.client.security;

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
import java.util.Set;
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
import ru.kameshekf.servantmod.network.SecurityPayload;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientSecurityManager.class */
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

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord.class */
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, PackRecord.class), PackRecord.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, PackRecord.class), PackRecord.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->enabled:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, PackRecord.class, Object.class), PackRecord.class, "id;name;file;size;sha256;enabled", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->sha256:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$PackRecord;->enabled:Z").dynamicInvoker().invoke(this, o) /* invoke-custom */;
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
        ClientPlayNetworking.registerGlobalReceiver(SecurityPayload.ID, (payload, context) -> {
            byte[] data = payload.data();
            if (data == null || data.length == 0) {
                return;
            }
            handleIncomingPacket(data, context);
        });
    }

    private static void handleIncomingPacket(byte[] data, ClientPlayNetworking.Context context) {
        try {
            DataInputStream in = new DataInputStream(new ByteArrayInputStream(data));
            try {
                byte action = in.readByte();
                if (action == 1) {
                    byte[] nonce = new byte[32];
                    in.readFully(nonce);
                    long serverTime = in.readLong();
                    boolean requestModList = in.readBoolean();
                    synchronized (ClientSecurityManager.class) {
                        modListNonce = (byte[]) nonce.clone();
                        modListSequence = 0L;
                    }
                    handleChallenge(nonce, serverTime, requestModList, context);
                } else if (action == 4) {
                    boolean verified = in.readBoolean();
                    boolean isOfficial = in.readBoolean();
                    verifiedByServer = verified;
                    officialLauncherVerified = isOfficial;
                } else if (action == 8) {
                    new Thread(() -> {
                        try {
                            scanAndSendMods();
                            scanAndSendPacks();
                        } catch (Throwable t) {
                            t.printStackTrace();
                        }
                    }, "Servant-LiveScan").start();
                }
                in.close();
            } catch (Throwable th) {
                try {
                    in.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void handleChallenge(byte[] nonce, long serverTime, boolean requestModList, ClientPlayNetworking.Context context) {
        String string;
        try {
            String username = null;
            User session = Minecraft.getInstance().getUser();
            if (session != null) {
                username = session.getName();
            }
            if ((username == null || username.isEmpty()) && context.player() != null) {
                username = context.player().getScoreboardName();
            }
            UUID playerUuid = null;
            if (context.player() != null) {
                playerUuid = context.player().getUUID();
            }
            if (playerUuid == null && context.client().player != null) {
                playerUuid = context.client().player.getUUID();
            }
            if (playerUuid == null && session != null) {
                playerUuid = session.getProfileId();
            }
            String launcherToken = System.getProperty("servant.launcher.token");
            boolean hasLauncherToken = (launcherToken == null || launcherToken.trim().isEmpty()) ? false : true;
            if (username != null && !username.trim().isEmpty()) {
                string = username.trim().toLowerCase(Locale.ROOT);
            } else {
                string = playerUuid != null ? playerUuid.toString() : "";
            }
            String bindId = string;
            ByteArrayOutputStream proofPayload = new ByteArrayOutputStream();
            DataOutputStream pOut = new DataOutputStream(proofPayload);
            pOut.write(nonce);
            pOut.write(bindId.getBytes(StandardCharsets.UTF_8));
            pOut.writeLong(serverTime);
            pOut.flush();
            byte[] key = deriveMasterKey();
            byte[] proof = computeHmacSha256(proofPayload.toByteArray(), key);
            ByteArrayOutputStream respBaos = new ByteArrayOutputStream();
            DataOutputStream respOut = new DataOutputStream(respBaos);
            respOut.writeByte(2);
            respOut.writeLong(System.currentTimeMillis());
            respOut.write(proof);
            respOut.writeBoolean(hasLauncherToken);
            if (hasLauncherToken) {
                respOut.writeUTF(launcherToken.trim());
            }
            respOut.writeUTF(playerUuid != null ? playerUuid.toString() : bindId);
            ClientHWIDProvider.HWIDData hwidData = ClientHWIDProvider.generateHwidData(nonce, serverTime, key);
            respOut.writeBoolean(true);
            respOut.writeUTF(hwidData.masterHwid());
            respOut.writeUTF(hwidData.cpuHash());
            respOut.writeUTF(hwidData.boardHash());
            Arrays.fill(key, (byte) 0);
            respOut.writeUTF(hwidData.diskHash());
            respOut.writeUTF(hwidData.osHash());
            respOut.writeUTF(hwidData.macHash());
            respOut.writeInt(hwidData.cores());
            respOut.writeUTF(hwidData.osName());
            respOut.writeUTF(hwidData.osArch());
            respOut.write(hwidData.signature());
            respOut.flush();
            ClientPlayNetworking.send(new SecurityPayload(respBaos.toByteArray()));
            if (requestModList) {
                CompletableFuture.runAsync(() -> {
                    scanAndSendMods();
                    scanAndSendPacks();
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendSignedModList(byte[] packet) throws IOException {
        if (modListNonce == null) {
            throw new IOException("Missing mod list challenge");
        }
        long sequence = modListSequence + 1;
        modListSequence = sequence;
        ByteArrayOutputStream signed = new ByteArrayOutputStream();
        DataOutputStream input = new DataOutputStream(signed);
        input.writeUTF("servant-mod-list-v1");
        input.write(modListNonce);
        input.writeLong(sequence);
        input.write(packet);
        try {
            byte[] mac = NativeSecurityBridge.computeHmacNative(signed.toByteArray());
            if (mac == null || mac.length != 32) {
                throw new IOException("Native mod list signing failed");
            }
            ByteArrayOutputStream wrapped = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(wrapped);
            out.writeByte(9);
            out.writeLong(sequence);
            out.writeInt(packet.length);
            out.write(packet);
            out.write(mac);
            ClientPlayNetworking.send(new SecurityPayload(wrapped.toByteArray()));
        } catch (Throwable e) {
            throw new IOException("Native mod list signing unavailable", e);
        }
    }

    private static synchronized void scanAndSendMods() {
        try {
            List<ModRecord> records = new ArrayList<>();
            Set<String> processedHashesOrPaths = new HashSet<>();
            for (ModContainer mod : FabricLoader.getInstance().getAllMods()) {
                try {
                    String id = mod.getMetadata().getId();
                    String name = mod.getMetadata().getName();
                    String version = mod.getMetadata().getVersion().getFriendlyString();
                    String fileName = null;
                    long size = -1;
                    String sha256 = null;
                    try {
                        ModOrigin origin = mod.getOrigin();
                        if (origin.getKind() == ModOrigin.Kind.PATH) {
                            List<Path> paths = origin.getPaths();
                            if (paths != null && !paths.isEmpty()) {
                                Path jarPath = paths.get(0);
                                if (Files.isRegularFile(jarPath, new LinkOption[0])) {
                                    fileName = jarPath.getFileName().toString();
                                    size = Files.size(jarPath);
                                    sha256 = hashFileSha256(jarPath);
                                    if (sha256 != null) {
                                        processedHashesOrPaths.add(sha256);
                                    }
                                    processedHashesOrPaths.add(fileName.toLowerCase(Locale.ROOT));
                                }
                            }
                        } else if (origin.getKind() == ModOrigin.Kind.NESTED) {
                            String parentId = origin.getParentModId();
                            if (!"fabric-api".equals(parentId) || !id.startsWith("fabric-")) {
                                fileName = "[nested:" + parentId + "]";
                            }
                        }
                    } catch (Throwable th) {
                    }
                    records.add(new ModRecord(id, name, version, fileName, size, sha256));
                } catch (Throwable th2) {
                }
            }
            try {
                Path modsFolder = FabricLoader.getInstance().getGameDir().resolve("mods");
                if (Files.isDirectory(modsFolder, new LinkOption[0])) {
                    Stream<Path> walk = Files.walk(modsFolder, 2, new FileVisitOption[0]);
                    try {
                        walk.filter(x$0 -> {
                            return Files.isRegularFile(x$0, new LinkOption[0]);
                        }).forEach(entry -> {
                            try {
                                String fName = entry.getFileName().toString();
                                String lower = fName.toLowerCase(Locale.ROOT);
                                if ((lower.endsWith(".jar") || lower.endsWith(".jar.disabled") || lower.endsWith(".zip")) && !processedHashesOrPaths.contains(lower)) {
                                    long size2 = Files.size(entry);
                                    String hash = hashFileSha256(entry);
                                    if (hash != null && processedHashesOrPaths.contains(hash)) {
                                        return;
                                    }
                                    String idGuess = fName.replace(".jar", "").replace(".disabled", "").replace(".zip", "");
                                    records.add(new ModRecord(idGuess, fName, "unknown", fName, size2, hash));
                                    if (hash != null) {
                                        processedHashesOrPaths.add(hash);
                                    }
                                    processedHashesOrPaths.add(lower);
                                }
                            } catch (Throwable th3) {
                            }
                        });
                        if (walk != null) {
                            walk.close();
                        }
                    } catch (Throwable th3) {
                        if (walk != null) {
                            try {
                                walk.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
            }
            int totalMods = records.size();
            if (totalMods <= 80) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                DataOutputStream out = new DataOutputStream(baos);
                out.writeByte(3);
                out.writeInt(totalMods);
                writeModRecords(out, records);
                out.flush();
                sendSignedModList(baos.toByteArray());
            } else {
                int i = 0;
                while (i < totalMods) {
                    int end = Math.min(i + 50, totalMods);
                    boolean isFirst = i == 0;
                    boolean isLast = end >= totalMods;
                    List<ModRecord> chunk = records.subList(i, end);
                    ByteArrayOutputStream baos2 = new ByteArrayOutputStream();
                    DataOutputStream out2 = new DataOutputStream(baos2);
                    out2.writeByte(5);
                    out2.writeBoolean(isFirst);
                    out2.writeBoolean(isLast);
                    out2.writeInt(chunk.size());
                    writeModRecords(out2, chunk);
                    out2.flush();
                    sendSignedModList(baos2.toByteArray());
                    if (!isLast) {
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

    private static void writeModRecords(DataOutputStream out, List<ModRecord> records) throws IOException {
        for (ModRecord rec : records) {
            out.writeUTF(rec.id != null ? rec.id : "");
            out.writeUTF(rec.name != null ? rec.name : rec.id != null ? rec.id : "");
            out.writeUTF(rec.version != null ? rec.version : "1.0");
            out.writeBoolean(rec.file != null);
            if (rec.file != null) {
                out.writeUTF(rec.file);
            }
            out.writeLong(rec.size);
            out.writeBoolean(rec.sha256 != null);
            if (rec.sha256 != null) {
                out.writeUTF(rec.sha256);
            }
        }
    }

    public static void scanAndSendPacks() {
        try {
            List<PackRecord> records = new ArrayList<>();
            Set<String> processedHashesOrFiles = new HashSet<>();
            Set<String> enabledPackIds = new HashSet<>();
            Map<String, String> profileNames = new HashMap<>();
            Minecraft client = Minecraft.getInstance();
            if (client != null && client.getResourcePackRepository() != null) {
                PackRepository rpm = client.getResourcePackRepository();
                try {
                    enabledPackIds.addAll(rpm.getSelectedIds());
                } catch (Throwable th) {
                }
                for (Pack profile : rpm.getAvailablePacks()) {
                    if (profile != null) {
                        String id = profile.getId();
                        String dName = profile.getTitle() != null ? profile.getTitle().getString() : id;
                        profileNames.put(id, dName);
                        if (id.startsWith("file/")) {
                            profileNames.put(id.substring(5), dName);
                        }
                    }
                }
            }
            Path rpFolder = FabricLoader.getInstance().getGameDir().resolve("resourcepacks");
            if (Files.isDirectory(rpFolder, new LinkOption[0])) {
                DirectoryStream<Path> stream = Files.newDirectoryStream(rpFolder);
                try {
                    for (Path entry : stream) {
                        try {
                            String fName = entry.getFileName().toString();
                            String lower = fName.toLowerCase(Locale.ROOT);
                            if (Files.isRegularFile(entry, new LinkOption[0]) && lower.endsWith(".zip")) {
                                long size = Files.size(entry);
                                String hash = hashFileSha256(entry);
                                boolean isEnabled = enabledPackIds.contains("file/" + fName) || enabledPackIds.contains(fName) || enabledPackIds.contains("file/" + lower) || enabledPackIds.contains(lower);
                                String dispName = profileNames.getOrDefault("file/" + fName, profileNames.getOrDefault(fName, fName));
                                records.add(new PackRecord("file/" + fName, dispName, fName, size, hash, isEnabled));
                                if (hash != null) {
                                    processedHashesOrFiles.add(hash);
                                }
                                processedHashesOrFiles.add(lower);
                            } else if (Files.isDirectory(entry, new LinkOption[0])) {
                                Path mcmeta = entry.resolve("pack.mcmeta");
                                String hash2 = Files.exists(mcmeta, new LinkOption[0]) ? hashFileSha256(mcmeta) : null;
                                long size2 = Files.exists(mcmeta, new LinkOption[0]) ? Files.size(mcmeta) : 0L;
                                boolean isEnabled2 = enabledPackIds.contains("file/" + fName) || enabledPackIds.contains(fName) || enabledPackIds.contains("file/" + lower) || enabledPackIds.contains(lower);
                                String dispName2 = profileNames.getOrDefault("file/" + fName, profileNames.getOrDefault(fName, fName));
                                records.add(new PackRecord("file/" + fName, dispName2, fName, size2, hash2, isEnabled2));
                                if (hash2 != null) {
                                    processedHashesOrFiles.add(hash2);
                                }
                                processedHashesOrFiles.add(lower);
                            }
                        } catch (Throwable th2) {
                        }
                    }
                    if (stream != null) {
                        stream.close();
                    }
                } catch (Throwable th3) {
                    if (stream != null) {
                        try {
                            stream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            }
            if (client != null && client.getResourcePackRepository() != null) {
                try {
                    for (Pack profile2 : client.getResourcePackRepository().getAvailablePacks()) {
                        if (profile2 != null) {
                            String id2 = profile2.getId();
                            String lower2 = id2.toLowerCase(Locale.ROOT);
                            if (lower2.startsWith("file/")) {
                                lower2 = lower2.substring(5);
                            }
                            if (!processedHashesOrFiles.contains(lower2) && (id2.startsWith("file/") || id2.startsWith("server") || "vanilla".equals(id2) || "servant_encrypted_pack".equals(id2) || !FabricLoader.getInstance().isModLoaded(id2))) {
                                boolean isEnabled3 = enabledPackIds.contains(id2);
                                records.add(new PackRecord(id2, profile2.getTitle() != null ? profile2.getTitle().getString() : id2, id2, 0L, null, isEnabled3));
                                processedHashesOrFiles.add(lower2);
                            }
                        }
                    }
                } catch (Throwable th5) {
                }
            }
            int totalPacks = records.size();
            if (totalPacks <= 60) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                DataOutputStream out = new DataOutputStream(baos);
                out.writeByte(6);
                out.writeInt(totalPacks);
                writePackRecords(out, records);
                out.flush();
                ClientPlayNetworking.send(new SecurityPayload(baos.toByteArray()));
            } else {
                int i = 0;
                while (i < totalPacks) {
                    int end = Math.min(i + 40, totalPacks);
                    boolean isFirst = i == 0;
                    boolean isLast = end >= totalPacks;
                    List<PackRecord> chunk = records.subList(i, end);
                    ByteArrayOutputStream baos2 = new ByteArrayOutputStream();
                    DataOutputStream out2 = new DataOutputStream(baos2);
                    out2.writeByte(7);
                    out2.writeBoolean(isFirst);
                    out2.writeBoolean(isLast);
                    out2.writeInt(chunk.size());
                    writePackRecords(out2, chunk);
                    out2.flush();
                    ClientPlayNetworking.send(new SecurityPayload(baos2.toByteArray()));
                    if (!isLast) {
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

    private static void writePackRecords(DataOutputStream out, List<PackRecord> records) throws IOException {
        for (PackRecord rec : records) {
            out.writeUTF(rec.id() != null ? rec.id() : "");
            out.writeUTF(rec.name() != null ? rec.name() : rec.id() != null ? rec.id() : "");
            out.writeUTF(rec.file() != null ? rec.file() : "");
            out.writeLong(rec.size());
            out.writeBoolean(rec.sha256() != null);
            if (rec.sha256() != null) {
                out.writeUTF(rec.sha256());
            }
            out.writeBoolean(rec.enabled());
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry.class */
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, HashCacheEntry.class), HashCacheEntry.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->quickCheck:J").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, HashCacheEntry.class), HashCacheEntry.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->quickCheck:J").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, HashCacheEntry.class, Object.class), HashCacheEntry.class, "hash;cachedAt;quickCheck", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->hash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->cachedAt:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$HashCacheEntry;->quickCheck:J").dynamicInvoker().invoke(this, o) /* invoke-custom */;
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
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.getConnection() == null) {
            return;
        }
        packHashCache.clear();
        long now = System.currentTimeMillis();
        if (now - lastPackSendTime < 500) {
            return;
        }
        lastPackSendTime = now;
        CompletableFuture.runAsync(() -> {
            scanAndSendPacks();
        });
    }

    private static long computeQuickCheck(Path path) {
        try {
            InputStream is = Files.newInputStream(path, new OpenOption[0]);
            try {
                byte[] buf = new byte[4096];
                int read = is.read(buf);
                if (read > 0) {
                    CRC32 crc = new CRC32();
                    crc.update(buf, 0, read);
                    long value = crc.getValue();
                    if (is != null) {
                        is.close();
                    }
                    return value;
                }
                if (is != null) {
                    is.close();
                }
                return 0L;
            } catch (Throwable th) {
                if (is != null) {
                    try {
                        is.close();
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
            long quick = computeQuickCheck(path);
            String string = path.toAbsolutePath().toString();
            String cacheKey = string + ":" + size + ":" + string;
            long now = System.currentTimeMillis();
            HashCacheEntry entry = packHashCache.get(cacheKey);
            if (entry != null && now - entry.cachedAt < HASH_CACHE_TTL_MS && entry.quickCheck == quick) {
                return entry.hash;
            }
            InputStream is = Files.newInputStream(path, new OpenOption[0]);
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                byte[] buf = new byte[8192];
                while (true) {
                    int read = is.read(buf);
                    if (read == -1) {
                        break;
                    }
                    md.update(buf, 0, read);
                    return null;
                }
                byte[] hash = md.digest();
                String result = ClientHWIDProvider.bytesToHex(hash);
                packHashCache.put(cacheKey, new HashCacheEntry(result, now, quick));
                if (is != null) {
                    is.close();
                }
                return result;
            } catch (Throwable th) {
                if (is != null) {
                    try {
                        is.close();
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
            byte[] nativeKey = NativeSecurityBridge.deriveMasterKeyNative();
            if (nativeKey != null && nativeKey.length == 32) {
                boolean allZeros = true;
                for (byte b : nativeKey) {
                    if (b != 0) {
                        allZeros = false;
                        break;
                    }
                }
                if (!allZeros) {
                    return nativeKey;
                }
            }
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String hwid = ClientHWIDProvider.getClientHwid();
            md.update(hwid.getBytes(StandardCharsets.UTF_8));
            md.update("SERVANT_MASTER_KEY_FALLBACK_SEED_2026_SECURE".getBytes(StandardCharsets.UTF_8));
            byte[] prk = md.digest();
            Mac hmac = Mac.getInstance("HmacSHA256");
            hmac.init(new SecretKeySpec(prk, "HmacSHA256"));
            hmac.update("servant_session_handshake_key_v2".getBytes(StandardCharsets.UTF_8));
            return hmac.doFinal(new byte[]{1});
        } catch (Exception e) {
            byte[] rnd = new byte[32];
            new SecureRandom().nextBytes(rnd);
            return rnd;
        }
    }

    private static byte[] computeHmacSha256(byte[] data, byte[] key) {
        try {
            byte[] nativeHmac = NativeSecurityBridge.computeHmacNative(data);
            if (nativeHmac != null && nativeHmac.length == 32) {
                return nativeHmac;
            }
        } catch (Throwable th) {
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key, "HmacSHA256"));
            return mac.doFinal(data);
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

    public static void authorizeGuiConstructor(String token, long durationMs) {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                NativeSecurityBridge.authorizeGuiSessionNative(token, durationMs);
            } catch (Throwable th) {
            }
        }
        guiConstructorAuthorized = true;
        guiSessionToken = token != null ? token : UUID.randomUUID().toString();
        guiSessionExpiry = System.currentTimeMillis() + (durationMs > 0 ? durationMs : 10000L);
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
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(baos);
            out.writeByte(22);
            out.writeLong(System.currentTimeMillis());
            String username = null;
            User session = Minecraft.getInstance().getUser();
            if (session != null) {
                username = session.getName();
            }
            out.writeUTF(username != null ? username : "");
            ClientPlayNetworking.send(new SecurityPayload(baos.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord.class */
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, ModRecord.class), ModRecord.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, ModRecord.class), ModRecord.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, ModRecord.class, Object.class), ModRecord.class, "id;name;version;file;size;sha256", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->id:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->name:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->version:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->file:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->size:J", "FIELD:Lru/kameshekf/servantmod/client/security/ClientSecurityManager$ModRecord;->sha256:Ljava/lang/String;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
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
