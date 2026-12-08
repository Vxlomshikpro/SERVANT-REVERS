package ru.kameshekf.servantmod.client.security;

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
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientHWIDProvider.class */
public final class ClientHWIDProvider {
    private static volatile HWIDData cachedData = null;
    private static volatile RawHardwareComponents rawCached = null;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData.class */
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, HWIDData.class), HWIDData.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->cores:I", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, HWIDData.class), HWIDData.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->cores:I", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->signature:[B").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, HWIDData.class, Object.class), HWIDData.class, "masterHwid;cpuHash;boardHash;diskHash;osHash;macHash;cores;osName;osArch;signature", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->masterHwid:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->cpuHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->boardHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->diskHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->macHash:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->cores:I", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->osArch:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$HWIDData;->signature:[B").dynamicInvoker().invoke(this, o) /* invoke-custom */;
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

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents.class */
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
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, RawHardwareComponents.class), RawHardwareComponents.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->cores:I", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, RawHardwareComponents.class), RawHardwareComponents.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->cores:I", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, RawHardwareComponents.class, Object.class), RawHardwareComponents.class, "cpuId;boardId;diskId;osId;macId;cores;osName;osArch", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->cpuId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->boardId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->diskId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->macId:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->cores:I", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osName:Ljava/lang/String;", "FIELD:Lru/kameshekf/servantmod/client/security/ClientHWIDProvider$RawHardwareComponents;->osArch:Ljava/lang/String;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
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
        String cpuId;
        String boardId;
        String diskId;
        String osId;
        if (rawCached != null) {
            return rawCached;
        }
        synchronized (ClientHWIDProvider.class) {
            if (rawCached != null) {
                return rawCached;
            }
            NativeSecurityBridge.ensureLoaded();
            String os = System.getProperty("os.name", "unknown").toLowerCase(Locale.ROOT);
            int cores = Runtime.getRuntime().availableProcessors();
            String osName = System.getProperty("os.name", "unknown");
            String osArch = System.getProperty("os.arch", "unknown");
            String macId = getPrimaryMacAddress();
            if (os.contains("win")) {
                cpuId = getWindowsCpuId();
                boardId = getWindowsMotherboardId();
                diskId = getWindowsDiskId();
                osId = getWindowsMachineGuid();
            } else if (os.contains("mac")) {
                cpuId = getMacCpuId();
                boardId = getMacPlatformUuid();
                diskId = getMacDiskId();
                osId = boardId;
            } else {
                cpuId = getLinuxCpuId();
                boardId = getLinuxBoardId();
                diskId = getLinuxDiskId();
                osId = getLinuxMachineId();
            }
            if (cpuId == null || cpuId.trim().isEmpty()) {
                cpuId = "CPU-" + cores + "-" + System.getenv("PROCESSOR_IDENTIFIER") + "-" + osArch;
            }
            if (boardId == null || boardId.trim().isEmpty()) {
                boardId = "BOARD-" + System.getProperty("user.name") + "-" + System.getenv("COMPUTERNAME");
            }
            if (diskId == null || diskId.trim().isEmpty()) {
                diskId = "DISK-" + getFallbackDiskId();
            }
            if (osId == null || osId.trim().isEmpty()) {
                osId = "OS-" + System.getProperty("user.home") + "-" + System.getProperty("os.version");
            }
            if (macId == null || macId.trim().isEmpty()) {
                macId = "02:00:00:" + hexByte(cores) + ":" + hexByte(osArch.hashCode() >> 8) + ":" + hexByte(osName.hashCode());
            }
            rawCached = new RawHardwareComponents(cpuId.trim(), boardId.trim(), diskId.trim(), osId.trim(), macId.trim(), cores, osName, osArch);
            return rawCached;
        }
    }

    public static HWIDData generateHwidData(byte[] challengeNonce, long serverTime, byte[] key) {
        RawHardwareComponents raw = getRawComponents();
        String cpuHash = sha256Hex(raw.cpuId);
        String boardHash = sha256Hex(raw.boardId);
        String diskHash = sha256Hex(raw.diskId);
        String osHash = sha256Hex(raw.osId);
        String macHash = sha256Hex(raw.macId);
        String componentCombination = cpuHash + ":" + boardHash + ":" + diskHash + ":" + osHash + ":" + macHash;
        byte[] masterHwidBytes = computeNativeOrFallbackHmac(componentCombination.getBytes(StandardCharsets.UTF_8), key);
        String masterHwid = bytesToHex(masterHwidBytes);
        ByteArrayOutputStream sigBaos = new ByteArrayOutputStream();
        try {
            sigBaos.write(masterHwid.getBytes(StandardCharsets.UTF_8));
            sigBaos.write(challengeNonce);
            DataOutputStream dos = new DataOutputStream(sigBaos);
            dos.writeLong(serverTime);
            dos.flush();
        } catch (IOException e) {
        }
        byte[] signature = computeNativeOrFallbackHmac(sigBaos.toByteArray(), key);
        return new HWIDData(masterHwid, cpuHash, boardHash, diskHash, osHash, macHash, raw.cores, raw.osName, raw.osArch, signature);
    }

    private static byte[] computeNativeOrFallbackHmac(byte[] data, byte[] fallbackKey) {
        try {
            byte[] mac = NativeSecurityBridge.computeHmacNative(data);
            if (mac != null && mac.length == 32) {
                return mac;
            }
        } catch (Throwable th) {
        }
        return computeHmacSha256(data, fallbackKey != null ? fallbackKey : new byte[32]);
    }

    private static String getWindowsMachineGuid() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeGuid = NativeSecurityBridge.getNativeMachineGuid();
                if (nativeGuid != null && !nativeGuid.trim().isEmpty()) {
                    return nativeGuid.trim();
                }
            } catch (Throwable th) {
            }
        }
        return "GUID-" + System.getProperty("user.home", "") + "-" + System.getProperty("os.version", "");
    }

    private static String getWindowsCpuId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeCpu = NativeSecurityBridge.getNativeCpuId();
                if (nativeCpu != null && !nativeCpu.trim().isEmpty()) {
                    return nativeCpu.trim();
                }
            } catch (Throwable th) {
            }
        }
        String envIdent = System.getenv("PROCESSOR_IDENTIFIER");
        if (envIdent != null && !envIdent.isEmpty()) {
            return envIdent;
        }
        int cores = Runtime.getRuntime().availableProcessors();
        String arch = System.getProperty("os.arch", "x64");
        return "CPU-" + cores + "-" + arch;
    }

    private static String getWindowsMotherboardId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeBoard = NativeSecurityBridge.getNativeMotherboardId();
                if (nativeBoard != null && !nativeBoard.trim().isEmpty() && !nativeBoard.equalsIgnoreCase("none")) {
                    return nativeBoard.trim();
                }
            } catch (Throwable th) {
            }
        }
        String compName = System.getenv("COMPUTERNAME");
        String userName = System.getProperty("user.name", "unknown");
        return "BOARD-" + (compName != null ? compName : "PC") + "-" + userName;
    }

    private static String getWindowsDiskId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String nativeDisk = NativeSecurityBridge.getNativeDiskSerial();
                if (nativeDisk != null && !nativeDisk.trim().isEmpty()) {
                    return nativeDisk.trim();
                }
            } catch (Throwable th) {
            }
        }
        return getFallbackDiskId();
    }

    private static String getLinuxMachineId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            String nativeGuid = NativeSecurityBridge.getNativeMachineGuid();
            if (nativeGuid != null && !nativeGuid.trim().isEmpty()) {
                return nativeGuid.trim();
            }
        }
        try {
            Path p1 = Paths.get("/etc/machine-id", new String[0]);
            if (Files.exists(p1, new LinkOption[0])) {
                return Files.readString(p1).trim();
            }
            Path p2 = Paths.get("/var/lib/dbus/machine-id", new String[0]);
            if (Files.exists(p2, new LinkOption[0])) {
                return Files.readString(p2).trim();
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private static String getLinuxBoardId() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            String nativeBoard = NativeSecurityBridge.getNativeMotherboardId();
            if (nativeBoard != null && !nativeBoard.trim().isEmpty() && !nativeBoard.equalsIgnoreCase("none")) {
                return nativeBoard.trim();
            }
        }
        try {
            String[] dmiFiles = {"/sys/class/dmi/id/product_uuid", "/sys/class/dmi/id/board_serial", "/sys/class/dmi/id/board_vendor", "/sys/class/dmi/id/board_name", "/sys/class/dmi/id/product_name", "/sys/class/dmi/id/bios_version"};
            StringBuilder sb = new StringBuilder();
            for (String dmi : dmiFiles) {
                try {
                    Path p = Paths.get(dmi, new String[0]);
                    if (Files.exists(p, new LinkOption[0]) && Files.isReadable(p)) {
                        String val = Files.readString(p).trim();
                        if (!val.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append("-");
                            }
                            sb.append(val);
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
            String nativeCpu = NativeSecurityBridge.getNativeCpuId();
            if (nativeCpu != null && !nativeCpu.trim().isEmpty()) {
                return nativeCpu.trim();
            }
        }
        try {
            Path p = Paths.get("/proc/cpuinfo", new String[0]);
            if (Files.exists(p, new LinkOption[0])) {
                for (String line : Files.readAllLines(p)) {
                    if (line.startsWith("model name") || line.startsWith("Serial") || line.startsWith("Hardware")) {
                        return line.trim();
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
            String nativeDisk = NativeSecurityBridge.getNativeDiskSerial();
            if (nativeDisk != null && !nativeDisk.trim().isEmpty()) {
                return nativeDisk.trim();
            }
        }
        try {
            Path p = Paths.get("/etc/fstab", new String[0]);
            if (Files.exists(p, new LinkOption[0])) {
                for (String line : Files.readAllLines(p)) {
                    String trimmed = line.trim();
                    if (!trimmed.startsWith("#") && trimmed.contains("UUID=")) {
                        int idx = trimmed.indexOf("UUID=");
                        return trimmed.substring(idx + 5).split("\\s+")[0].replace("\"", "").replace("'", "").trim();
                    }
                }
            }
            Path byUuid = Paths.get("/dev/disk/by-uuid", new String[0]);
            if (Files.isDirectory(byUuid, new LinkOption[0])) {
                Stream<Path> stream = Files.list(byUuid);
                try {
                    Optional<String> first = stream.map(path -> {
                        return path.getFileName().toString();
                    }).sorted().findFirst();
                    if (first.isPresent()) {
                        String str = first.get();
                        if (stream != null) {
                            stream.close();
                        }
                        return str;
                    }
                    if (stream != null) {
                        stream.close();
                    }
                } catch (Throwable th) {
                    if (stream != null) {
                        try {
                            stream.close();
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
            Process process = new ProcessBuilder("ioreg", "-rd1", "-c", "IOPlatformExpertDevice").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            while (true) {
                try {
                    String line = reader.readLine();
                    if (line != null) {
                        if (line.contains("IOPlatformUUID")) {
                            String[] parts = line.split("=");
                            if (parts.length > 1) {
                                String strTrim = parts[1].replace("\"", "").trim();
                                reader.close();
                                return strTrim;
                            }
                        }
                    } else {
                        reader.close();
                        return null;
                    }
                } catch (Throwable th) {
                    try {
                        reader.close();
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
            Process process = new ProcessBuilder("sysctl", "-n", "machdep.cpu.brand_string").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            try {
                String out = reader.readLine();
                if (out == null || out.isEmpty()) {
                    reader.close();
                    return null;
                }
                String strTrim = out.trim();
                reader.close();
                return strTrim;
            } catch (Throwable th) {
                try {
                    reader.close();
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
            Process process = new ProcessBuilder("diskutil", "info", "/").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            do {
                try {
                    line = reader.readLine();
                    if (line == null) {
                        reader.close();
                        return null;
                    }
                } catch (Throwable th) {
                    try {
                        reader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                return null;
            } while (!line.contains("Volume UUID:"));
            String strTrim = line.replace("Volume UUID:", "").trim();
            reader.close();
            return strTrim;
        } catch (Throwable th3) {
            return null;
        }
    }

    private static String getPrimaryMacAddress() {
        byte[] mac;
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            if (interfaces == null) {
                return null;
            }
            while (interfaces.hasMoreElements()) {
                NetworkInterface ni = interfaces.nextElement();
                if (!ni.isLoopback() && !ni.isVirtual() && ni.isUp() && (mac = ni.getHardwareAddress()) != null && mac.length != 0) {
                    boolean allZero = true;
                    for (byte b : mac) {
                        if (b != 0) {
                            allZero = false;
                            break;
                        }
                    }
                    if (!allZero) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < mac.length; i++) {
                            sb.append(hexByte(mac[i]));
                            if (i < mac.length - 1) {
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
            File root = new File(".");
            long totalSpace = root.getTotalSpace();
            return String.valueOf(totalSpace);
        } catch (Throwable th) {
            return "0";
        }
    }

    public static String sha256Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(digest);
        } catch (Exception e) {
            throw new RuntimeException("SHA-256 computation failed", e);
        }
    }

    public static String hmacSha256Hex(byte[] data, byte[] key) {
        return bytesToHex(computeHmacSha256(data, key));
    }

    public static byte[] computeHmacSha256(byte[] data, byte[] key) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key, "HmacSHA256"));
            return mac.doFinal(data);
        } catch (Exception e) {
            throw new RuntimeException("HMAC computation failed", e);
        }
    }

    public static String getClientHwid() {
        RawHardwareComponents raw = getRawComponents();
        return sha256Hex(raw.cpuId + ":" + raw.boardId + ":" + raw.diskId + ":" + raw.osId + ":" + raw.macId);
    }

    private static String hexByte(int b) {
        int v = b & 255;
        int hi = v >>> 4;
        int lo = v & 15;
        char c1 = (char) (hi < 10 ? 48 + hi : 97 + (hi - 10));
        char c2 = (char) (lo < 10 ? 48 + lo : 97 + (lo - 10));
        return new String(new char[]{c1, c2});
    }

    public static String bytesToHex(byte[] bytes) {
        int i;
        int i2;
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 255;
            int hi = v >>> 4;
            int lo = v & 15;
            hexChars[j * 2] = (char) (hi < 10 ? 48 + hi : 97 + (hi - 10));
            int i3 = (j * 2) + 1;
            if (lo < 10) {
                i = 48;
                i2 = lo;
            } else {
                i = 97;
                i2 = lo - 10;
            }
            hexChars[i3] = (char) (i + i2);
        }
        return new String(hexChars);
    }
}
