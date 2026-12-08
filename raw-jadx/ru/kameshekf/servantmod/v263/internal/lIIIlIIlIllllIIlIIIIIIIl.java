package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIIIlIIlIllllIIlIIIIIIIl.class */
public final class lIIIlIIlIllllIIlIIIIIIIl {
    private static final String IIIIIIII = "servant_encrypted_pack";
    private static final String IIIIIIIl = "ru.kameshekf.servantmod.v121.internal.";

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static boolean f191IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static CompletableFuture<?> f192IIIIIIII = CompletableFuture.completedFuture(null);

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static Object f193IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static long f194IIIIIIII;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIIIlIIlIllllIIlIIIIIIIl$lllIIllIllllIllllIlIllII.class */
    interface lllIIllIllllIllllIlIllII {
        void call(Object[] objArr) throws Exception;
    }

    private lIIIlIIlIllllIIlIIIIIIIl() {
    }

    public static void IIIIIIII() {
        try {
            IIIIIIII(NativeEngine.s(12288), NativeEngine.s(12289), NativeEngine.s(12290), objArr -> {
                IIIIIIlI(objArr[0]);
            });
            IIIIIIII(NativeEngine.s(12291), NativeEngine.s(12292), NativeEngine.s(12291), objArr2 -> {
                IIIIIIll(objArr2[0]);
            });
        } catch (Throwable th) {
            System.err.println("[ServantMod] Legacy pack controller registration failed: " + String.valueOf(th));
        }
    }

