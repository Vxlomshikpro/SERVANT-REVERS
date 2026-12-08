package ru.kameshekf.servantmod.v263.client.resource;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.RepositorySource;
import ru.kameshekf.servantmod.v263.client.security.ClientHWIDProvider;
import ru.kameshekf.servantmod.v263.client.security.NativeSecurityBridge;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;
import ru.kameshekf.servantmod.v263.network.ResourcePackHandshakePayload;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/resource/EncryptedPackClientHandler.class */
public final class EncryptedPackClientHandler {
    private static final byte PKT_CLIENT_CHECK = 1;
    private static final byte PKT_KEY_DELIVERY = 2;
    private static final byte PKT_DOWNLOAD_INSTRUCTION = 3;
    private static final byte PKT_CLIENT_READY = 4;
    private static final byte PKT_SERVER_HELLO = 5;
    private static volatile boolean initialized = false;
    private static int tickCounter = 0;
    private static volatile boolean isDownloading = false;
    private static volatile boolean packDisabled = false;
    private static final Path CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("servantmod").resolve("pack_config.json");
    private static final byte[] currentSessionNonce = new byte[16];
    private static volatile boolean isReloadingPack;
    private static volatile CompletableFuture<Void> suspensionReload;
    private static volatile boolean suspended;
    private static long nextRestoreAttempt;

    static {
        new SecureRandom().nextBytes(currentSessionNonce);
        loadConfig();
        isReloadingPack = false;
        suspensionReload = CompletableFuture.completedFuture(null);
        suspended = false;
        nextRestoreAttempt = 0L;
    }

    private EncryptedPackClientHandler() {
    }

