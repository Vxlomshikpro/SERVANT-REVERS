package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IllIllIlIlIllIlIIlIllIIl.class */
@Environment(EnvType.CLIENT)
public enum IllIllIlIlIllIlIIlIllIIl {
    IIIIIIII((byte) 0),
    IIIIIIIl((byte) 1),
    IIIIIIlI((byte) 2);


    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final byte f83IIIIIIII;

    IllIllIlIlIllIlIIlIllIIl(byte b) {
        this.f83IIIIIIII = b;
    }

    public byte IIIIIIII() {
        return this.f83IIIIIIII;
    }

    public static IllIllIlIlIllIlIIlIllIIl IIIIIIII(byte b) {
        for (IllIllIlIlIllIlIIlIllIIl illIllIlIlIllIlIIlIllIIl : values()) {
            if (illIllIlIlIllIlIIlIllIIl.f83IIIIIIII == b) {
                return illIllIlIlIllIlIIlIllIIl;
            }
        }
        return IIIIIIII;
    }

    public static IllIllIlIlIllIlIIlIllIIl IIIIIIII(String str) {
        if (str == null) {
            return IIIIIIII;
        }
        String lowerCase = str.toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -1349088399:
                if (lowerCase.equals(NativeEngine.s(8346))) {
                    b = 3;
                }
                break;
            case 49:
                if (lowerCase.equals(NativeEngine.s(8344))) {
                    b = 1;
                }
                break;
            case 50:
                if (lowerCase.equals(NativeEngine.s(8348))) {
                    b = 5;
                }
                break;
            case 111188:
                if (lowerCase.equals(NativeEngine.s(8347))) {
                    b = 4;
                }
                break;
            case 3154575:
                if (lowerCase.equals(NativeEngine.s(8343))) {
                    b = 0;
                }
                break;
            case 97445748:
                if (lowerCase.equals(NativeEngine.s(8345))) {
                    b = 2;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return IIIIIIIl;
            case 2:
            case 3:
            case 4:
            case 5:
                return IIIIIIlI;
            default:
                return IIIIIIII;
        }
    }
}
