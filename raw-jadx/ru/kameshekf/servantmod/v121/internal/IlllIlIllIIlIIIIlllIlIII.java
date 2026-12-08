package ru.kameshekf.servantmod.v121.internal;

import java.util.ArrayList;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlllIlIllIIlIIIIlllIlIII.class */
@Environment(EnvType.CLIENT)
public class IlllIlIllIIlIIIIlllIlIII {

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlllIlIllIIlIIIIlllIlIII$llllIlIllIlIlIlIlIIIllll.class */
    @Environment(EnvType.CLIENT)
    static class llllIlIllIlIlIlIlIIIllll {
        final class_2583 IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        final String f85IIIIIIII;

        llllIlIllIlIlIlIlIIIllll(class_2583 class_2583Var, String str) {
            this.IIIIIIII = class_2583Var;
            this.f85IIIIIIII = str;
        }
    }

    public static class_5481 IIIIIIII(class_5481 class_5481Var) {
        if (class_5481Var == null) {
            return null;
        }
        return class_5481Var instanceof llIlIllIIlIlIIIIIlllIIII ? class_5481Var : new llIlIllIIlIlIIIIIlllIIII(class_5481Var);
    }

    public static float IIIIIIII(String str) {
        return IIlIIlIIlIlIlIllllllIllI.m32IIIIIIII(str);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m76IIIIIIII(String str) {
        int iIndexOf;
        char cCharAt;
        char cCharAt2;
        if (str == null || str.length() < 3 || (iIndexOf = str.indexOf(60)) == -1 || iIndexOf >= str.length() - 2) {
            return false;
        }
        int length = str.length();
        for (int i = iIndexOf; i < length - 2; i++) {
            if (str.charAt(i) == '<') {
                char cCharAt3 = str.charAt(i + 1);
                if (cCharAt3 == 'b' || cCharAt3 == 'B') {
                    char cCharAt4 = str.charAt(i + 2);
                    if (cCharAt4 == '>' || cCharAt4 == ' ' || cCharAt4 == ':' || cCharAt4 == '=' || cCharAt4 == '/' || cCharAt4 == 'o' || cCharAt4 == 'O') {
                        return true;
                    }
                } else if (cCharAt3 == '/' && i + 3 < length && (((cCharAt = str.charAt(i + 2)) == 'b' || cCharAt == 'B') && ((cCharAt2 = str.charAt(i + 3)) == '>' || cCharAt2 == 'o' || cCharAt2 == 'O'))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m77IIIIIIII(String str) {
        return (str == null || !str.contains(NativeEngine.s(8473))) ? str : str.replaceAll(NativeEngine.s(8502), "");
    }

    public static class_5348 IIIIIIII(class_5348 class_5348Var) {
        if (class_5348Var == null) {
            return null;
        }
        String string = class_5348Var.getString();
        return (string == null || !string.contains(NativeEngine.s(8473))) ? class_5348Var : class_5348.method_29430(m77IIIIIIII(string));
    }

    public static class_2561 IIIIIIII(class_2561 class_2561Var) {
        class_2583 class_2583VarMethod_10975;
        if (class_2561Var == null) {
            return null;
        }
        if (!m76IIIIIIII(class_2561Var.getString())) {
            return class_2561Var;
        }
        ArrayList<llllIlIllIlIlIlIlIIIllll> arrayList = new ArrayList();
        class_2561Var.method_27658((class_2583Var, str) -> {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new llllIlIllIlIlIlIlIIIllll(class_2583Var, str));
            }
            return Optional.empty();
        }, class_2583.field_24360);
        class_5250 class_5250VarMethod_43473 = class_2561.method_43473();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        IIlIIlIIlIlIlIllllllIllI iIlIIlIIlIlIlIllllllIllIM31IIIIIIII = null;
        int[] iArr = {0};
        StringBuilder sb2 = new StringBuilder();
        class_2583 class_2583Var2 = null;
        for (llllIlIllIlIlIlIlIIIllll llllilillililililiiillll : arrayList) {
            for (int i = 0; i < llllilillililililiiillll.f85IIIIIIII.length(); i++) {
                char cCharAt = llllilillililililiiillll.f85IIIIIIII.charAt(i);
                if (z) {
                    sb.append(cCharAt);
                    if (cCharAt == '>') {
                        String lowerCase = sb.toString().toLowerCase();
                        if (lowerCase.equals(NativeEngine.s(8475)) || lowerCase.equals(NativeEngine.s(8503)) || lowerCase.equals(NativeEngine.s(8504)) || lowerCase.equals(NativeEngine.s(8505))) {
                            iIlIIlIIlIlIlIllllllIllIM31IIIIIIII = null;
                            iArr[0] = 0;
                        } else if (lowerCase.startsWith(NativeEngine.s(8477)) || lowerCase.startsWith(NativeEngine.s(8506)) || lowerCase.startsWith(NativeEngine.s(8507)) || lowerCase.startsWith(NativeEngine.s(8508)) || lowerCase.startsWith(NativeEngine.s(8509))) {
                            iIlIIlIIlIlIlIllllllIllIM31IIIIIIII = IIlIIlIIlIlIlIllllllIllI.m31IIIIIIII(sb.toString());
                            iArr[0] = 0;
                        } else {
                            for (int i2 = 0; i2 < sb.length(); i2++) {
                                sb2.append(sb.charAt(i2));
                            }
                        }
                        z = false;
                        sb.setLength(0);
                    }
                } else if (cCharAt == '<') {
                    z = true;
                    sb.setLength(0);
                    sb.append('<');
                } else {
                    if (iIlIIlIIlIlIlIllllllIllIM31IIIIIIII != null) {
                        class_2583 class_2583Var3 = llllilillililililiiillll.IIIIIIII;
                        int i3 = iArr[0];
                        iArr[0] = i3 + 1;
                        class_2583VarMethod_10975 = class_2583Var3.method_10975(iIlIIlIIlIlIlIllllllIllIM31IIIIIIII.IIIIIIII(i3));
                    } else {
                        class_2583VarMethod_10975 = llllilillililililiiillll.IIIIIIII;
                    }
                    if (class_2583Var2 == null) {
                        class_2583Var2 = class_2583VarMethod_10975;
                        sb2.append(cCharAt);
                    } else if (class_2583Var2.equals(class_2583VarMethod_10975)) {
                        sb2.append(cCharAt);
                    } else {
                        if (sb2.length() > 0) {
                            class_5250VarMethod_43473.method_10852(class_2561.method_43470(sb2.toString()).method_10862(class_2583Var2));
                            sb2.setLength(0);
                        }
                        class_2583Var2 = class_2583VarMethod_10975;
                        sb2.append(cCharAt);
                    }
                }
            }
        }
        if (z && sb.length() > 0) {
            sb2.append((CharSequence) sb);
        }
        if (sb2.length() > 0 && class_2583Var2 != null) {
            class_5250VarMethod_43473.method_10852(class_2561.method_43470(sb2.toString()).method_10862(class_2583Var2));
        }
        return class_5250VarMethod_43473;
    }
}
