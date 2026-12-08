package ru.kameshekf.servantmod.compat;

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
import java.util.List;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/compat/LegacyPackController.class */
public final class LegacyPackController {
    private static final String ID = "servant_encrypted_pack";
    private static final String LEGACY = "ru.kameshekf.servantmod.v121.internal.";
    private static boolean suspended;
    private static CompletableFuture<?> pending = CompletableFuture.completedFuture(null);
    private static Object client;
    private static long nextMountAttempt;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/compat/LegacyPackController$Callback.class */
    private interface Callback {
        void call(Object[] objArr) throws Exception;
    }

    private LegacyPackController() {
    }

    public static void register() {
        try {
            registerEvent("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents", "END_CLIENT_TICK", "net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents$EndTick", args -> {
                tick(args[0]);
            });
            registerEvent("net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback", "EVENT", "net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback", args2 -> {
                commands(args2[0]);
            });
        } catch (Throwable e) {
            System.err.println("[ServantMod] Legacy pack controller registration failed: " + String.valueOf(e));
        }
    }

    private static void registerEvent(String owner, String field, String iface, Callback callback) throws Exception {
        Class<?> type = Class.forName(iface);
        Object proxy = Proxy.newProxyInstance(type.getClassLoader(), new Class[]{type}, (p, m, args) -> {
            if (m.getDeclaringClass() == Object.class) {
                return objectMethod(p, m, args);
            }
            try {
                callback.call(args);
                return null;
            } catch (Throwable e) {
                System.err.println("[ServantMod] Legacy pack callback failed: " + String.valueOf(e));
                return null;
            }
        });
        Object event = Class.forName(owner).getField(field).get(null);
        Class.forName("net.fabricmc.fabric.api.event.Event").getMethod("register", Object.class).invoke(event, proxy);
    }

