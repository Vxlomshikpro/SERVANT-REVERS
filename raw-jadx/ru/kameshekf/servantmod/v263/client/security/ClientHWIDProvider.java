package ru.kameshekf.servantmod.v263.client.security;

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

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider.class */
public final class ClientHWIDProvider {
    private static volatile HWIDData cachedData = null;
    private static volatile RawHardwareComponents rawCached = null;

    private static byte[] computeNativeOrFallbackHmac(byte[] bArr, byte[] bArr2) {
        return NativeEngine.computeHmacNative(bArr);
    }

    public static String bytesToHex(byte[] bArr) {
        return NativeEngine.bytesToHex(bArr);
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData.class */
    public static final class HWIDData extends Record {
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

        public HWIDData(String masterHwid, String cpuHash, String boardHash, String diskHash, String osHash, String macHash, int cores, String osName, String osArch, byte[] signature) {
            this.masterHwid = masterHwid;
            this.cpuHash = cpuHash;
            this.boardHash = boardHash;
            this.diskHash = diskHash;
            this.osHash = osHash;
            this.macHash = macHash;
            this.cores = cores;
            this.osName = osName;
            this.osArch = osArch;
            this.signature = signature;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, HWIDData.class), HWIDData.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, HWIDData.class), HWIDData.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, HWIDData.class, Object.class), HWIDData.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$HWIDData;->signature:[B").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents.class */
    private static final class RawHardwareComponents extends Record {
        private final String cpuId;
        private final String boardId;
        private final String diskId;
        private final String osId;
        private final String macId;
        private final int cores;
        private final String osName;
        private final String osArch;

        private RawHardwareComponents(String cpuId, String boardId, String diskId, String osId, String macId, int cores, String osName, String osArch) {
            this.cpuId = cpuId;
            this.boardId = boardId;
            this.diskId = diskId;
            this.osId = osId;
            this.macId = macId;
            this.cores = cores;
            this.osName = osName;
            this.osArch = osArch;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, RawHardwareComponents.class), RawHardwareComponents.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, RawHardwareComponents.class), RawHardwareComponents.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, RawHardwareComponents.class, Object.class), RawHardwareComponents.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->cores:I", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/v263/client/security/ClientHWIDProvider$RawHardwareComponents;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    public static void initializeAsync() {
        CompletableFuture.runAsync(() -> {
            try {
                NativeSecurityBridge.ensureLoaded();
                getRawComponents();
            } catch (Throwable th) {
            }
        });
    }

    private static RawHardwareComponents getRawComponents() {
        String linuxCpuId;
        String linuxBoardId;
        String linuxDiskId;
        String linuxMachineId;
        if (rawCached != null) {
            return rawCached;
        }
        synchronized (ClientHWIDProvider.class) {
            if (rawCached != null) {
                return rawCached;
            }
            NativeSecurityBridge.ensureLoaded();
            String lowerCase = System.getProperty("os.name", "unknown").toLowerCase(Locale.ROOT);
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            String property = System.getProperty("os.name", "unknown");
            String property2 = System.getProperty("os.arch", "unknown");
            String primaryMacAddress = getPrimaryMacAddress();
            if (lowerCase.contains("win")) {
                linuxCpuId = getWindowsCpuId();
                linuxBoardId = getWindowsMotherboardId();
                linuxDiskId = getWindowsDiskId();
                linuxMachineId = getWindowsMachineGuid();
            } else if (lowerCase.contains("mac")) {
                linuxCpuId = getMacCpuId();
                linuxBoardId = getMacPlatformUuid();
                linuxDiskId = getMacDiskId();
                linuxMachineId = linuxBoardId;
            } else {
                linuxCpuId = getLinuxCpuId();
                linuxBoardId = getLinuxBoardId();
                linuxDiskId = getLinuxDiskId();
                linuxMachineId = getLinuxMachineId();
            }
            if (linuxCpuId == null || linuxCpuId.trim().isEmpty()) {
                linuxCpuId = "CPU-" + iAvailableProcessors + "-" + System.getenv("PROCESSOR_IDENTIFIER") + "-" + property2;
            }
            if (linuxBoardId == null || linuxBoardId.trim().isEmpty()) {
                linuxBoardId = "BOARD-" + System.getProperty("user.name") + "-" + System.getenv("COMPUTERNAME");
            }
            if (linuxDiskId == null || linuxDiskId.trim().isEmpty()) {
                linuxDiskId = "DISK-" + getFallbackDiskId();
            }
            if (linuxMachineId == null || linuxMachineId.trim().isEmpty()) {
                linuxMachineId = "OS-" + System.getProperty("user.home") + "-" + System.getProperty("os.version");
            }
            if (primaryMacAddress == null || primaryMacAddress.trim().isEmpty()) {
                primaryMacAddress = "02:00:00:" + hexByte(iAvailableProcessors) + ":" + hexByte(property2.hashCode() >> 8) + ":" + hexByte(property.hashCode());
            }
            rawCached = new RawHardwareComponents(linuxCpuId.trim(), linuxBoardId.trim(), linuxDiskId.trim(), linuxMachineId.trim(), primaryMacAddress.trim(), iAvailableProcessors, property, property2);
            return rawCached;
        }
    }

    public static HWIDData generateHwidData(byte[] bArr, long j, byte[] bArr2) {
        RawHardwareComponents rawComponents = getRawComponents();
        String strSha256Hex = sha256Hex(rawComponents.cpuId);
        String strSha256Hex2 = sha256Hex(rawComponents.boardId);
        String strSha256Hex3 = sha256Hex(rawComponents.diskId);
        String strSha256Hex4 = sha256Hex(rawComponents.osId);
        String strSha256Hex5 = sha256Hex(rawComponents.macId);
        String strBytesToHex = bytesToHex(computeNativeOrFallbackHmac((strSha256Hex + ":" + strSha256Hex2 + ":" + strSha256Hex3 + ":" + strSha256Hex4 + ":" + strSha256Hex5).getBytes(StandardCharsets.UTF_8), bArr2));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(strBytesToHex.getBytes(StandardCharsets.UTF_8));
            byteArrayOutputStream.write(bArr);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(j);
            dataOutputStream.flush();
        } catch (IOException e) {
        }
        return new HWIDData(strBytesToHex, strSha256Hex, strSha256Hex2, strSha256Hex3, strSha256Hex4, strSha256Hex5, rawComponents.cores, rawComponents.osName, rawComponents.osArch, computeNativeOrFallbackHmac(byteArrayOutputStream.toByteArray(), bArr2));
    }

    private static String getWindowsMachineGuid() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeMachineGuid = NativeSecurityBridge.getNativeMachineGuid();
                if (nativeMachineGuid != null && !nativeMachineGuid.trim().isEmpty()) {
                    return nativeMachineGuid.trim();
                }
            } catch (Throwable th) {
            }
        }
        return "GUID-" + System.getProperty("user.home", "") + "-" + System.getProperty("os.version", "");
    }

    private static String getWindowsCpuId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeCpuId = NativeSecurityBridge.getNativeCpuId();
                if (nativeCpuId != null && !nativeCpuId.trim().isEmpty()) {
                    return nativeCpuId.trim();
                }
            } catch (Throwable th) {
            }
        }
        String str = System.getenv("PROCESSOR_IDENTIFIER");
        return (str == null || str.isEmpty()) ? "CPU-" + Runtime.getRuntime().availableProcessors() + "-" + System.getProperty("os.arch", "x64") : str;
    }

    private static String getWindowsMotherboardId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeMotherboardId = NativeSecurityBridge.getNativeMotherboardId();
                if (nativeMotherboardId != null && !nativeMotherboardId.trim().isEmpty() && !nativeMotherboardId.equalsIgnoreCase("none")) {
                    return nativeMotherboardId.trim();
                }
            } catch (Throwable th) {
            }
        }
        String str = System.getenv("COMPUTERNAME");
        return "BOARD-" + (str != null ? str : "PC") + "-" + System.getProperty("user.name", "unknown");
    }

    private static String getWindowsDiskId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeDiskSerial = NativeSecurityBridge.getNativeDiskSerial();
                if (nativeDiskSerial != null && !nativeDiskSerial.trim().isEmpty()) {
                    return nativeDiskSerial.trim();
                }
            } catch (Throwable th) {
            }
        }
        return getFallbackDiskId();
    }

    private static String getLinuxMachineId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            String nativeMachineGuid = NativeSecurityBridge.getNativeMachineGuid();
            if (nativeMachineGuid != null && !nativeMachineGuid.trim().isEmpty()) {
                return nativeMachineGuid.trim();
            }
        }
        try {
            Path path = Paths.get("/etc/machine-id", new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                return Files.readString(path).trim();
            }
            Path path2 = Paths.get("/var/lib/dbus/machine-id", new String[0]);
            if (Files.exists(path2, new LinkOption[0])) {
                return Files.readString(path2).trim();
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String getLinuxBoardId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            String nativeMotherboardId = NativeSecurityBridge.getNativeMotherboardId();
            if (nativeMotherboardId != null && !nativeMotherboardId.trim().isEmpty() && !nativeMotherboardId.equalsIgnoreCase("none")) {
                return nativeMotherboardId.trim();
            }
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : new String[]{"/sys/class/dmi/id/product_uuid", "/sys/class/dmi/id/board_serial", "/sys/class/dmi/id/board_vendor", "/sys/class/dmi/id/board_name", "/sys/class/dmi/id/product_name", "/sys/class/dmi/id/bios_version"}) {
                try {
                    Path path = Paths.get(str, new String[0]);
                    if (Files.exists(path, new LinkOption[0]) && Files.isReadable(path)) {
                        String strTrim = Files.readString(path).trim();
                        if (!strTrim.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append("-");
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

    private static String getLinuxCpuId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            String nativeCpuId = NativeSecurityBridge.getNativeCpuId();
            if (nativeCpuId != null && !nativeCpuId.trim().isEmpty()) {
                return nativeCpuId.trim();
            }
        }
        try {
            Path path = Paths.get("/proc/cpuinfo", new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                for (String str : Files.readAllLines(path)) {
                    if (str.startsWith("model name") || str.startsWith("Serial") || str.startsWith("Hardware")) {
                        return str.trim();
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String getLinuxDiskId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            String nativeDiskSerial = NativeSecurityBridge.getNativeDiskSerial();
            if (nativeDiskSerial != null && !nativeDiskSerial.trim().isEmpty()) {
                return nativeDiskSerial.trim();
            }
        }
        try {
            Path path = Paths.get("/etc/fstab", new String[0]);
            if (Files.exists(path, new LinkOption[0])) {
                Iterator<String> it = Files.readAllLines(path).iterator();
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (!strTrim.startsWith("#") && strTrim.contains("UUID=")) {
                        return strTrim.substring(strTrim.indexOf("UUID=") + 5).split("\\s+")[0].replace("\"", "").replace("'", "").trim();
                    }
                }
            }
            Path path2 = Paths.get("/dev/disk/by-uuid", new String[0]);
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

    private static String getMacPlatformUuid() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder("ioreg", "-rd1", "-c", "IOPlatformExpertDevice").start().getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (line.contains("IOPlatformUUID")) {
                            String[] strArrSplit = line.split("=");
                            if (strArrSplit.length > 1) {
                                String strTrim = strArrSplit[1].replace("\"", "").trim();
                                bufferedReader.close();
                                return strTrim;
                            }
                        }
                    } else {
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
            }
        } catch (Throwable th3) {
            return null;
        }
    }

    private static String getMacCpuId() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder("sysctl", "-n", "machdep.cpu.brand_string").start().getInputStream()));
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

    private static String getMacDiskId() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder("diskutil", "info", "/").start().getInputStream()));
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
            } while (!line.contains("Volume UUID:"));
            String strTrim = line.replace("Volume UUID:", "").trim();
            bufferedReader.close();
            return strTrim;
        } catch (Throwable th3) {
            return null;
        }
    }

    private static String getPrimaryMacAddress() {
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
                            sb.append(hexByte(hardwareAddress[i]));
                            if (i < hardwareAddress.length - 1) {
                                sb.append(":");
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

    private static String getFallbackDiskId() {
        try {
            return String.valueOf(new File(".").getTotalSpace());
        } catch (Throwable th) {
            return "0";
        }
    }

    public static String sha256Hex(String str) {
        try {
            return bytesToHex(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("SHA-256 computation failed", e);
        }
    }

    public static String hmacSha256Hex(byte[] bArr, byte[] bArr2) {
        return bytesToHex(computeHmacSha256(bArr, bArr2));
    }

    public static byte[] computeHmacSha256(byte[] bArr, byte[] bArr2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new RuntimeException("HMAC computation failed", e);
        }
    }

    public static String getClientHwid() {
        RawHardwareComponents rawComponents = getRawComponents();
        return sha256Hex(rawComponents.cpuId + ":" + rawComponents.boardId + ":" + rawComponents.diskId + ":" + rawComponents.osId + ":" + rawComponents.macId);
    }

    private static String hexByte(int i) {
        int i2 = i & 255;
        int i3 = i2 >>> 4;
        int i4 = i2 & 15;
        return new String(new char[]{(char) (i3 < 10 ? 48 + i3 : 97 + (i3 - 10)), (char) (i4 < 10 ? 48 + i4 : 97 + (i4 - 10))});
    }
}
