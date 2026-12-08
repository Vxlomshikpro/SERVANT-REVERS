package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIlIIlIIlIlIlIllllllIllI.class */
@Environment(EnvType.CLIENT)
public class IIlIIlIIlIlIlIllllllIllI {
    public final float IIIIIIII;
    public final float IIIIIIIl;
    public final float IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    public final String f19IIIIIIII;

    public IIlIIlIIlIlIlIllllllIllI(float f, float f2, float f3, String str) {
        this.IIIIIIII = f > 0.0f ? f : 3.5f;
        this.IIIIIIIl = f2 > 0.0f ? f2 : 3.0f;
        this.IIIIIIlI = f3 != 0.0f ? f3 : 0.35f;
        this.f19IIIIIIII = IIIIIIII(str);
    }

    public static IIlIIlIIlIlIlIllllllIllI IIIIIIII() {
        return new IIlIIlIIlIlIlIllllllIllI(3.5f, 3.0f, 0.35f, NativeEngine.s(8478));
    }

    public static String IIIIIIII(String str) {
        if (str == null) {
            return NativeEngine.s(8478);
        }
        String lowerCase = str.trim().toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case 106:
                if (lowerCase.equals(NativeEngine.s(8480))) {
                    b = 2;
                }
                break;
            case 115:
                if (lowerCase.equals(NativeEngine.s(8481))) {
                    b = 4;
                }
                break;
            case 119:
                if (lowerCase.equals(NativeEngine.s(8479))) {
                    b = 0;
                }
                break;
            case 96673:
                if (lowerCase.equals(NativeEngine.s(8195))) {
                    b = 8;
                }
                break;
            case 113880:
                if (lowerCase.equals(NativeEngine.s(8482))) {
                    b = 5;
                }
                break;
            case 3273774:
                if (lowerCase.equals(NativeEngine.s(8478))) {
                    b = 3;
                }
                break;
            case 3530381:
                if (lowerCase.equals(NativeEngine.s(8483))) {
                    b = 6;
                }
                break;
            case 3545755:
                if (lowerCase.equals(NativeEngine.s(8484))) {
                    b = 7;
                }
                break;
            case 3642105:
                if (lowerCase.equals(NativeEngine.s(8279))) {
                    b = 1;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return NativeEngine.s(8279);
            case 2:
            case 3:
                return NativeEngine.s(8478);
            case 4:
            case 5:
            case 6:
                return NativeEngine.s(8483);
            case 7:
            case 8:
                return NativeEngine.s(8484);
            default:
                return lowerCase;
        }
    }