    private static void loadConfig() {
        try {
            if (Files.exists(CONFIG_FILE, new LinkOption[0])) {
                JsonElement string = JsonParser.parseString(Files.readString(CONFIG_FILE, StandardCharsets.UTF_8));
                if (string.isJsonObject() && string.getAsJsonObject().has("disabled")) {
                    packDisabled = string.getAsJsonObject().get("disabled").getAsBoolean();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void saveConfig() {
        try {
            Files.createDirectories(CONFIG_FILE.getParent(), new FileAttribute[0]);
            Files.writeString(CONFIG_FILE, "{\n  \"disabled\": " + packDisabled + "\n}\n", StandardCharsets.UTF_8, new OpenOption[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isPackScreenOpen() {
        try {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft == null) {
                return false;
            }
            Object objInvoke = null;
            try {
                for (Field field : minecraft.getClass().getFields()) {
                    if (field.getName().equals("gui") || field.getName().equals("field_1705")) {
                        Object obj = field.get(minecraft);
                        if (obj == null) {
                            break;
                        }
                        for (Method method : obj.getClass().getMethods()) {
                            if (method.getParameterCount() == 0 && (method.getName().equals("screen") || method.getName().equals("method_1740"))) {
                                objInvoke = method.invoke(obj, new Object[0]);
                                break;
                            }
                        }
                        break;
                    }
                }
            } catch (Throwable th) {
            }
            if (objInvoke == null) {
                try {
                    for (Field field2 : minecraft.getClass().getFields()) {
                        if (field2.getName().equals("screen") || field2.getName().equals("currentScreen") || field2.getName().equals("field_1755")) {
                            objInvoke = field2.get(minecraft);
                            break;
                        }
                    }
                } catch (Throwable th2) {
                }
            }
            if (objInvoke == null) {
                return false;
            }
            String name = objInvoke.getClass().getName();
            return name.contains("Pack") || name.equals("net.minecraft.class_5375");
        } catch (Throwable th3) {
            return false;
        }
    }

    public static void ensurePackEnabledAtStartup() {
        if (isPackDisabled() || !ServerSafetyGuard.isAllowedServer()) {
            return;
        }
        if (!NativeResourceBridge.isPackMounted()) {
            EncryptedPackSyncManager.syncAndMountPack(false);
        }
        try {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft == null) {
                return;
            }
            if (minecraft.options != null && minecraft.options.resourcePacks != null && !minecraft.options.resourcePacks.contains("servant_encrypted_pack")) {
                minecraft.options.resourcePacks.add("servant_encrypted_pack");
                try {
                    minecraft.options.save();
                } catch (Throwable th) {
                }
                System.out.println("[ServantMod] Auto-added servant_encrypted_pack to options.resourcePacks");
            }
            PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
            boolean zContains = false;
            if (resourcePackRepository != null) {
                registerRepositorySource(resourcePackRepository);
                resourcePackRepository.reload();
                ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                if (!arrayList.contains("servant_encrypted_pack")) {
                    arrayList.add("servant_encrypted_pack");
                    resourcePackRepository.setSelected(arrayList);
                    System.out.println("[ServantMod] Auto-selected servant_encrypted_pack in PackRepository");
                }
                zContains = resourcePackRepository.getSelectedIds().contains("servant_encrypted_pack");
            }
            System.out.println("[ServantMod] Pack startup: mounted=" + NativeResourceBridge.isPackMounted() + ", assets=" + NativeResourceBridge.getAssetCount() + ", selected=" + zContains);
        } catch (Throwable th2) {
            System.err.println("[ServantMod] Error ensuring pack enabled at startup: " + th2.getMessage());
        }
    }

    public static void registerRepositorySource(PackRepository packRepository) {
        if (packRepository == null) {
            return;
        }
        try {
            Field field = null;
            for (Field field2 : PackRepository.class.getDeclaredFields()) {
                if (Set.class.isAssignableFrom(field2.getType())) {
                    field = field2;
                    break;
                }
            }
            if (field != null) {
                field.setAccessible(true);
                Set set = (Set) field.get(packRepository);
                if (set != null) {
                    boolean z = false;
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (((RepositorySource) it.next()) instanceof EncryptedPackProvider) {
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        try {
                            set.add(new EncryptedPackProvider());
                            System.out.println("[ServantMod] Injected EncryptedPackProvider into PackRepository.sources");
                        } catch (UnsupportedOperationException e) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
                            linkedHashSet.add(new EncryptedPackProvider());
                            field.set(packRepository, linkedHashSet);
                            System.out.println("[ServantMod] Injected EncryptedPackProvider into copied PackRepository.sources");
                        }
                    }
                }
            }
        } catch (Throwable th) {
            System.err.println("[ServantMod] Failed to inject repository source: " + th.getMessage());
        }
    }

    public static boolean isPackDisabled() {
        return packDisabled;
    }

    public static void setPackDisabled(boolean z) {
        if (z || ServerSafetyGuard.isAllowedServer()) {
            packDisabled = z;
            saveConfig();
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft != null) {
                minecraft.execute(() -> {
                    if (!z) {
                        try {
                            if (!ServerSafetyGuard.isAllowedServer()) {
                                return;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    if (!z && !NativeResourceBridge.isPackMounted() && !NativeResourceBridge.remountFromMemory()) {
                        EncryptedPackSyncManager.syncAndMountPack(false);
                    }
                    PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
                    if (resourcePackRepository != null) {
                        resourcePackRepository.reload();
                        ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                        if (z) {
                            arrayList.remove("servant_encrypted_pack");
                        } else if (!arrayList.contains("servant_encrypted_pack")) {
                            arrayList.add("servant_encrypted_pack");
                        }
                        resourcePackRepository.setSelected(arrayList);
                    }
                    if (minecraft.options != null && minecraft.options.resourcePacks != null) {
                        if (z) {
                            minecraft.options.resourcePacks.remove("servant_encrypted_pack");
                        } else if (!minecraft.options.resourcePacks.contains("servant_encrypted_pack")) {
                            minecraft.options.resourcePacks.add("servant_encrypted_pack");
                        }
                        try {
                            minecraft.options.save();
                        } catch (Throwable th) {
                        }
                    }
                    if (z) {
                        minecraft.reloadResourcePacks();
                    } else {
                        minecraft.reloadResourcePacks();
                        String strFindLocalCachedSha256 = findLocalCachedSha256();
                        if (ServerSafetyGuard.isAllowedServer() && !strFindLocalCachedSha256.isEmpty()) {
                            sendClientCheck(strFindLocalCachedSha256);
                        }
                    }
                });
            }
        }
    }

    private static boolean isPackActive(Minecraft minecraft) {
        if (minecraft == null || minecraft.getResourceManager() == null) {
            return false;
        }
        Stream streamListPacks = minecraft.getResourceManager().listPacks();
        try {
            boolean zAnyMatch = streamListPacks.anyMatch(packResources -> {
                return "servant_encrypted_pack".equals(packResources.packId());
            });
            if (streamListPacks != null) {
                streamListPacks.close();
            }
            return zAnyMatch;
        } catch (Throwable th) {
            if (streamListPacks != null) {
                try {
                    streamListPacks.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void ensurePackSelectedAndReload(Minecraft minecraft) {
        boolean z;
        if (minecraft == null || isPackDisabled() || !ServerSafetyGuard.isAllowedServer() || isReloadingPack) {
            return;
        }
        isReloadingPack = true;
        try {
            PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
            if (resourcePackRepository != null) {
                resourcePackRepository.reload();
                ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                if (!arrayList.contains("servant_encrypted_pack")) {
                    arrayList.add("servant_encrypted_pack");
                    resourcePackRepository.setSelected(arrayList);
                }
            }
            if (minecraft.getResourceManager() != null) {
                minecraft.reloadResourcePacks();
            }
            z = false;
        } catch (Throwable th) {
            System.err.println("[ServantMod] Error ensuring pack selected: " + th.getMessage());
            z = false;
        } finally {
            isReloadingPack = false;
        }
    }

    public static void register() {
        if (initialized) {
            return;
        }
        initialized = true;
        ClientPlayNetworking.registerGlobalReceiver(ResourcePackHandshakePayload.ID, (resourcePackHandshakePayload, context) -> {
            byte[] bArrData = resourcePackHandshakePayload.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            context.client().execute(() -> {
                handleServerPacket(bArrData);
            });
        });
        ClientPlayConnectionEvents.JOIN.register((clientPacketListener, packetSender, minecraft) -> {
            tickCounter = 0;
            if (!ServerSafetyGuard.isAllowedServer()) {
                suspendPack(minecraft);
                return;
            }
            if (isPackDisabled()) {
                return;
            }
            if (suspended) {
                suspensionReload.whenComplete((r4, th) -> {
                    minecraft.execute(() -> {
                        restoreSuspendedPack(minecraft);
                    });
                });
            } else if (!NativeResourceBridge.isPackMounted() || !isPackActive(minecraft)) {
                suspended = true;
                restoreSuspendedPack(minecraft);
            }
            sendClientCheck(findLocalCachedSha256());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((clientPacketListener2, minecraft2) -> {
            tickCounter = 0;
            isDownloading = false;
        });
        ClientTickEvents.END_CLIENT_TICK.register(minecraft3 -> {
            if (minecraft3.player == null) {
                return;
            }
            tickCounter++;
            if (ServerSafetyGuard.isAllowedServer()) {
                if (suspended && !isPackDisabled() && suspensionReload.isDone()) {
                    restoreSuspendedPack(minecraft3);
                }
                if (suspended) {
                    return;
                }
                if (tickCounter % 20 == 0) {
                    try {
                        PackRepository resourcePackRepository = minecraft3.getResourcePackRepository();
                        if (resourcePackRepository != null) {
                            boolean zContains = resourcePackRepository.getSelectedIds().contains("servant_encrypted_pack");
                            if (zContains && packDisabled) {
                                packDisabled = false;
                                saveConfig();
                                if (!NativeResourceBridge.isPackMounted()) {
                                    NativeResourceBridge.remountFromMemory();
                                }
                            } else if (!zContains && !packDisabled && !isPackScreenOpen()) {
                                ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                                if (!arrayList.contains("servant_encrypted_pack")) {
                                    arrayList.add("servant_encrypted_pack");
                                    resourcePackRepository.setSelected(arrayList);
                                }
                            }
                        }
                    } catch (Throwable th) {
                    }
                }
                if (tickCounter % 40 == 0 && ServerSafetyGuard.isAllowedServer() && !isPackDisabled() && !NativeResourceBridge.isPackMounted() && !isDownloading) {
                    String strFindLocalCachedSha256 = findLocalCachedSha256();
                    if (!strFindLocalCachedSha256.isEmpty()) {
                        sendClientCheck(strFindLocalCachedSha256);
                    }
                }
            }
        });
    }

    private static void suspendPack(Minecraft minecraft) {
        PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
        boolean zIsPackActive = isPackActive(minecraft);
        if (resourcePackRepository != null) {
            ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
            arrayList.remove("servant_encrypted_pack");
            resourcePackRepository.setSelected(arrayList);
        }
        suspended = true;
        nextRestoreAttempt = 0L;
        NativeResourceBridge.closeSecurePack();
        suspensionReload = zIsPackActive ? minecraft.reloadResourcePacks() : CompletableFuture.completedFuture(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void restoreSuspendedPack(Minecraft minecraft) {
        if (minecraft == null || minecraft.player == null || !ServerSafetyGuard.isAllowedServer() || isPackDisabled() || System.currentTimeMillis() < nextRestoreAttempt) {
            return;
        }
        nextRestoreAttempt = System.currentTimeMillis() + 2000;
        if (!NativeResourceBridge.isPackMounted()) {
            EncryptedPackSyncManager.syncAndMountPack(false);
        }
        if (NativeResourceBridge.isPackMounted()) {
            suspended = false;
            ensurePackSelectedAndReload(minecraft);
        }
    }

    public static void refreshPack() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.player == null || !ServerSafetyGuard.isAllowedServer()) {
            return;
        }
        packDisabled = false;
        saveConfig();
        suspendPack(minecraft);
        suspensionReload.whenComplete((r4, th) -> {
            minecraft.execute(() -> {
                restoreSuspendedPack(minecraft);
            });
        });
    }

    private static void sendClientCheck(String str) {
        if (isPackDisabled()) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeUTF(str != null ? str : "");
            dataOutputStream.write(currentSessionNonce);
            dataOutputStream.writeUTF(ClientHWIDProvider.getClientHwid());
            dataOutputStream.flush();
            ClientPlayNetworking.send(new ResourcePackHandshakePayload(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendClientReady(String str) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(4);
            dataOutputStream.writeUTF(str != null ? str : "");
            dataOutputStream.writeUTF(ClientHWIDProvider.getClientHwid());
            dataOutputStream.flush();
            ClientPlayNetworking.send(new ResourcePackHandshakePayload(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String findLocalCachedSha256() {
        String mountedSha256 = NativeResourceBridge.getMountedSha256();
        if (mountedSha256 != null && !mountedSha256.isEmpty()) {
            return mountedSha256;
        }
        File orExtractEmbeddedPack = EncryptedPackDownloader.getOrExtractEmbeddedPack();
        if (orExtractEmbeddedPack != null && orExtractEmbeddedPack.exists()) {
            String name = orExtractEmbeddedPack.getName();
            if (name.endsWith(".srp")) {
                return name.substring(0, name.length() - 4);
            }
        }
        File fileFindAnyFileInResourcePacks = EncryptedPackDownloader.findAnyFileInResourcePacks();
        if (fileFindAnyFileInResourcePacks != null) {
            return EncryptedPackDownloader.computeFileSha256(fileFindAnyFileInResourcePacks);
        }
        File[] fileArrListFiles = EncryptedPackDownloader.getCacheDirectory().listFiles((file, str) -> {
            return str.endsWith(".srp");
        });
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            String name2 = fileArrListFiles[0].getName();
            return name2.substring(0, name2.length() - 4);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleServerPacket(byte[] bArr) {
        if (ServerSafetyGuard.isAllowedServer()) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                byte b = dataInputStream.readByte();
                if (b == 5) {
                    if (!isPackDisabled()) {
                        sendClientCheck(findLocalCachedSha256());
                    }
                } else if (b == 3) {
                    String utf = dataInputStream.readUTF();
                    short s = dataInputStream.readShort();
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < s; i++) {
                        arrayList.add(dataInputStream.readUTF());
                    }
                    if (isPackDisabled()) {
                        return;
                    }
                    String mountedSha256 = NativeResourceBridge.getMountedSha256();
                    if (mountedSha256 != null && mountedSha256.equalsIgnoreCase(utf) && NativeResourceBridge.isPackMounted()) {
                        System.out.println("[ServantMod] Pack already mounted with same sha256 (" + utf + "), skipping download");
                        sendClientReady(utf);
                        return;
                    }
                    String embeddedPackSha256 = EncryptedPackDownloader.getEmbeddedPackSha256();
                    if (embeddedPackSha256 != null && embeddedPackSha256.equalsIgnoreCase(utf)) {
                        System.out.println("[ServantMod] Server pack matches embedded pack (" + utf + "), skipping download");
                        sendClientReady(utf);
                    } else if (EncryptedPackDownloader.hasValidCache(utf)) {
                        sendClientReady(utf);
                    } else {
                        if (isDownloading) {
                            return;
                        }
                        isDownloading = true;
                        CompletableFuture.runAsync(() -> {
                            try {
                                System.out.println("[ServantMod] Server requested download of pack " + utf);
                                EncryptedPackDownloader.downloadPackWithFallback(arrayList, utf);
                                Minecraft minecraft = Minecraft.getInstance();
                                if (minecraft != null) {
                                    minecraft.execute(() -> {
                                        isDownloading = false;
                                        sendClientReady(utf);
                                    });
                                }
                            } catch (Exception e) {
                                isDownloading = false;
                                e.printStackTrace();
                            }
                        });
                    }
                } else if (b == 2) {
                    String utf2 = dataInputStream.readUTF();
                    byte[] nBytes = dataInputStream.readNBytes(16);
                    byte[] nBytes2 = dataInputStream.readNBytes(dataInputStream.readShort());
                    if (isPackDisabled()) {
                        return;
                    }
                    if (NativeResourceBridge.isPackMounted() && utf2.equalsIgnoreCase(NativeResourceBridge.getMountedSha256())) {
                        Minecraft minecraft = Minecraft.getInstance();
                        if (!isPackActive(minecraft)) {
                            ensurePackSelectedAndReload(minecraft);
                            return;
                        }
                        return;
                    }
                    File cachedFile = EncryptedPackDownloader.getCachedFile(utf2);
                    boolean z = cachedFile != null && cachedFile.equals(EncryptedPackDownloader.getOrExtractEmbeddedPack());
                    if (cachedFile == null || !cachedFile.exists()) {
                        cachedFile = EncryptedPackDownloader.getOrExtractEmbeddedPack();
                        if (cachedFile != null && cachedFile.exists()) {
                            z = true;
                            System.out.println("[ServantMod] Key received, using embedded pack as source: " + cachedFile.getName());
                        }
                    }
                    if (cachedFile != null && cachedFile.exists()) {
                        String strComputeFileSha256 = EncryptedPackDownloader.computeFileSha256(cachedFile);
                        if (NativeResourceBridge.isPackMounted() && strComputeFileSha256.equalsIgnoreCase(NativeResourceBridge.getMountedSha256())) {
                            if (!isPackActive(Minecraft.getInstance())) {
                                ensurePackSelectedAndReload(Minecraft.getInstance());
                                return;
                            }
                            return;
                        }
                        String clientHwid = ClientHWIDProvider.getClientHwid();
                        boolean zInitSecurePack = NativeResourceBridge.initSecurePack(cachedFile, unmaskKey(nBytes2, deriveNativeSessionSalt(clientHwid, nBytes)), strComputeFileSha256, z);
                        if (!zInitSecurePack) {
                            zInitSecurePack = NativeResourceBridge.initSecurePack(cachedFile, unmaskKey(nBytes2, deriveLegacySessionSalt(clientHwid, nBytes)), strComputeFileSha256, z);
                        }
                        System.out.println("[ServantMod] Master key applied for " + cachedFile.getName() + ", mount result: " + zInitSecurePack);
                        if (zInitSecurePack && !isPackDisabled()) {
                            applyPackFast(Minecraft.getInstance());
                        }
                    } else {
                        System.err.println("[ServantMod] Key received but file not found in cache or embedded: " + (cachedFile != null ? cachedFile.getAbsolutePath() : "null"));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static byte[] unmaskKey(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return bArr3;
    }

    private static byte[] deriveNativeSessionSalt(String str, byte[] bArr) {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                if (bArr != null) {
                    byteArrayOutputStream.write(bArr);
                }
                byteArrayOutputStream.write("SERVANT_SALT_CONST_2026".getBytes(StandardCharsets.UTF_8));
                byte[] bArrComputeHmacNative = NativeSecurityBridge.computeHmacNative(byteArrayOutputStream.toByteArray());
                if (bArrComputeHmacNative != null && bArrComputeHmacNative.length == 32) {
                    return bArrComputeHmacNative;
                }
            } catch (Throwable th) {
            }
        }
        return deriveLegacySessionSalt(str, bArr);
    }

    private static byte[] deriveLegacySessionSalt(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            if (bArr != null) {
                messageDigest.update(bArr);
            }
            messageDigest.update("SERVANT_SALT_CONST_2026".getBytes(StandardCharsets.UTF_8));
            return messageDigest.digest();
        } catch (Exception e) {
            return new byte[32];
        }
    }

    private static void applyPackFast(Minecraft minecraft) {
        if (minecraft == null || isPackDisabled()) {
            return;
        }
        minecraft.execute(() -> {
            try {
                ensurePackSelectedAndReload(minecraft);
                System.out.println("[ServantMod] Encrypted pack active! Total assets mounted: " + NativeResourceBridge.getAssetCount());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
