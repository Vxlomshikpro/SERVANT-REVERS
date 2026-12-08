package ru.kameshekf.servantmod.v263.compat;

import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/compat/LegacyPackController.class */
public final class LegacyPackController {
    private static final String ID = "servant_encrypted_pack";
    private static final String LEGACY = "ru.kameshekf.servantmod.v121.internal.";
    private static boolean suspended;
    private static CompletableFuture<?> pending = CompletableFuture.completedFuture(null);
    private static Object client;
    private static long nextMountAttempt;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/compat/LegacyPackController$Callback.class */
    private interface Callback {
        void call(Object[] objArr) throws Exception;
    }

    private LegacyPackController() {
    }

    public static void register() {
        try {
            registerEvent("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents", "END_CLIENT_TICK", "net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents$EndTick", objArr -> {
                tick(objArr[0]);
            });
            registerEvent("net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback", "EVENT", "net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback", objArr2 -> {
                commands(objArr2[0]);
            });
        } catch (Throwable th) {
            System.err.println("[ServantMod] Legacy pack controller registration failed: " + String.valueOf(th));
        }
    }

    private static void registerEvent(String str, String str2, String str3, Callback callback) throws Exception {
        Class<?> cls = Class.forName(str3);
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, (obj, method, objArr) -> {
            if (method.getDeclaringClass() == Object.class) {
                return objectMethod(obj, method, objArr);
            }
            try {
                callback.call(objArr);
                return null;
            } catch (Throwable th) {
                System.err.println("[ServantMod] Legacy pack callback failed: " + String.valueOf(th));
                return null;
            }
        });
        Class.forName("net.fabricmc.fabric.api.event.Event").getMethod("register", Object.class).invoke(Class.forName(str).getField(str2).get(null), objNewProxyInstance);
    }

    private static Object objectMethod(Object obj, Method method, Object[] objArr) {
        switch (method.getName()) {
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(obj));
            case "equals":
                return Boolean.valueOf(obj == objArr[0]);
            case "toString":
                return "ServantLegacyCallback";
            default:
                throw new IllegalStateException("Unexpected Object method: " + method.getName());
        }
    }

    private static boolean allowed() throws Exception {
        for (Method method : Class.forName("ru.kameshekf.servantmod.v121.internal.SecurityReceiver").getMethods()) {
            if (method.getName().equals("IIIIIIII") && method.getParameterCount() == 0 && method.getReturnType() == Boolean.TYPE) {
                return ((Boolean) method.invoke(null, new Object[0])).booleanValue();
            }
        }
        throw new NoSuchMethodException("server guard");
    }

    private static boolean disabled() throws Exception {
        for (Method method : Class.forName("ru.kameshekf.servantmod.v121.internal.HWIDCollector").getMethods()) {
            if (method.getName().equals("IIIIIIII") && method.getParameterCount() == 0 && method.getReturnType() == Boolean.TYPE) {
                return ((Boolean) method.invoke(null, new Object[0])).booleanValue();
            }
        }
        throw new NoSuchMethodException("pack disabled state");
    }

    private static void setDisabled(boolean z) throws Exception {
        Class.forName("ru.kameshekf.servantmod.v121.internal.HWIDCollector").getMethod("IIIIIIII", Boolean.TYPE).invoke(null, Boolean.valueOf(z));
    }

    private static boolean inWorld(Object obj) throws Exception {
        return obj.getClass().getField("field_1724").get(obj) != null;
    }

    private static Object repository(Object obj) throws Exception {
        return obj.getClass().getMethod("method_1520", new Class[0]).invoke(obj, new Object[0]);
    }

    private static void select(Object obj, boolean z) throws Exception {
        Object objRepository = repository(obj);
        if (z) {
            objRepository.getClass().getMethod("method_14445", new Class[0]).invoke(objRepository, new Object[0]);
        }
        Collection collection = (Collection) objRepository.getClass().getMethod("method_29210", new Class[0]).invoke(objRepository, new Object[0]);
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        arrayList.remove(ID);
        if (z) {
            arrayList.add(ID);
        }
        objRepository.getClass().getMethod("method_14447", Collection.class).invoke(objRepository, arrayList);
    }

    private static CompletableFuture<?> reload(Object obj) throws Exception {
        return (CompletableFuture) obj.getClass().getMethod("method_1521", new Class[0]).invoke(obj, new Object[0]);
    }

    private static void close() throws Exception {
        for (Method method : Class.forName("ru.kameshekf.servantmod.v121.internal.PayloadBuilder").getMethods()) {
            if (method.getName().equals("IIIIIIII") && method.getParameterCount() == 0 && method.getReturnType() == Void.TYPE) {
                method.invoke(null, new Object[0]);
                return;
            }
        }
        throw new NoSuchMethodException("close pack");
    }

    private static boolean mount() throws Exception {
        byte[] bArr = (byte[]) Class.forName("ru.kameshekf.servantmod.client.engine.NativeEngine").getMethod("deriveMasterKeyNative", new Class[0]).invoke(null, new Object[0]);
        InputStream resourceAsStream = LegacyPackController.class.getResourceAsStream("/assets/servantmod/pack.srp");
        try {
            if (resourceAsStream == null) {
                throw new IllegalStateException("embedded pack missing");
            }
            byte[] allBytes = resourceAsStream.readAllBytes();
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            String hex = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(allBytes));
            Path pathResolve = ((Path) Class.forName("net.fabricmc.loader.api.FabricLoader").getMethod("getGameDir", new Class[0]).invoke(Class.forName("net.fabricmc.loader.api.FabricLoader").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0])).resolve("servant_cache");
            Files.createDirectories(pathResolve, new FileAttribute[0]);
            Path pathResolve2 = pathResolve.resolve(hex + ".srp");
            if (!Files.exists(pathResolve2, new LinkOption[0]) || Files.size(pathResolve2) != allBytes.length) {
                Files.write(pathResolve2, allBytes, new OpenOption[0]);
            }
            return ((Boolean) Class.forName("ru.kameshekf.servantmod.v121.internal.PayloadBuilder").getMethod("IIIIIIII", File.class, byte[].class, String.class).invoke(null, pathResolve2.toFile(), bArr, hex)).booleanValue();
        } catch (Throwable th) {
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static void suspend(Object obj) throws Exception {
        suspended = true;
        nextMountAttempt = 0L;
        select(obj, false);
        close();
        pending = reload(obj);
    }

    private static void restore(Object obj) throws Exception {
        if (suspended && pending.isDone() && inWorld(obj) && allowed() && !disabled() && System.currentTimeMillis() >= nextMountAttempt) {
            nextMountAttempt = System.currentTimeMillis() + 2000;
            if (mount()) {
                select(obj, true);
                reload(obj);
                suspended = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tick(Object obj) throws Exception {
        client = obj;
        if (inWorld(obj)) {
            if (!allowed()) {
                if (!suspended) {
                    suspend(obj);
                }
            } else if (suspended) {
                restore(obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commands(Object obj) throws Exception {
        Class<?> cls = Class.forName("com.mojang.brigadier.builder.LiteralArgumentBuilder");
        Class<?> cls2 = Class.forName("com.mojang.brigadier.builder.ArgumentBuilder");
        Class<?> cls3 = Class.forName("com.mojang.brigadier.Command");
        Method method = Class.forName("net.fabricmc.fabric.api.client.command.v2.ClientCommandManager").getMethod("literal", String.class);
        for (String str : new String[]{"servantpack", "servantrp", "spack"}) {
            Object objInvoke = method.invoke(null, str);
            for (String str2 : new String[]{"on", "off", "refresh", "status"}) {
                Object objInvoke2 = method.invoke(null, str2);
                cls2.getMethod("executes", cls3).invoke(objInvoke2, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, (obj2, method2, objArr) -> {
                    if (method2.getDeclaringClass() == Object.class) {
                        return objectMethod(obj2, method2, objArr);
                    }
                    if (method2.getName().equals("run")) {
                        return Integer.valueOf(runCommand(str2, objArr[0]));
                    }
                    throw new IllegalStateException("Unexpected command method: " + String.valueOf(method2));
                }));
                cls2.getMethod("then", cls2).invoke(objInvoke, objInvoke2);
            }
            obj.getClass().getMethod("register", cls).invoke(obj, objInvoke);
        }
    }

    private static int runCommand(String str, Object obj) throws Exception {
        Object objInvoke = obj.getClass().getMethod("getSource", new Class[0]).invoke(obj, new Object[0]);
        if ((str.equals("on") || str.equals("refresh")) && (client == null || !inWorld(client) || !allowed())) {
            feedback(objInvoke, "§c[ServantMod] Команда доступна только на серверах Servant.");
            return 0;
        }
        if (str.equals("off")) {
            setDisabled(true);
            feedback(objInvoke, "§c[ServantMod] Ресурспак отключен.");
        }
        if (str.equals("on")) {
            setDisabled(false);
            suspended = true;
            restore(client);
            feedback(objInvoke, "§a[ServantMod] Ресурспак включается.");
        }
        if (str.equals("refresh")) {
            setDisabled(false);
            suspend(client);
            feedback(objInvoke, "§a[ServantMod] Ресурспак перезагружается.");
        }
        if (str.equals("status")) {
            feedback(objInvoke, "§b[ServantMod] Ресурспак: " + (disabled() ? "§cотключен" : "§aвключен"));
            return 1;
        }
        return 1;
    }

    private static void feedback(Object obj, String str) throws Exception {
        Class<?> cls = Class.forName("net.minecraft.class_2561");
        Class.forName("net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource").getMethod("sendFeedback", cls).invoke(obj, cls.getMethod("method_43470", String.class).invoke(null, str));
    }
}
