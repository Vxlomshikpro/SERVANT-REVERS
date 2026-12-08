package ru.kameshekf.servantmod.v263.internal;

import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llIlIllIIIlllIIIIllIllIl.class */
public enum llIlIllIIIlllIIIIllIllIl {
    IIIIIIII((byte) 0),
    IIIIIIIl((byte) 1),
    IIIIIIlI((byte) 2);


    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final byte f247IIIIIIII;

    llIlIllIIIlllIIIIllIllIl(byte b) {
        this.f247IIIIIIII = b;
    }

    public byte IIIIIIII() {
        return this.f247IIIIIIII;
    }

    public static llIlIllIIIlllIIIIllIllIl IIIIIIII(byte b) {
        for (llIlIllIIIlllIIIIllIllIl llililliiillliiiillillil : values()) {
            if (llililliiillliiiillillil.f247IIIIIIII == b) {
                return llililliiillliiiillillil;
            }
        }
        return IIIIIIII;
    }

    public static llIlIllIIIlllIIIIllIllIl IIIIIIII(String str) {
        if (str == null) {
            return IIIIIIII;
        }
        String lowerCase = str.toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -1349088399:
                if (lowerCase.equals(NativeEngine.s(12523))) {
                    b = 3;
                }
                break;
            case 49:
                if (lowerCase.equals(NativeEngine.s(12521))) {
                    b = 1;
                }
                break;
            case 50:
                if (lowerCase.equals(NativeEngine.s(12525))) {
                    b = 5;
                }
                break;
            case 111188:
                if (lowerCase.equals(NativeEngine.s(12524))) {
                    b = 4;
                }
                break;
            case 3154575:
                if (lowerCase.equals(NativeEngine.s(12520))) {
                    b = 0;
                }
                break;
            case 97445748:
                if (lowerCase.equals(NativeEngine.s(12522))) {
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
