package ru.kameshekf.servantmod.v263.internal;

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
import java.util.List;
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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIlIIllllIIlIIlllllIIIlI.class */
public final class lIlIIllllIIlIIlllllIIIlI {
    private static final byte IIIIIIII = 1;
    private static final byte IIIIIIIl = 2;
    private static final byte IIIIIIlI = 3;
    private static final byte IIIIIIll = 4;
    private static final byte IIIIIlII = 5;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f211IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static int f212IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile boolean f213IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private static volatile boolean f214IIIIIIlI = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Path f215IIIIIIII = FabricLoader.getInstance().getConfigDir().resolve(NativeEngine.s(12378)).resolve(NativeEngine.s(12550));

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final byte[] f216IIIIIIII = new byte[16];

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private static volatile boolean f217IIIIIIll;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile CompletableFuture<Void> f218IIIIIIII;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private static volatile boolean f219IIIIIlII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static long f220IIIIIIII;

    private lIlIIllllIIlIIlllllIIIlI() {
    }

    private static void IIIIIIll() {
        try {
            if (Files.exists(f215IIIIIIII, new LinkOption[0])) {
                JsonElement string = JsonParser.parseString(Files.readString(f215IIIIIIII, StandardCharsets.UTF_8));
                if (string.isJsonObject() && string.getAsJsonObject().has(NativeEngine.s(12535))) {
                    f214IIIIIIlI = string.getAsJsonObject().get(NativeEngine.s(12535)).getAsBoolean();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void IIIIIlII() {
        try {
            Files.createDirectories(f215IIIIIIII.getParent(), new FileAttribute[0]);
            Files.writeString(f215IIIIIIII, "{\n  \"disabled\": " + f214IIIIIIlI + "\n}\n", StandardCharsets.UTF_8, new OpenOption[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean IIIIIIII() {
        try {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft == null) {
                return false;
            }
            Object objInvoke = null;
            try {
                for (Field field : minecraft.getClass().getFields()) {
                    if (field.getName().equals(NativeEngine.s(12536)) || field.getName().equals(NativeEngine.s(12537))) {
                        Object obj = field.get(minecraft);
                        if (obj == null) {
                            break;
                        }
                        for (Method method : obj.getClass().getMethods()) {
                            if (method.getParameterCount() == 0 && (method.getName().equals(NativeEngine.s(12538)) || method.getName().equals(NativeEngine.s(12539)))) {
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
                        if (field2.getName().equals(NativeEngine.s(12538)) || field2.getName().equals(NativeEngine.s(12540)) || field2.getName().equals(NativeEngine.s(12541))) {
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
            return name.contains(NativeEngine.s(12542)) || name.equals(NativeEngine.s(12543));
        } catch (Throwable th3) {
            return false;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m237IIIIIIII() {
        if (IIIIIIIl() || !IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            return;
        }
        if (!IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
            llIIlIIllllllIIIIIlIIllI.IIIIIIII(false);
        }
        try {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft == null) {
                return;
            }
            if (minecraft.options != null && minecraft.options.resourcePacks != null && !minecraft.options.resourcePacks.contains(NativeEngine.s(12308))) {
                minecraft.options.resourcePacks.add(NativeEngine.s(12308));
                try {
                    minecraft.options.save();
                } catch (Throwable th) {
                }
                System.out.println(NativeEngine.s(12544));
            }
            PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
            boolean zContains = false;
            if (resourcePackRepository != null) {
                IIIIIIII(resourcePackRepository);
                resourcePackRepository.reload();
                ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                if (!arrayList.contains(NativeEngine.s(12308))) {
                    arrayList.add(NativeEngine.s(12308));
                    resourcePackRepository.setSelected(arrayList);
                    System.out.println(NativeEngine.s(12545));
                }
                zContains = resourcePackRepository.getSelectedIds().contains(NativeEngine.s(12308));
            }
            System.out.println("[ServantMod] Pack startup: mounted=" + IlIllllIIlllllIllIlIIlII.IIIIIIlI() + ", assets=" + IlIllllIIlllllIllIlIIlII.IIIIIIII() + ", selected=" + zContains);
        } catch (Throwable th2) {
            System.err.println("[ServantMod] Error ensuring pack enabled at startup: " + th2.getMessage());
        }
    }

    public static void IIIIIIII(PackRepository packRepository) {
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
                        if (((RepositorySource) it.next()) instanceof lIlIIlIIIlIlIllIIIlIllIl) {
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        try {
                            set.add(new lIlIIlIIIlIlIllIIIlIllIl());
                            System.out.println(NativeEngine.s(12546));
                        } catch (UnsupportedOperationException e) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
                            linkedHashSet.add(new lIlIIlIIIlIlIllIIIlIllIl());
                            field.set(packRepository, linkedHashSet);
                            System.out.println(NativeEngine.s(12547));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            System.err.println("[ServantMod] Failed to inject repository source: " + th.getMessage());
        }
    }

    public static boolean IIIIIIIl() {
        return f214IIIIIIlI;
    }

    public static void IIIIIIII(boolean z) {
        if (z || IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            f214IIIIIIlI = z;
            IIIIIlII();
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft != null) {
                minecraft.execute(() -> {
                    NativeEngine.onPackToggle(z, minecraft);
                });
            }
        }
    }

    private static boolean IIIIIIII(Minecraft minecraft) {
        if (minecraft == null || minecraft.getResourceManager() == null) {
            return false;
        }
        Stream streamListPacks = minecraft.getResourceManager().listPacks();
        try {
            boolean zAnyMatch = streamListPacks.anyMatch(packResources -> {
                return NativeEngine.s(12308).equals(packResources.packId());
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

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m238IIIIIIII(Minecraft minecraft) {
        boolean z;
        if (minecraft == null || IIIIIIIl() || !IIIIlIlllllIlIlllIlIllll.IIIIIIII() || f217IIIIIIll) {
            return;
        }
        f217IIIIIIll = true;
        try {
            PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
            if (resourcePackRepository != null) {
                resourcePackRepository.reload();
                ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                if (!arrayList.contains(NativeEngine.s(12308))) {
                    arrayList.add(NativeEngine.s(12308));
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
            f217IIIIIIll = false;
        }
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static void m239IIIIIIIl() {
        if (f211IIIIIIII) {
            return;
        }
        f211IIIIIIII = true;
        ClientPlayNetworking.registerGlobalReceiver(lIIlIIlIlIIIlllIIlIllIIl.ID, (liiliililiiillliililliil, context) -> {
            byte[] bArrData = liiliililiiillliililliil.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            context.client().execute(() -> {
                IIIIIIII(bArrData);
            });
        });
        ClientPlayConnectionEvents.JOIN.register((clientPacketListener, packetSender, minecraft) -> {
            f212IIIIIIII = 0;
            if (!IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
                IIIIIIIl(minecraft);
                return;
            }
            if (IIIIIIIl()) {
                return;
            }
            if (f219IIIIIlII) {
                f218IIIIIIII.whenComplete((r4, th) -> {
                    minecraft.execute(() -> {
                        IIIIIIlI(minecraft);
                    });
                });
            } else if (!IlIllllIIlllllIllIlIIlII.IIIIIIlI() || !IIIIIIII(minecraft)) {
                f219IIIIIlII = true;
                IIIIIIlI(minecraft);
            }
            IIIIIIII(m240IIIIIIII());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((clientPacketListener2, minecraft2) -> {
            f212IIIIIIII = 0;
            f213IIIIIIIl = false;
        });
        ClientTickEvents.END_CLIENT_TICK.register(minecraft3 -> {
            if (minecraft3.player == null) {
                return;
            }
            f212IIIIIIII++;
            if (IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
                if (f219IIIIIlII && !IIIIIIIl() && f218IIIIIIII.isDone()) {
                    IIIIIIlI(minecraft3);
                }
                if (f219IIIIIlII) {
                    return;
                }
                if (f212IIIIIIII % 20 == 0) {
                    try {
                        PackRepository resourcePackRepository = minecraft3.getResourcePackRepository();
                        if (resourcePackRepository != null) {
                            boolean zContains = resourcePackRepository.getSelectedIds().contains(NativeEngine.s(12308));
                            if (zContains && f214IIIIIIlI) {
                                f214IIIIIIlI = false;
                                IIIIIlII();
                                if (!IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
                                    IlIllllIIlllllIllIlIIlII.IIIIIIIl();
                                }
                            } else if (!zContains && !f214IIIIIIlI && !IIIIIIII()) {
                                ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
                                if (!arrayList.contains(NativeEngine.s(12308))) {
                                    arrayList.add(NativeEngine.s(12308));
                                    resourcePackRepository.setSelected(arrayList);
                                }
                            }
                        }
                    } catch (Throwable th) {
                    }
                }
                if (f212IIIIIIII % 40 != 0 || !IIIIlIlllllIlIlllIlIllll.IIIIIIII() || IIIIIIIl() || IlIllllIIlllllIllIlIIlII.IIIIIIlI() || f213IIIIIIIl) {
                    return;
                }
                String strM240IIIIIIII = m240IIIIIIII();
                if (strM240IIIIIIII.isEmpty()) {
                    return;
                }
                IIIIIIII(strM240IIIIIIII);
            }
        });
    }

    private static void IIIIIIIl(Minecraft minecraft) {
        PackRepository resourcePackRepository = minecraft.getResourcePackRepository();
        boolean zIIIIIIII = IIIIIIII(minecraft);
        if (resourcePackRepository != null) {
            ArrayList arrayList = new ArrayList(resourcePackRepository.getSelectedIds());
            arrayList.remove(NativeEngine.s(12308));
            resourcePackRepository.setSelected(arrayList);
        }
        f219IIIIIlII = true;
        f220IIIIIIII = 0L;
        IlIllllIIlllllIllIlIIlII.m188IIIIIIII();
        f218IIIIIIII = zIIIIIIII ? minecraft.reloadResourcePacks() : CompletableFuture.completedFuture(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IIIIIIlI(Minecraft minecraft) {
        if (minecraft == null || minecraft.player == null || !IIIIlIlllllIlIlllIlIllll.IIIIIIII() || IIIIIIIl() || System.currentTimeMillis() < f220IIIIIIII) {
            return;
        }
        f220IIIIIIII = System.currentTimeMillis() + 2000;
        if (!IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
            llIIlIIllllllIIIIIlIIllI.IIIIIIII(false);
        }
        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
            f219IIIIIlII = false;
            m238IIIIIIII(minecraft);
        }
    }

    public static void IIIIIIlI() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.player == null || !IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            return;
        }
        f214IIIIIIlI = false;
        IIIIIlII();
        IIIIIIIl(minecraft);
        f218IIIIIIII.whenComplete((r4, th) -> {
            minecraft.execute(() -> {
                IIIIIIlI(minecraft);
            });
        });
    }

    private static void IIIIIIII(String str) {
        if (IIIIIIIl()) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeUTF(str != null ? str : "");
            dataOutputStream.write(f216IIIIIIII);
            dataOutputStream.writeUTF(IlIIlIIllllllIIIIlIlIlII.m183IIIIIIII());
            dataOutputStream.flush();
            ClientPlayNetworking.send(new lIIlIIlIlIIIlllIIlIllIIl(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void IIIIIIIl(String str) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(4);
            dataOutputStream.writeUTF(str != null ? str : "");
            dataOutputStream.writeUTF(IlIIlIIllllllIIIIlIlIlII.m183IIIIIIII());
            dataOutputStream.flush();
            ClientPlayNetworking.send(new lIIlIIlIlIIIlllIIlIllIIl(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m240IIIIIIII() {
        String strM189IIIIIIII = IlIllllIIlllllIllIlIIlII.m189IIIIIIII();
        if (strM189IIIIIIII != null && !strM189IIIIIIII.isEmpty()) {
            return strM189IIIIIIII;
        }
        File fileM254IIIIIIII = llIlIlIlIlllIIlIIllIlIlI.m254IIIIIIII();
        if (fileM254IIIIIIII != null && fileM254IIIIIIII.exists()) {
            String name = fileM254IIIIIIII.getName();
            if (name.endsWith(NativeEngine.s(12548))) {
                return name.substring(0, name.length() - 4);
            }
        }
        File fileIIIIIIll = llIlIlIlIlllIIlIIllIlIlI.IIIIIIll();
        if (fileIIIIIIll != null) {
            return llIlIlIlIlllIIlIIllIlIlI.m257IIIIIIII(fileIIIIIIll);
        }
        File[] fileArrListFiles = llIlIlIlIlllIIlIIllIlIlI.IIIIIIIl().listFiles((file, str) -> {
            return str.endsWith(NativeEngine.s(12548));
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return "";
        }
        String name2 = fileArrListFiles[0].getName();
        return name2.substring(0, name2.length() - 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IIIIIIII(byte[] bArr) {
        if (IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                byte b = dataInputStream.readByte();
                if (b == 5) {
                    if (!IIIIIIIl()) {
                        IIIIIIII(m240IIIIIIII());
                    }
                } else if (b == 3) {
                    String utf = dataInputStream.readUTF();
                    short s = dataInputStream.readShort();
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < s; i++) {
                        arrayList.add(dataInputStream.readUTF());
                    }
                    if (IIIIIIIl()) {
                        return;
                    }
                    String strM189IIIIIIII = IlIllllIIlllllIllIlIIlII.m189IIIIIIII();
                    if (strM189IIIIIIII != null && strM189IIIIIIII.equalsIgnoreCase(utf) && IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
                        System.out.println("[ServantMod] Pack already mounted with same sha256 (" + utf + "), skipping download");
                        IIIIIIIl(utf);
                        return;
                    }
                    String strM253IIIIIIII = llIlIlIlIlllIIlIIllIlIlI.m253IIIIIIII();
                    if (strM253IIIIIIII != null && strM253IIIIIIII.equalsIgnoreCase(utf)) {
                        System.out.println("[ServantMod] Server pack matches embedded pack (" + utf + "), skipping download");
                        IIIIIIIl(utf);
                    } else if (llIlIlIlIlllIIlIIllIlIlI.m255IIIIIIII(utf)) {
                        IIIIIIIl(utf);
                    } else {
                        if (f213IIIIIIIl) {
                            return;
                        }
                        f213IIIIIIIl = true;
                        CompletableFuture.runAsync(() -> {
                            try {
                                System.out.println("[ServantMod] Server requested download of pack " + utf);
                                llIlIlIlIlllIIlIIllIlIlI.IIIIIIII((List<String>) arrayList, utf);
                                Minecraft minecraft = Minecraft.getInstance();
                                if (minecraft != null) {
                                    minecraft.execute(() -> {
                                        f213IIIIIIIl = false;
                                        IIIIIIIl(utf);
                                    });
                                }
                            } catch (Exception e) {
                                f213IIIIIIIl = false;
                                e.printStackTrace();
                            }
                        });
                    }
                } else if (b == 2) {
                    String utf2 = dataInputStream.readUTF();
                    byte[] nBytes = dataInputStream.readNBytes(16);
                    byte[] nBytes2 = dataInputStream.readNBytes(dataInputStream.readShort());
                    if (IIIIIIIl()) {
                        return;
                    }
                    if (IlIllllIIlllllIllIlIIlII.IIIIIIlI() && utf2.equalsIgnoreCase(IlIllllIIlllllIllIlIIlII.m189IIIIIIII())) {
                        Minecraft minecraft = Minecraft.getInstance();
                        if (IIIIIIII(minecraft)) {
                            return;
                        }
                        m238IIIIIIII(minecraft);
                        return;
                    }
                    File fileIIIIIIIl = llIlIlIlIlllIIlIIllIlIlI.IIIIIIIl(utf2);
                    boolean z = fileIIIIIIIl != null && fileIIIIIIIl.equals(llIlIlIlIlllIIlIIllIlIlI.m254IIIIIIII());
                    if (fileIIIIIIIl == null || !fileIIIIIIIl.exists()) {
                        fileIIIIIIIl = llIlIlIlIlllIIlIIllIlIlI.m254IIIIIIII();
                        if (fileIIIIIIIl != null && fileIIIIIIIl.exists()) {
                            z = true;
                            System.out.println("[ServantMod] Key received, using embedded pack as source: " + fileIIIIIIIl.getName());
                        }
                    }
                    if (fileIIIIIIIl == null || !fileIIIIIIIl.exists()) {
                        System.err.println("[ServantMod] Key received but file not found in cache or embedded: " + (fileIIIIIIIl != null ? fileIIIIIIIl.getAbsolutePath() : NativeEngine.s(12384)));
                    } else {
                        String strM257IIIIIIII = llIlIlIlIlllIIlIIllIlIlI.m257IIIIIIII(fileIIIIIIIl);
                        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI() && strM257IIIIIIII.equalsIgnoreCase(IlIllllIIlllllIllIlIIlII.m189IIIIIIII())) {
                            if (IIIIIIII(Minecraft.getInstance())) {
                                return;
                            }
                            m238IIIIIIII(Minecraft.getInstance());
                            return;
                        }
                        String strM183IIIIIIII = IlIIlIIllllllIIIIlIlIlII.m183IIIIIIII();
                        boolean zIIIIIIII = IlIllllIIlllllIllIlIIlII.IIIIIIII(fileIIIIIIIl, IIIIIIII(nBytes2, IIIIIIII(strM183IIIIIIII, nBytes)), strM257IIIIIIII, z);
                        if (!zIIIIIIII) {
                            zIIIIIIII = IlIllllIIlllllIllIlIIlII.IIIIIIII(fileIIIIIIIl, IIIIIIII(nBytes2, IIIIIIIl(strM183IIIIIIII, nBytes)), strM257IIIIIIII, z);
                        }
                        System.out.println("[ServantMod] Master key applied for " + fileIIIIIIIl.getName() + ", mount result: " + zIIIIIIII);
                        if (zIIIIIIII && !IIIIIIIl()) {
                            IIIIIIll(Minecraft.getInstance());
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static byte[] IIIIIIII(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return bArr3;
    }

    private static byte[] IIIIIIII(String str, byte[] bArr) {
        if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                if (bArr != null) {
                    byteArrayOutputStream.write(bArr);
                }
                byteArrayOutputStream.write(NativeEngine.s(12549).getBytes(StandardCharsets.UTF_8));
                byte[] bArrM161IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m161IIIIIIII(byteArrayOutputStream.toByteArray());
                if (bArrM161IIIIIIII != null && bArrM161IIIIIIII.length == 32) {
                    return bArrM161IIIIIIII;
                }
            } catch (Throwable th) {
            }
        }
        return IIIIIIIl(str, bArr);
    }

    private static byte[] IIIIIIIl(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(12317));
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            if (bArr != null) {
                messageDigest.update(bArr);
            }
            messageDigest.update(NativeEngine.s(12549).getBytes(StandardCharsets.UTF_8));
            return messageDigest.digest();
        } catch (Exception e) {
            return new byte[32];
        }
    }

    private static void IIIIIIll(Minecraft minecraft) {
        if (minecraft == null || IIIIIIIl()) {
            return;
        }
        minecraft.execute(() -> {
            try {
                m238IIIIIIII(minecraft);
                System.out.println("[ServantMod] Encrypted pack active! Total assets mounted: " + IlIllllIIlllllIllIlIIlII.IIIIIIII());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    static {
        new SecureRandom().nextBytes(f216IIIIIIII);
        IIIIIIll();
        f217IIIIIIll = false;
        f218IIIIIIII = CompletableFuture.completedFuture(null);
        f219IIIIIlII = false;
        f220IIIIIIII = 0L;
    }
}
