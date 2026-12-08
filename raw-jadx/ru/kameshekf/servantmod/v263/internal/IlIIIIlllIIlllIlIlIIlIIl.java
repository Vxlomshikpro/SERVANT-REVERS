package ru.kameshekf.servantmod.v263.internal;

import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIIIIlllIIlllIlIlIIlIIl.class */
public class IlIIIIlllIIlllIlIlIIlIIl {
    public final float IIIIIIII;
    public final float IIIIIIIl;
    public final float IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    public final String f163IIIIIIII;

    public IlIIIIlllIIlllIlIlIIlIIl(float f, float f2, float f3, String str) {
        this.IIIIIIII = f > 0.0f ? f : 3.5f;
        this.IIIIIIIl = f2 > 0.0f ? f2 : 3.0f;
        this.IIIIIIlI = f3 != 0.0f ? f3 : 0.35f;
        this.f163IIIIIIII = IIIIIIII(str);
    }

    public static IlIIIIlllIIlllIlIlIIlIIl IIIIIIII() {
        return new IlIIIIlllIIlllIlIlIIlIIl(3.5f, 3.0f, 0.35f, NativeEngine.s(12691));
    }

    public static String IIIIIIII(String str) {
        if (str == null) {
            return NativeEngine.s(12691);
        }
        String lowerCase = str.trim().toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case 106:
                if (lowerCase.equals(NativeEngine.s(12693))) {
                    b = 2;
                }
                break;
            case 115:
                if (lowerCase.equals(NativeEngine.s(12694))) {
                    b = 4;
                }
                break;
            case 119:
                if (lowerCase.equals(NativeEngine.s(12692))) {
                    b = 0;
                }
                break;
            case 96673:
                if (lowerCase.equals(NativeEngine.s(12381))) {
                    b = 8;
                }
                break;
            case 113880:
                if (lowerCase.equals(NativeEngine.s(12695))) {
                    b = 5;
                }
                break;
            case 3273774:
                if (lowerCase.equals(NativeEngine.s(12691))) {
                    b = 3;
                }
                break;
            case 3530381:
                if (lowerCase.equals(NativeEngine.s(12696))) {
                    b = 6;
                }
                break;
            case 3545755:
                if (lowerCase.equals(NativeEngine.s(12697))) {
                    b = 7;
                }
                break;
            case 3642105:
                if (lowerCase.equals(NativeEngine.s(12456))) {
                    b = 1;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return NativeEngine.s(12456);
            case 2:
            case 3:
                return NativeEngine.s(12691);
            case 4:
            case 5:
            case 6:
                return NativeEngine.s(12696);
            case 7:
            case 8:
                return NativeEngine.s(12697);
            default:
                return lowerCase;
        }
    }

    public String IIIIIIII(int i) {
        return "servant_bounce:" + this.IIIIIIII + ";" + this.IIIIIIIl + ";" + this.IIIIIIlI + ";" + this.f163IIIIIIII + ";" + i;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static IlIIIIlllIIlllIlIlIIlIIl m178IIIIIIII(String str) {
        if (str == null || str.trim().isEmpty()) {
            return IIIIIIII();
        }
        String strTrim = str.trim();
        if (strTrim.startsWith(NativeEngine.s(12686))) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.endsWith(NativeEngine.s(12698))) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String strTrim2 = strTrim.trim();
        if (strTrim2.toLowerCase().startsWith(NativeEngine.s(12699))) {
            strTrim2 = strTrim2.substring(6).trim();
            if (strTrim2.startsWith(NativeEngine.s(12448)) || strTrim2.startsWith(NativeEngine.s(12632))) {
                strTrim2 = strTrim2.substring(1).trim();
            }
        } else if (strTrim2.toLowerCase().startsWith(NativeEngine.s(12386))) {
            strTrim2 = strTrim2.substring(1).trim();
            if (strTrim2.startsWith(NativeEngine.s(12448)) || strTrim2.startsWith(NativeEngine.s(12632))) {
                strTrim2 = strTrim2.substring(1).trim();
            }
        }
        if (strTrim2.isEmpty()) {
            return IIIIIIII();
        }
        float f = 3.5f;
        float f2 = 3.0f;
        float f3 = 0.35f;
        String strS = NativeEngine.s(12691);
        int i = 0;
        for (String str2 : strTrim2.split("[,;\\s]+")) {
            if (!str2.isEmpty()) {
                if (str2.contains(NativeEngine.s(12632)) || str2.contains(NativeEngine.s(12448))) {
                    String[] strArrSplit = str2.split(NativeEngine.s(12700), 2);
                    String lowerCase = strArrSplit[0].trim().toLowerCase();
                    String strTrim3 = strArrSplit.length > 1 ? strArrSplit[1].trim() : "";
                    if ((strTrim3.startsWith(NativeEngine.s(12624)) && strTrim3.endsWith(NativeEngine.s(12624)) && strTrim3.length() >= 2) || (strTrim3.startsWith(NativeEngine.s(12625)) && strTrim3.endsWith(NativeEngine.s(12625)) && strTrim3.length() >= 2)) {
                        strTrim3 = strTrim3.substring(1, strTrim3.length() - 1);
                    }
                    try {
                        if (lowerCase.equals(NativeEngine.s(12462)) || lowerCase.equals(NativeEngine.s(12701)) || lowerCase.equals(NativeEngine.s(12694)) || lowerCase.equals(NativeEngine.s(12702))) {
                            f = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals(NativeEngine.s(12703)) || lowerCase.equals(NativeEngine.s(12704)) || lowerCase.equals(NativeEngine.s(12705)) || lowerCase.equals(NativeEngine.s(12706))) {
                            f2 = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals(NativeEngine.s(12456)) || lowerCase.equals(NativeEngine.s(12707)) || lowerCase.equals(NativeEngine.s(12708)) || lowerCase.equals(NativeEngine.s(12692)) || lowerCase.equals(NativeEngine.s(12709)) || lowerCase.equals(NativeEngine.s(12710))) {
                            f3 = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals(NativeEngine.s(12711)) || lowerCase.equals(NativeEngine.s(12712)) || lowerCase.equals(NativeEngine.s(12713))) {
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
        return new IlIIIIlllIIlllIlIlIIlIIl(f, f2, f3, strS);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static float m179IIIIIIII(String str) {
        try {
            String[] strArrSplit = str.substring(NativeEngine.s(12714).length()).split(";");
            if (strArrSplit.length < 5) {
                return 0.0f;
            }
            float f = Float.parseFloat(strArrSplit[0]);
            float f2 = Float.parseFloat(strArrSplit[1]);
            float f3 = Float.parseFloat(strArrSplit[2]);
            String str2 = strArrSplit[3];
            int i = Integer.parseInt(strArrSplit[4]);
            double dCurrentTimeMillis = (System.currentTimeMillis() % 100000000) / 1000.0d;
            if (NativeEngine.s(12697).equalsIgnoreCase(str2)) {
                return (float) ((-Math.abs(Math.sin(dCurrentTimeMillis * ((double) f) * 6.283185307179586d))) * ((double) f2));
            }
            double d = ((dCurrentTimeMillis * ((double) f)) * 6.283185307179586d) - ((double) (i * f3));
            return (NativeEngine.s(12456).equalsIgnoreCase(str2) || NativeEngine.s(12696).equalsIgnoreCase(str2)) ? (float) ((-Math.sin(d)) * ((double) f2)) : (float) ((-Math.abs(Math.sin(d))) * ((double) f2));
        } catch (Exception e) {
            return 0.0f;
        }
    }
}