    public String IIIIIIII(int i) {
        return "servant_bounce:" + this.IIIIIIII + ";" + this.IIIIIIIl + ";" + this.IIIIIIlI + ";" + this.f19IIIIIIII + ";" + i;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static IIlIIlIIlIlIlIllllllIllI m31IIIIIIII(String str) {
        if (str == null || str.trim().isEmpty()) {
            return IIIIIIII();
        }
        String strTrim = str.trim();
        if (strTrim.startsWith(NativeEngine.s(8473))) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.endsWith(NativeEngine.s(8485))) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String strTrim2 = strTrim.trim();
        if (strTrim2.toLowerCase().startsWith(NativeEngine.s(8486))) {
            strTrim2 = strTrim2.substring(6).trim();
            if (strTrim2.startsWith(NativeEngine.s(8271)) || strTrim2.startsWith(NativeEngine.s(8437))) {
                strTrim2 = strTrim2.substring(1).trim();
            }
        } else if (strTrim2.toLowerCase().startsWith(NativeEngine.s(8201))) {
            strTrim2 = strTrim2.substring(1).trim();
            if (strTrim2.startsWith(NativeEngine.s(8271)) || strTrim2.startsWith(NativeEngine.s(8437))) {
                strTrim2 = strTrim2.substring(1).trim();
            }
        }
        if (strTrim2.isEmpty()) {
            return IIIIIIII();
        }
        float f = 3.5f;
        float f2 = 3.0f;
        float f3 = 0.35f;
        String strS = NativeEngine.s(8478);
        int i = 0;
        for (String str2 : strTrim2.split("[,;\\s]+")) {
            if (!str2.isEmpty()) {
                if (str2.contains(NativeEngine.s(8437)) || str2.contains(NativeEngine.s(8271))) {
                    String[] strArrSplit = str2.split(NativeEngine.s(8487), 2);
                    String lowerCase = strArrSplit[0].trim().toLowerCase();
                    String strTrim3 = strArrSplit.length > 1 ? strArrSplit[1].trim() : "";
                    if ((strTrim3.startsWith(NativeEngine.s(8429)) && strTrim3.endsWith(NativeEngine.s(8429)) && strTrim3.length() >= 2) || (strTrim3.startsWith(NativeEngine.s(8430)) && strTrim3.endsWith(NativeEngine.s(8430)) && strTrim3.length() >= 2)) {
                        strTrim3 = strTrim3.substring(1, strTrim3.length() - 1);
                    }
                    try {
                        if (lowerCase.equals(NativeEngine.s(8285)) || lowerCase.equals(NativeEngine.s(8488)) || lowerCase.equals(NativeEngine.s(8481)) || lowerCase.equals(NativeEngine.s(8489))) {
                            f = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals(NativeEngine.s(8490)) || lowerCase.equals(NativeEngine.s(8491)) || lowerCase.equals(NativeEngine.s(8492)) || lowerCase.equals(NativeEngine.s(8493))) {
                            f2 = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals(NativeEngine.s(8279)) || lowerCase.equals(NativeEngine.s(8494)) || lowerCase.equals(NativeEngine.s(8495)) || lowerCase.equals(NativeEngine.s(8479)) || lowerCase.equals(NativeEngine.s(8496)) || lowerCase.equals(NativeEngine.s(8497))) {
                            f3 = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals(NativeEngine.s(8498)) || lowerCase.equals(NativeEngine.s(8499)) || lowerCase.equals(NativeEngine.s(8500))) {
                            strS = IIIIIIII(strTrim3);
                        }
                    } catch (Exception e) {
                    }
                } else {
                    if (i == 0) {
                        try {
                            f = Float.parseFloat(str2);
                        } catch (Exception e2) {
                            strS = IIIIIIII(str2);
                        }
                    } else if (i == 1) {
                        f2 = Float.parseFloat(str2);
                    } else if (i == 2) {
                        f3 = Float.parseFloat(str2);
                    } else if (i == 3) {
                        strS = IIIIIIII(str2);
                    }
                    i++;
                }
            }
        }
        return new IIlIIlIIlIlIlIllllllIllI(f, f2, f3, strS);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static float m32IIIIIIII(String str) {
        try {
            String[] strArrSplit = str.substring(NativeEngine.s(8501).length()).split(";");
            if (strArrSplit.length < 5) {
                return 0.0f;
            }
            float f = Float.parseFloat(strArrSplit[0]);
            float f2 = Float.parseFloat(strArrSplit[1]);
            float f3 = Float.parseFloat(strArrSplit[2]);
            String str2 = strArrSplit[3];
            int i = Integer.parseInt(strArrSplit[4]);
            double dCurrentTimeMillis = (System.currentTimeMillis() % 100000000) / 1000.0d;
            if (NativeEngine.s(8484).equalsIgnoreCase(str2)) {
                return (float) ((-Math.abs(Math.sin(dCurrentTimeMillis * ((double) f) * 6.283185307179586d))) * ((double) f2));
            }
            double d = ((dCurrentTimeMillis * ((double) f)) * 6.283185307179586d) - ((double) (i * f3));
            return (NativeEngine.s(8279).equalsIgnoreCase(str2) || NativeEngine.s(8483).equalsIgnoreCase(str2)) ? (float) ((-Math.sin(d)) * ((double) f2)) : (float) ((-Math.abs(Math.sin(d))) * ((double) f2));
        } catch (Exception e) {
            return 0.0f;
        }
    }
}