    private static void IIIIIIII(String str, String str2, String str3, lllIIllIllllIllllIlIllII llliillillllillllilillii) throws Exception {
        Class<?> cls = Class.forName(str3);
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, (obj, method, objArr) -> {
            if (method.getDeclaringClass() == Object.class) {
                return IIIIIIII(obj, method, objArr);
            }
            try {
                llliillillllillllilillii.call(objArr);
                return null;
            } catch (Throwable th) {
                System.err.println("[ServantMod] Legacy pack callback failed: " + String.valueOf(th));
                return null;
            }
        });
        Class.forName(NativeEngine.s(12293)).getMethod(NativeEngine.s(12294), Object.class).invoke(Class.forName(str).getField(str2).get(null), objNewProxyInstance);
    }

    private static Object IIIIIIII(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        byte b = -1;
        switch (name.hashCode()) {
            case -1776922004:
                if (name.equals(NativeEngine.s(12297))) {
                    b = 2;
                }
                break;
            case -1295482945:
                if (name.equals(NativeEngine.s(12296))) {
                    b = 1;
                }
                break;
            case 147696667:
                if (name.equals(NativeEngine.s(12295))) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                return Integer.valueOf(System.identityHashCode(obj));
            case 1:
                return Boolean.valueOf(obj == objArr[0]);
            case 2:
                return NativeEngine.s(12298);
            default:
                throw new IllegalStateException("Unexpected Object method: " + method.getName());
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static boolean m210IIIIIIII() throws Exception {
        for (Method method : Class.forName(NativeEngine.s(12299)).getMethods()) {
            if (method.getName().equals(NativeEngine.s(12300)) && method.getParameterCount() == 0 && method.getReturnType() == Boolean.TYPE) {
                return ((Boolean) method.invoke(null, new Object[0])).booleanValue();
            }
        }
        throw new NoSuchMethodException(NativeEngine.s(12301));
    }

    private static boolean IIIIIIIl() throws Exception {
        for (Method method : Class.forName(NativeEngine.s(12302)).getMethods()) {
            if (method.getName().equals(NativeEngine.s(12300)) && method.getParameterCount() == 0 && method.getReturnType() == Boolean.TYPE) {
                return ((Boolean) method.invoke(null, new Object[0])).booleanValue();
            }
        }
        throw new NoSuchMethodException(NativeEngine.s(12303));
    }

    private static void IIIIIIII(boolean z) throws Exception {
        Class.forName(NativeEngine.s(12302)).getMethod(NativeEngine.s(12300), Boolean.TYPE).invoke(null, Boolean.valueOf(z));
    }

    private static boolean IIIIIIII(Object obj) throws Exception {
        return obj.getClass().getField(NativeEngine.s(12304)).get(obj) != null;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static Object m211IIIIIIII(Object obj) throws Exception {
        return obj.getClass().getMethod(NativeEngine.s(12305), new Class[0]).invoke(obj, new Object[0]);
    }

    private static void IIIIIIII(Object obj, boolean z) throws Exception {
        Object objM211IIIIIIII = m211IIIIIIII(obj);
        if (z) {
            objM211IIIIIIII.getClass().getMethod(NativeEngine.s(12306), new Class[0]).invoke(objM211IIIIIIII, new Object[0]);
        }
        Collection collection = (Collection) objM211IIIIIIII.getClass().getMethod(NativeEngine.s(12307), new Class[0]).invoke(objM211IIIIIIII, new Object[0]);
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        arrayList.remove(NativeEngine.s(12308));
        if (z) {
            arrayList.add(NativeEngine.s(12308));
        }
        objM211IIIIIIII.getClass().getMethod(NativeEngine.s(12309), Collection.class).invoke(objM211IIIIIIII, arrayList);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static CompletableFuture<?> m212IIIIIIII(Object obj) throws Exception {
        return (CompletableFuture) obj.getClass().getMethod(NativeEngine.s(12310), new Class[0]).invoke(obj, new Object[0]);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static void m213IIIIIIIl() throws Exception {
        for (Method method : Class.forName(NativeEngine.s(12311)).getMethods()) {
            if (method.getName().equals(NativeEngine.s(12300)) && method.getParameterCount() == 0 && method.getReturnType() == Void.TYPE) {
                method.invoke(null, new Object[0]);
                return;
            }
        }
        throw new NoSuchMethodException(NativeEngine.s(12312));
    }

    private static boolean IIIIIIlI() throws Exception {
        byte[] bArr = (byte[]) Class.forName(NativeEngine.s(12313)).getMethod(NativeEngine.s(12314), new Class[0]).invoke(null, new Object[0]);
        InputStream resourceAsStream = lIIIlIIlIllllIIlIIIIIIIl.class.getResourceAsStream(NativeEngine.s(12315));
        try {
            if (resourceAsStream == null) {
                throw new IllegalStateException(NativeEngine.s(12316));
            }
            byte[] allBytes = resourceAsStream.readAllBytes();
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            String hex = HexFormat.of().formatHex(MessageDigest.getInstance(NativeEngine.s(12317)).digest(allBytes));
            Path pathResolve = ((Path) Class.forName(NativeEngine.s(12318)).getMethod(NativeEngine.s(12320), new Class[0]).invoke(Class.forName(NativeEngine.s(12318)).getMethod(NativeEngine.s(12319), new Class[0]).invoke(null, new Object[0]), new Object[0])).resolve(NativeEngine.s(12321));
            Files.createDirectories(pathResolve, new FileAttribute[0]);
            Path pathResolve2 = pathResolve.resolve(hex + ".srp");
            if (!Files.exists(pathResolve2, new LinkOption[0]) || Files.size(pathResolve2) != allBytes.length) {
                Files.write(pathResolve2, allBytes, new OpenOption[0]);
            }
            return ((Boolean) Class.forName(NativeEngine.s(12311)).getMethod(NativeEngine.s(12300), File.class, byte[].class, String.class).invoke(null, pathResolve2.toFile(), bArr, hex)).booleanValue();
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

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static void m214IIIIIIII(Object obj) throws Exception {
        f191IIIIIIII = true;
        f194IIIIIIII = 0L;
        IIIIIIII(obj, false);
        m213IIIIIIIl();
        f192IIIIIIII = m212IIIIIIII(obj);
    }

    private static void IIIIIIIl(Object obj) throws Exception {
        if (f191IIIIIIII && f192IIIIIIII.isDone() && IIIIIIII(obj) && m210IIIIIIII() && !IIIIIIIl() && System.currentTimeMillis() >= f194IIIIIIII) {
            f194IIIIIIII = System.currentTimeMillis() + 2000;
            if (IIIIIIlI()) {
                IIIIIIII(obj, true);
                m212IIIIIIII(obj);
                f191IIIIIIII = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IIIIIIlI(Object obj) throws Exception {
        f193IIIIIIII = obj;
        if (IIIIIIII(obj)) {
            if (m210IIIIIIII()) {
                if (f191IIIIIIII) {
                    IIIIIIIl(obj);
                }
            } else {
                if (f191IIIIIIII) {
                    return;
                }
                m214IIIIIIII(obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IIIIIIll(Object obj) throws Exception {
        Class<?> cls = Class.forName(NativeEngine.s(12322));
        Class<?> cls2 = Class.forName(NativeEngine.s(12323));
        Class<?> cls3 = Class.forName(NativeEngine.s(12324));
        Method method = Class.forName(NativeEngine.s(12325)).getMethod(NativeEngine.s(12326), String.class);
        for (String str : new String[]{NativeEngine.s(12327), NativeEngine.s(12328), NativeEngine.s(12329)}) {
            Object objInvoke = method.invoke(null, str);
            for (String str2 : new String[]{NativeEngine.s(12330), NativeEngine.s(12331), NativeEngine.s(12332), NativeEngine.s(12333)}) {
                Object objInvoke2 = method.invoke(null, str2);
                cls2.getMethod(NativeEngine.s(12334), cls3).invoke(objInvoke2, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, (obj2, method2, objArr) -> {
                    if (method2.getDeclaringClass() == Object.class) {
                        return IIIIIIII(obj2, method2, objArr);
                    }
                    if (method2.getName().equals(NativeEngine.s(12347))) {
                        return Integer.valueOf(IIIIIIII(str2, objArr[0]));
                    }
                    throw new IllegalStateException("Unexpected command method: " + String.valueOf(method2));
                }));
                cls2.getMethod(NativeEngine.s(12335), cls2).invoke(objInvoke, objInvoke2);
            }
            obj.getClass().getMethod(NativeEngine.s(12294), cls).invoke(obj, objInvoke);
        }
    }

    private static int IIIIIIII(String str, Object obj) throws Exception {
        Object objInvoke = obj.getClass().getMethod(NativeEngine.s(12336), new Class[0]).invoke(obj, new Object[0]);
        if ((str.equals(NativeEngine.s(12330)) || str.equals(NativeEngine.s(12332))) && !(f193IIIIIIII != null && IIIIIIII(f193IIIIIIII) && m210IIIIIIII())) {
            IIIIIIII(objInvoke, NativeEngine.s(12337));
            return 0;
        }
        if (str.equals(NativeEngine.s(12331))) {
            IIIIIIII(true);
            IIIIIIII(objInvoke, NativeEngine.s(12338));
        }
        if (str.equals(NativeEngine.s(12330))) {
            IIIIIIII(false);
            f191IIIIIIII = true;
            IIIIIIIl(f193IIIIIIII);
            IIIIIIII(objInvoke, NativeEngine.s(12339));
        }
        if (str.equals(NativeEngine.s(12332))) {
            IIIIIIII(false);
            m214IIIIIIII(f193IIIIIIII);
            IIIIIIII(objInvoke, NativeEngine.s(12340));
        }
        if (!str.equals(NativeEngine.s(12333))) {
            return 1;
        }
        IIIIIIII(objInvoke, "§b[ServantMod] Ресурспак: " + (IIIIIIIl() ? NativeEngine.s(12341) : NativeEngine.s(12342)));
        return 1;
    }

    private static void IIIIIIII(Object obj, String str) throws Exception {
        Class<?> cls = Class.forName(NativeEngine.s(12343));
        Class.forName(NativeEngine.s(12345)).getMethod(NativeEngine.s(12346), cls).invoke(obj, cls.getMethod(NativeEngine.s(12344), String.class).invoke(null, str));
    }
}
