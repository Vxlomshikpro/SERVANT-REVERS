package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIlIlIlIlllIllIIlIIIll.class */
@Environment(EnvType.CLIENT)
public enum IlIIlIlIlIlllIllIIlIIIll {
    IIIIIIII((byte) 0),
    IIIIIIIl((byte) 1),
    IIIIIIlI((byte) 2),
    IIIIIIll((byte) 3),
    IIIIIlII((byte) 4),
    IIIIIlIl((byte) 5),
    IIIIIllI((byte) 6),
    IIIIIlll((byte) 7);


    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final byte f22IIIIIIII;

    IlIIlIlIlIlllIllIIlIIIll(byte b) {
        this.f22IIIIIIII = b;
    }

    public byte IIIIIIII() {
        return this.f22IIIIIIII;
    }

    public static IlIIlIlIlIlllIllIIlIIIll IIIIIIII(byte b) {
        for (IlIIlIlIlIlllIllIIlIIIll ilIIlIlIlIlllIllIIlIIIll : values()) {
            if (ilIIlIlIlIlllIllIIlIIIll.f22IIIIIIII == b) {
                return ilIIlIlIlIlllIllIIlIIIll;
            }
        }
        return IIIIIIII;
    }

    public static IlIIlIlIlIlllIllIIlIIIll IIIIIIII(String str) {
        if (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(8219)) || str.equalsIgnoreCase(NativeEngine.s(8218))) {
            return IIIIIIII;
        }
        String lowerCase = str.toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -1813573982:
                if (lowerCase.equals(NativeEngine.s(8297))) {
                    b = 22;
                }
                break;
            case -1303813531:
                if (lowerCase.equals(NativeEngine.s(8286))) {
                    b = 10;
                }
                break;
            case -1278831848:
                if (lowerCase.equals(NativeEngine.s(8291))) {
                    b = 15;
                }
                break;
            case -1253875436:
                if (lowerCase.equals(NativeEngine.s(8294))) {
                    b = 19;
                }
                break;
            case -1243181771:
                if (lowerCase.equals(NativeEngine.s(8241))) {
                    b = 3;
                }
                break;
            case -1081239615:
                if (lowerCase.equals(NativeEngine.s(8281))) {
                    b = 5;
                }
                break;
            case -930826704:
                if (lowerCase.equals(NativeEngine.s(8280))) {
                    b = 2;
                }
                break;
            case -903579360:
                if (lowerCase.equals(NativeEngine.s(8289))) {
                    b = 13;
                }
                break;
            case -862547864:
                if (lowerCase.equals(NativeEngine.s(8282))) {
                    b = 6;
                }
                break;
            case -814667500:
                if (lowerCase.equals(NativeEngine.s(8293))) {
                    b = 17;
                }
                break;
            case 98789:
                if (lowerCase.equals(NativeEngine.s(8298))) {
                    b = 23;
                }
                break;
            case 104075:
                if (lowerCase.equals(NativeEngine.s(8292))) {
                    b = 16;
                }
                break;
            case 3492685:
                if (lowerCase.equals(NativeEngine.s(8296))) {
                    b = 21;
                }
                break;
            case 3555938:
                if (lowerCase.equals(NativeEngine.s(8242))) {
                    b = 4;
                }
                break;
            case 3641992:
                if (lowerCase.equals(NativeEngine.s(8284))) {
                    b = 8;
                }
                break;
            case 3642105:
                if (lowerCase.equals(NativeEngine.s(8279))) {
                    b = 1;
                }
                break;
            case 92621016:
                if (lowerCase.equals(NativeEngine.s(8288))) {
                    b = 12;
                }
                break;
            case 93832698:
                if (lowerCase.equals(NativeEngine.s(8243))) {
                    b = 18;
                }
                break;
            case 97705668:
                if (lowerCase.equals(NativeEngine.s(8290))) {
                    b = 14;
                }
                break;
            case 108405406:
                if (lowerCase.equals(NativeEngine.s(8300))) {
                    b = 25;
                }
                break;
            case 109641799:
                if (lowerCase.equals(NativeEngine.s(8285))) {
                    b = 9;
                }
                break;
            case 200896764:
                if (lowerCase.equals(NativeEngine.s(8295))) {
                    b = 20;
                }
                break;
            case 300177886:
                if (lowerCase.equals(NativeEngine.s(8283))) {
                    b = 7;
                }
                break;
            case 1552953544:
                if (lowerCase.equals(NativeEngine.s(8299))) {
                    b = 24;
                }
                break;
            case 1830220955:
                if (lowerCase.equals(NativeEngine.s(8278))) {
                    b = 0;
                }
                break;
            case 2090322096:
                if (lowerCase.equals(NativeEngine.s(8287))) {
                    b = 11;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
                return IIIIIIIl;
            case 3:
            case 4:
            case 5:
                return IIIIIIlI;
            case 6:
            case 7:
            case 8:
            case 9:
                return IIIIIIll;
            case 10:
            case 11:
            case 12:
            case 13:
                return IIIIIlII;
            case 14:
            case 15:
            case 16:
            case 17:
                return IIIIIlIl;
            case 18:
            case 19:
            case 20:
            case 21:
                return IIIIIllI;
            case 22:
            case 23:
            case 24:
            case 25:
                return IIIIIlll;
            default:
                return IIIIIIII;
        }
    }
}