    private static Object objectMethod(Object proxy, Method method, Object[] args) {
        switch (method.getName()) {
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(proxy));
            case "equals":
                return Boolean.valueOf(proxy == args[0]);
            case "toString":
                return "ServantLegacyCallback";
            default:
                throw new IllegalStateException("Unexpected Object method: " + method.getName());
        }
    }

    private static boolean allowed() throws Exception {
        for (Method m : Class.forName("ru.kameshekf.servantmod.v121.internal.SecurityReceiver").getMethods()) {
            if (m.getName().equals("IIIIIIII") && m.getParameterCount() == 0 && m.getReturnType() == Boolean.TYPE) {
                return ((Boolean) m.invoke(null, new Object[0])).booleanValue();
            }
        }
        throw new NoSuchMethodException("server guard");
    }

    private static boolean disabled() throws Exception {
        for (Method m : Class.forName("ru.kameshekf.servantmod.v121.internal.HWIDCollector").getMethods()) {
            if (m.getName().equals("IIIIIIII") && m.getParameterCount() == 0 && m.getReturnType() == Boolean.TYPE) {
                return ((Boolean) m.invoke(null, new Object[0])).booleanValue();
            }
        }
        throw new NoSuchMethodException("pack disabled state");
    }

    private static void setDisabled(boolean value) throws Exception {
        Class.forName("ru.kameshekf.servantmod.v121.internal.HWIDCollector").getMethod("IIIIIIII", Boolean.TYPE).invoke(null, Boolean.valueOf(value));
    }

    private static boolean inWorld(Object mc) throws Exception {
        return mc.getClass().getField("field_1724").get(mc) != null;
    }

    private static Object repository(Object mc) throws Exception {
        return mc.getClass().getMethod("method_1520", new Class[0]).invoke(mc, new Object[0]);
    }

    private static void select(Object mc, boolean enabled) throws Exception {
        Object repo = repository(mc);
        if (enabled) {
            repo.getClass().getMethod("method_14445", new Class[0]).invoke(repo, new Object[0]);
        }
        Collection<?> ids = (Collection) repo.getClass().getMethod("method_29210", new Class[0]).invoke(repo, new Object[0]);
        List<String> list = new ArrayList<>();
        for (Object id : ids) {
            list.add(id.toString());
        }
        list.remove(ID);
        if (enabled) {
            list.add(ID);
        }
        repo.getClass().getMethod("method_14447", Collection.class).invoke(repo, list);
    }

    private static CompletableFuture<?> reload(Object mc) throws Exception {
        return (CompletableFuture) mc.getClass().getMethod("method_1521", new Class[0]).invoke(mc, new Object[0]);
    }

    private static void close() throws Exception {
        for (Method m : Class.forName("ru.kameshekf.servantmod.v121.internal.PayloadBuilder").getMethods()) {
            if (m.getName().equals("IIIIIIII") && m.getParameterCount() == 0 && m.getReturnType() == Void.TYPE) {
                m.invoke(null, new Object[0]);
                return;
            }
        }
        throw new NoSuchMethodException("close pack");
    }

    private static boolean mount() throws Exception {
        Class<?> engine = Class.forName("ru.kameshekf.servantmod.client.engine.NativeEngine");
        byte[] key = (byte[]) engine.getMethod("deriveMasterKeyNative", new Class[0]).invoke(null, new Object[0]);
        InputStream in = LegacyPackController.class.getResourceAsStream("/assets/servantmod/pack.srp");
        try {
            if (in == null) {
                throw new IllegalStateException("embedded pack missing");
            }
            byte[] data = in.readAllBytes();
            if (in != null) {
                in.close();
            }
            String hash = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data));
            Object loader = Class.forName("net.fabricmc.loader.api.FabricLoader").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Path dir = ((Path) Class.forName("net.fabricmc.loader.api.FabricLoader").getMethod("getGameDir", new Class[0]).invoke(loader, new Object[0])).resolve("servant_cache");
            Files.createDirectories(dir, new FileAttribute[0]);
            Path file = dir.resolve(hash + ".srp");
            if (!Files.exists(file, new LinkOption[0]) || Files.size(file) != data.length) {
                Files.write(file, data, new OpenOption[0]);
            }
            return ((Boolean) Class.forName("ru.kameshekf.servantmod.v121.internal.PayloadBuilder").getMethod("IIIIIIII", File.class, byte[].class, String.class).invoke(null, file.toFile(), key, hash)).booleanValue();
        } catch (Throwable th) {
            if (in != null) {
                try {
                    in.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static void suspend(Object mc) throws Exception {
        suspended = true;
        nextMountAttempt = 0L;
        select(mc, false);
        close();
        pending = reload(mc);
    }

    private static void restore(Object mc) throws Exception {
        if (suspended && pending.isDone() && inWorld(mc) && allowed() && !disabled() && System.currentTimeMillis() >= nextMountAttempt) {
            nextMountAttempt = System.currentTimeMillis() + 2000;
            if (mount()) {
                select(mc, true);
                reload(mc);
                suspended = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tick(Object mc) throws Exception {
        client = mc;
        if (inWorld(mc)) {
            if (!allowed()) {
                if (!suspended) {
                    suspend(mc);
                }
            } else if (suspended) {
                restore(mc);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commands(Object dispatcher) throws Exception {
        Class<?> builder = Class.forName("com.mojang.brigadier.builder.LiteralArgumentBuilder");
        Class<?> argument = Class.forName("com.mojang.brigadier.builder.ArgumentBuilder");
        Class<?> command = Class.forName("com.mojang.brigadier.Command");
        Method literal = Class.forName("net.fabricmc.fabric.api.client.command.v2.ClientCommandManager").getMethod("literal", String.class);
        for (String name : new String[]{"servantpack", "servantrp", "spack"}) {
            Object root = literal.invoke(null, name);
            for (String action : new String[]{"on", "off", "refresh", "status"}) {
                Object child = literal.invoke(null, action);
                Object run = Proxy.newProxyInstance(command.getClassLoader(), new Class[]{command}, (p, m, a) -> {
                    if (m.getDeclaringClass() == Object.class) {
                        return objectMethod(p, m, a);
                    }
                    if (m.getName().equals("run")) {
                        return Integer.valueOf(runCommand(action, a[0]));
                    }
                    throw new IllegalStateException("Unexpected command method: " + String.valueOf(m));
                });
                argument.getMethod("executes", command).invoke(child, run);
                argument.getMethod("then", argument).invoke(root, child);
            }
            dispatcher.getClass().getMethod("register", builder).invoke(dispatcher, root);
        }
    }

    private static int runCommand(String action, Object context) throws Exception {
        Object source = context.getClass().getMethod("getSource", new Class[0]).invoke(context, new Object[0]);
        if ((action.equals("on") || action.equals("refresh")) && (client == null || !inWorld(client) || !allowed())) {
            feedback(source, "§c[ServantMod] Команда доступна только на серверах Servant.");
            return 0;
        }
        if (action.equals("off")) {
            setDisabled(true);
            feedback(source, "§c[ServantMod] Ресурспак отключен.");
        }
        if (action.equals("on")) {
            setDisabled(false);
            suspended = true;
            restore(client);
            feedback(source, "§a[ServantMod] Ресурспак включается.");
        }
        if (action.equals("refresh")) {
            setDisabled(false);
            suspend(client);
            feedback(source, "§a[ServantMod] Ресурспак перезагружается.");
        }
        if (action.equals("status")) {
            feedback(source, "§b[ServantMod] Ресурспак: " + (disabled() ? "§cотключен" : "§aвключен"));
            return 1;
        }
        return 1;
    }

    private static void feedback(Object source, String message) throws Exception {
        Class<?> text = Class.forName("net.minecraft.class_2561");
        Object component = text.getMethod("method_43470", String.class).invoke(null, message);
        Class.forName("net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource").getMethod("sendFeedback", text).invoke(source, component);
    }
}
