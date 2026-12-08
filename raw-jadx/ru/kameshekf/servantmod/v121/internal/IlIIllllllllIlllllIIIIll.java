package ru.kameshekf.servantmod.v121.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10799;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_3532;
import net.minecraft.class_357;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5244;
import net.minecraft.class_9848;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIllllllllIlllllIIIIll.class */
@Environment(EnvType.CLIENT)
public class IlIIllllllllIlllllIIIIll extends class_437 {
    private final List<llIlllIIllIllIlIIlIllIII> IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f24IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private class_342 f25IIIIIIII;
    private class_342 IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private class_4185 f26IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private class_4185 f27IIIIIIIl;
    private class_4185 IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private IIlIIlllllIlIlIllIIIllII f28IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private IIlIIlllllIlIlIllIIIllII f29IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private IIlIIlllllIlIlIllIIIllII f30IIIIIIlI;
    private IIlIIlllllIlIlIllIIIllII IIIIIIll;
    private IIlIIlllllIlIlIllIIIllII IIIIIlII;
    private IIlIIlllllIlIlIllIIIllII IIIIIlIl;
    private IIlIIlllllIlIlIllIIIllII IIIIIllI;
    private IIlIIlllllIlIlIllIIIllII IIIIIlll;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f31IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private double f32IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private double f33IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f34IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f35IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private String f36IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private int f37IIIIIIIl;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIllllllllIlllllIIIIll$IIlIIlllllIlIlIllIIIllII.class */
    @Environment(EnvType.CLIENT)
    public static class IIlIIlllllIlIlIllIIIllII extends class_357 {
        private final Consumer<Double> IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        private final Function<Double, class_2561> f38IIIIIIII;

        public IIlIIlllllIlIlIllIIIllII(int i, int i2, int i3, int i4, double d, Consumer<Double> consumer, Function<Double, class_2561> function) {
            super(i, i2, i3, i4, class_5244.field_39003, d);
            this.IIIIIIII = consumer;
            this.f38IIIIIIII = function;
            method_25346();
        }

        public void setPublicValue(double d) {
            method_25347(d);
            method_25346();
        }

        public double getPublicValue() {
            return this.field_22753;
        }

        protected void method_25346() {
            if (this.f38IIIIIIII != null) {
                method_25355(this.f38IIIIIIII.apply(Double.valueOf(this.field_22753)));
            }
        }

        protected void method_25344() {
            if (this.IIIIIIII != null) {
                this.IIIIIIII.accept(Double.valueOf(this.field_22753));
            }
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIllllllllIlllllIIIIll$llIlllIIllIllIlIIlIllIII.class */
    @Environment(EnvType.CLIENT)
    public static class llIlllIIllIllIlIIlIllIII {
        public String IIIIIIII;
        public String IIIIIIIl;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public IllIllIlIlIllIlIIlIllIIl f39IIIIIIII = IllIllIlIlIllIlIIlIllIIl.IIIIIIlI;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public float f40IIIIIIII = 0.0f;

        /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
        public float f41IIIIIIIl = 0.0f;
        public float IIIIIIlI = 96.0f;
        public float IIIIIIll = 96.0f;
        public float IIIIIlII = 1.0f;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public int f42IIIIIIII = 0;

        /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
        public int f43IIIIIIIl = 10;

        /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
        public int f44IIIIIIlI = 15;

        /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
        public int f45IIIIIIll = 0;

        public llIlllIIllIllIlIIlIllIII(String str, String str2) {
            this.IIIIIIII = str;
            this.IIIIIIIl = str2;
        }
    }

    public IlIIllllllllIlllllIIIIll() {
        super(class_2561.method_43470(NativeEngine.s(8309)));
        this.IIIIIIII = new ArrayList();
        this.f24IIIIIIII = 0;
        this.f31IIIIIIII = false;
        this.f32IIIIIIII = 0.0d;
        this.f33IIIIIIIl = 0.0d;
        this.f34IIIIIIII = 0.0f;
        this.f35IIIIIIIl = 0.0f;
        this.f36IIIIIIII = "";
        this.f37IIIIIIIl = 0;
        this.IIIIIIII.add(new llIlllIIllIllIlIIlIllIII(NativeEngine.s(8310), NativeEngine.s(8311)));
    }

    protected void method_25426() {
        if (!lIIIlllllIlllIIIllIlIlll.m83IIIIIIlI()) {
            if (this.field_22787 != null) {
                this.field_22787.method_1507((class_437) null);
                if (this.field_22787.field_1724 != null) {
                    this.field_22787.field_1724.method_7353(class_2561.method_43470(NativeEngine.s(8312)), false);
                    return;
                }
                return;
            }
            return;
        }
        super.method_25426();
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        this.f25IIIIIIII = new class_342(this.field_22793, 10 + 30, 26, 210 - 30, 16, class_2561.method_43470(NativeEngine.s(8313)));
        this.f25IIIIIIII.method_1852(llillliillilliliililliiiIIIIIIII.IIIIIIII);
        this.f25IIIIIIII.method_1863(str -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.IIIIIIII = str.trim();
            }
        });
        method_37063(this.f25IIIIIIII);
        int i = 26 + 28;
        this.IIIIIIIl = new class_342(this.field_22793, 10, i, 210, 16, class_2561.method_43470(NativeEngine.s(8314)));
        this.IIIIIIIl.method_1880(256);
        this.IIIIIIIl.method_1852(llillliillilliliililliiiIIIIIIII.IIIIIIIl);
        this.IIIIIIIl.method_1863(str2 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.IIIIIIIl = str2.trim();
            }
        });
        method_37063(this.IIIIIIIl);
        int i2 = i + 20;
        int i3 = (210 - 6) / 4;
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8315)), class_4185Var -> {
            IIIIIIII(NativeEngine.s(8311));
        }).method_46434(10, i2, i3, 14).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8316)), class_4185Var2 -> {
            IIIIIIII(NativeEngine.s(8331));
        }).method_46434(10 + i3 + 2, i2, i3, 14).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8317)), class_4185Var3 -> {
            IIIIIIII(NativeEngine.s(8340));
        }).method_46434(10 + ((i3 + 2) * 2), i2, i3, 14).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8318)), class_4185Var4 -> {
            IIIIIIII(NativeEngine.s(8339));
        }).method_46434(10 + ((i3 + 2) * 3), i2, i3, 14).method_46431());
        int i4 = i2 + 24;
        int i5 = (210 - 4) / 3;
        this.f26IIIIIIII = class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8319)), class_4185Var5 -> {
            IIIIIIII(IllIllIlIlIllIlIIlIllIIl.IIIIIIII);
        }).method_46434(10, i4, i5, 16).method_46431();
        this.f27IIIIIIIl = class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8320)), class_4185Var6 -> {
            IIIIIIII(IllIllIlIlIllIlIIlIllIIl.IIIIIIIl);
        }).method_46434(10 + i5 + 2, i4, i5, 16).method_46431();
        this.IIIIIIlI = class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8321)), class_4185Var7 -> {
            IIIIIIII(IllIllIlIlIllIlIIlIllIIl.IIIIIIlI);
        }).method_46434(10 + ((i5 + 2) * 2), i4, i5, 16).method_46431();
        method_37063(this.f26IIIIIIII);
        method_37063(this.f27IIIIIIIl);
        method_37063(this.IIIIIIlI);
        m49IIIIIIII();
        int i6 = i4 + 22;
        this.f28IIIIIIII = new IIlIIlllllIlIlIllIIIllII(10, i6, 210, 16, (((double) llillliillilliliililliiiIIIIIIII.f40IIIIIIII) + 300.0d) / 600.0d, d -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.f40IIIIIIII = Math.round((d.doubleValue() * 600.0d) - 300.0d);
            }
        }, d2 -> {
            return class_2561.method_43470("X Offset: " + ((int) Math.round((d2.doubleValue() * 600.0d) - 300.0d)) + " px");
        });
        method_37063(this.f28IIIIIIII);
        int i7 = i6 + 20;
        this.f29IIIIIIIl = new IIlIIlllllIlIlIllIIIllII(10, i7, 210, 16, (((double) llillliillilliliililliiiIIIIIIII.f41IIIIIIIl) + 300.0d) / 600.0d, d3 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.f41IIIIIIIl = Math.round((d3.doubleValue() * 600.0d) - 300.0d);
            }
        }, d4 -> {
            return class_2561.method_43470("Y Offset: " + ((int) Math.round((d4.doubleValue() * 600.0d) - 300.0d)) + " px");
        });
        method_37063(this.f29IIIIIIIl);
        int i8 = i7 + 20;
        this.f30IIIIIIlI = new IIlIIlllllIlIlIllIIIllII(10, i8, (210 / 2) - 2, 16, (((double) llillliillilliliililliiiIIIIIIII.IIIIIIlI) - 16.0d) / 496.0d, d5 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.IIIIIIlI = Math.round((d5.doubleValue() * 496.0d) + 16.0d);
            }
        }, d6 -> {
            return class_2561.method_43470("W: " + ((int) Math.round((d6.doubleValue() * 496.0d) + 16.0d)));
        });
        method_37063(this.f30IIIIIIlI);
        this.IIIIIIll = new IIlIIlllllIlIlIllIIIllII(10 + (210 / 2) + 2, i8, (210 / 2) - 2, 16, (((double) llillliillilliliililliiiIIIIIIII.IIIIIIll) - 16.0d) / 496.0d, d7 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.IIIIIIll = Math.round((d7.doubleValue() * 496.0d) + 16.0d);
            }
        }, d8 -> {
            return class_2561.method_43470("H: " + ((int) Math.round((d8.doubleValue() * 496.0d) + 16.0d)));
        });
        method_37063(this.IIIIIIll);
        int i9 = i8 + 22;
        this.IIIIIlII = new IIlIIlllllIlIlIllIIIllII(10, i9, 210, 16, llillliillilliliililliiiIIIIIIII.IIIIIlII, d9 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.IIIIIlII = d9.floatValue();
            }
        }, d10 -> {
            return class_2561.method_43470("Прозрачность: " + ((int) Math.round(d10.doubleValue() * 100.0d)) + "%");
        });
        method_37063(this.IIIIIlII);
        int i10 = i9 + 20;
        this.IIIIIlIl = new IIlIIlllllIlIlIllIIIllII(10, i10, (210 / 2) - 2, 16, ((double) llillliillilliliililliiiIIIIIIII.f43IIIIIIIl) / 60.0d, d11 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.f43IIIIIIIl = (int) Math.round(d11.doubleValue() * 60.0d);
            }
        }, d12 -> {
            return class_2561.method_43470("FadeIn: " + ((int) Math.round(d12.doubleValue() * 60.0d)) + "т");
        });
        method_37063(this.IIIIIlIl);
        this.IIIIIllI = new IIlIIlllllIlIlIllIIIllII(10 + (210 / 2) + 2, i10, (210 / 2) - 2, 16, ((double) llillliillilliliililliiiIIIIIIII.f44IIIIIIlI) / 60.0d, d13 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.f44IIIIIIlI = (int) Math.round(d13.doubleValue() * 60.0d);
            }
        }, d14 -> {
            return class_2561.method_43470("FadeOut: " + ((int) Math.round(d14.doubleValue() * 60.0d)) + "т");
        });
        method_37063(this.IIIIIllI);
        int i11 = i10 + 20;
        this.IIIIIlll = new IIlIIlllllIlIlIllIIIllII(10, i11, 210, 16, ((double) llillliillilliliililliiiIIIIIIII.f45IIIIIIll) / 10.0d, d15 -> {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII2 = IIIIIIII();
            if (llillliillilliliililliiiIIIIIIII2 != null) {
                llillliillilliliililliiiIIIIIIII2.f45IIIIIIll = (int) Math.round(d15.doubleValue() * 10.0d);
            }
        }, d16 -> {
            return class_2561.method_43470("Z-Index (Слой): " + ((int) Math.round(d16.doubleValue() * 10.0d)));
        });
        method_37063(this.IIIIIlll);
        int i12 = i11 + 24;
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8322)), class_4185Var8 -> {
            IIIIIIIl();
        }).method_46434(10, i12, 60, 16).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8323)), class_4185Var9 -> {
            IIIIIIlI();
        }).method_46434(10 + 64, i12, 64, 16).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8324)), class_4185Var10 -> {
            IIIIIIII(1);
        }).method_46434(10 + 132, i12, 78, 16).method_46431());
        int i13 = this.field_22790 - 24;
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8325)), class_4185Var11 -> {
            IIIIIlII();
        }).method_46434(10, i13, 100, 18).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8326)), class_4185Var12 -> {
            IIIIIllI();
        }).method_46434(10 + 104, i13, 110, 18).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8327)), class_4185Var13 -> {
            IIIIIlIl();
        }).method_46434(10 + 220, i13, 80, 18).method_46431());
        method_37063(class_4185.method_46430(class_2561.method_43470(NativeEngine.s(8328)), class_4185Var14 -> {
            method_25419();
        }).method_46434(this.field_22789 - 70, i13, 60, 18).method_46431());
    }

    private llIlllIIllIllIlIIlIllIII IIIIIIII() {
        if (this.IIIIIIII.isEmpty()) {
            this.IIIIIIII.add(new llIlllIIllIllIlIIlIllIII(NativeEngine.s(8310), NativeEngine.s(8311)));
        }
        if (this.f24IIIIIIII < 0 || this.f24IIIIIIII >= this.IIIIIIII.size()) {
            this.f24IIIIIIII = 0;
        }
        return this.IIIIIIII.get(this.f24IIIIIIII);
    }

    private void IIIIIIII(String str) {
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        if (llillliillilliliililliiiIIIIIIII != null) {
            llillliillilliliililliiiIIIIIIII.IIIIIIIl = str;
            if (this.IIIIIIIl != null) {
                this.IIIIIIIl.method_1852(str);
            }
        }
    }

    private void IIIIIIII(IllIllIlIlIllIlIIlIllIIl illIllIlIlIllIlIIlIllIIl) {
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        if (llillliillilliliililliiiIIIIIIII != null) {
            llillliillilliliililliiiIIIIIIII.f39IIIIIIII = illIllIlIlIllIlIIlIllIIl;
            m49IIIIIIII();
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private void m49IIIIIIII() {
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        if (llillliillilliliililliiiIIIIIIII == null) {
            return;
        }
        this.f26IIIIIIII.method_25355(class_2561.method_43470((llillliillilliliililliiiIIIIIIII.f39IIIIIIII == IllIllIlIlIllIlIIlIllIIl.IIIIIIII ? NativeEngine.s(8329) : NativeEngine.s(8330)) + "CUBE"));
        this.f27IIIIIIIl.method_25355(class_2561.method_43470((llillliillilliliililliiiIIIIIIII.f39IIIIIIII == IllIllIlIlIllIlIIlIllIIl.IIIIIIIl ? NativeEngine.s(8329) : NativeEngine.s(8330)) + "FULL"));
        this.IIIIIIlI.method_25355(class_2561.method_43470((llillliillilliliililliiiIIIIIIII.f39IIIIIIII == IllIllIlIlIllIlIIlIllIIl.IIIIIIlI ? NativeEngine.s(8329) : NativeEngine.s(8330)) + "FIXED"));
        boolean z = llillliillilliliililliiiIIIIIIII.f39IIIIIIII == IllIllIlIlIllIlIIlIllIIl.IIIIIIlI;
        this.f28IIIIIIII.field_22763 = z;
        this.f29IIIIIIIl.field_22763 = z;
        this.f30IIIIIIlI.field_22763 = z;
        this.IIIIIIll.field_22763 = z;
    }

    private void IIIIIIIl() {
        int size = this.IIIIIIII.size() + 1;
        llIlllIIllIllIlIIlIllIII llillliillilliliililliii = new llIlllIIllIllIlIIlIllIII("layer_" + size, NativeEngine.s(8331));
        llillliillilliliililliii.f45IIIIIIll = size - 1;
        this.IIIIIIII.add(llillliillilliliililliii);
        this.f24IIIIIIII = this.IIIIIIII.size() - 1;
        IIIIIIll();
    }

    private void IIIIIIlI() {
        if (this.IIIIIIII.size() > 1) {
            this.IIIIIIII.remove(this.f24IIIIIIII);
            this.f24IIIIIIII = Math.max(0, this.f24IIIIIIII - 1);
            IIIIIIll();
        }
    }

    private void IIIIIIII(int i) {
        if (this.IIIIIIII.isEmpty()) {
            return;
        }
        this.f24IIIIIIII = ((this.f24IIIIIIII + i) + this.IIIIIIII.size()) % this.IIIIIIII.size();
        IIIIIIll();
    }

    private void IIIIIIll() {
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        if (llillliillilliliililliiiIIIIIIII == null) {
            return;
        }
        if (this.f25IIIIIIII != null) {
            this.f25IIIIIIII.method_1852(llillliillilliliililliiiIIIIIIII.IIIIIIII);
        }
        if (this.IIIIIIIl != null) {
            this.IIIIIIIl.method_1852(llillliillilliliililliiiIIIIIIII.IIIIIIIl);
        }
        if (this.f28IIIIIIII != null) {
            this.f28IIIIIIII.setPublicValue((((double) llillliillilliliililliiiIIIIIIII.f40IIIIIIII) + 300.0d) / 600.0d);
        }
        if (this.f29IIIIIIIl != null) {
            this.f29IIIIIIIl.setPublicValue((((double) llillliillilliliililliiiIIIIIIII.f41IIIIIIIl) + 300.0d) / 600.0d);
        }
        if (this.f30IIIIIIlI != null) {
            this.f30IIIIIIlI.setPublicValue((((double) llillliillilliliililliiiIIIIIIII.IIIIIIlI) - 16.0d) / 496.0d);
        }
        if (this.IIIIIIll != null) {
            this.IIIIIIll.setPublicValue((((double) llillliillilliliililliiiIIIIIIII.IIIIIIll) - 16.0d) / 496.0d);
        }
        if (this.IIIIIlII != null) {
            this.IIIIIlII.setPublicValue(llillliillilliliililliiiIIIIIIII.IIIIIlII);
        }
        if (this.IIIIIlIl != null) {
            this.IIIIIlIl.setPublicValue(((double) llillliillilliliililliiiIIIIIIII.f43IIIIIIIl) / 60.0d);
        }
        if (this.IIIIIllI != null) {
            this.IIIIIllI.setPublicValue(((double) llillliillilliliililliiiIIIIIIII.f44IIIIIIlI) / 60.0d);
        }
        if (this.IIIIIlll != null) {
            this.IIIIIlll.setPublicValue(((double) llillliillilliliililliiiIIIIIIII.f45IIIIIIll) / 10.0d);
        }
        m49IIIIIIII();
    }

    private void IIIIIlII() {
        for (llIlllIIllIllIlIIlIllIII llillliillilliliililliii : this.IIIIIIII) {
            IlIllIlIIIIIIlIllIIIIIIl.IIIIIIII().IIIIIIII(llillliillilliliililliii.IIIIIIII, llillliillilliliililliii.IIIIIIIl, llillliillilliliililliii.f39IIIIIIII, llillliillilliliililliii.f40IIIIIIII, llillliillilliliililliii.f41IIIIIIIl, llillliillilliliililliii.IIIIIIlI, llillliillilliliililliii.IIIIIIll, llillliillilliliililliii.IIIIIlII, llillliillilliliililliii.f42IIIIIIII, llillliillilliliililliii.f43IIIIIIIl, llillliillilliliililliii.f44IIIIIIlI, llillliillilliliililliii.f45IIIIIIll);
        }
        IIIIIIIl("§aПрименено на экран! (" + this.IIIIIIII.size() + " слоев)");
    }

    private void IIIIIlIl() {
        IlIllIlIIIIIIlIllIIIIIIl.IIIIIIII().IIIIIIII(10);
        IIIIIIIl(NativeEngine.s(8332));
    }

    private void IIIIIllI() {
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        if (llillliillilliliililliiiIIIIIIII == null) {
            return;
        }
        String str = llillliillilliliililliiiIIIIIIII.f39IIIIIIII == IllIllIlIlIllIlIIlIllIIl.IIIIIIlI ? String.format(NativeEngine.s(8333), llillliillilliliililliiiIIIIIIII.IIIIIIIl, Float.valueOf(llillliillilliliililliiiIIIIIIII.f40IIIIIIII), Float.valueOf(llillliillilliliililliiiIIIIIIII.f41IIIIIIIl), Float.valueOf(llillliillilliliililliiiIIIIIIII.IIIIIIlI), Float.valueOf(llillliillilliliililliiiIIIIIIII.IIIIIIll), Float.valueOf(llillliillilliliililliiiIIIIIIII.IIIIIlII), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f42IIIIIIII), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f43IIIIIIIl), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f44IIIIIIlI), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f45IIIIIIll), llillliillilliliililliiiIIIIIIII.IIIIIIII) : String.format(NativeEngine.s(8334), llillliillilliliililliiiIIIIIIII.f39IIIIIIII.name().toLowerCase(), llillliillilliliililliiiIIIIIIII.IIIIIIIl, Float.valueOf(llillliillilliliililliiiIIIIIIII.IIIIIlII), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f42IIIIIIII), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f43IIIIIIIl), Integer.valueOf(llillliillilliliililliiiIIIIIIII.f44IIIIIIlI), llillliillilliliililliiiIIIIIIII.IIIIIIII);
        if (this.field_22787 == null || this.field_22787.field_1774 == null) {
            return;
        }
        this.field_22787.field_1774.method_1455(str);
        IIIIIIIl(NativeEngine.s(8335));
    }

    private void IIIIIIIl(String str) {
        this.f36IIIIIIII = str;
        this.f37IIIIIIIl = 60;
    }

    public boolean method_25402(class_11909 class_11909Var, boolean z) {
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII;
        if (class_11909Var.method_74245() == 0) {
            double dComp_4798 = class_11909Var.comp_4798();
            double dComp_4799 = class_11909Var.comp_4799();
            if (dComp_4798 >= 230 && dComp_4798 <= this.field_22789 && dComp_4799 >= 10.0d && dComp_4799 <= this.field_22790 - 30 && (llillliillilliliililliiiIIIIIIII = IIIIIIII()) != null && llillliillilliliililliiiIIIIIIII.f39IIIIIIII == IllIllIlIlIllIlIIlIllIIl.IIIIIIlI) {
                this.f31IIIIIIII = true;
                this.f32IIIIIIII = dComp_4798;
                this.f33IIIIIIIl = dComp_4799;
                this.f34IIIIIIII = llillliillilliliililliiiIIIIIIII.f40IIIIIIII;
                this.f35IIIIIIIl = llillliillilliliililliiiIIIIIIII.f41IIIIIIIl;
            }
        }
        return super.method_25402(class_11909Var, z);
    }

    public boolean method_25403(class_11909 class_11909Var, double d, double d2) {
        if (!this.f31IIIIIIII) {
            return super.method_25403(class_11909Var, d, d2);
        }
        llIlllIIllIllIlIIlIllIII llillliillilliliililliiiIIIIIIII = IIIIIIII();
        if (llillliillilliliililliiiIIIIIIII == null || llillliillilliliililliiiIIIIIIII.f39IIIIIIII != IllIllIlIlIllIlIIlIllIIl.IIIIIIlI) {
            return true;
        }
        double dComp_4798 = class_11909Var.comp_4798();
        double dComp_4799 = class_11909Var.comp_4799();
        double d3 = dComp_4798 - this.f32IIIIIIII;
        double d4 = dComp_4799 - this.f33IIIIIIIl;
        llillliillilliliililliiiIIIIIIII.f40IIIIIIII = class_3532.method_15363(this.f34IIIIIIII + ((float) d3), -300.0f, 300.0f);
        llillliillilliliililliiiIIIIIIII.f41IIIIIIIl = class_3532.method_15363(this.f35IIIIIIIl + ((float) d4), -300.0f, 300.0f);
        if (this.f28IIIIIIII != null) {
            this.f28IIIIIIII.setPublicValue((((double) llillliillilliliililliiiIIIIIIII.f40IIIIIIII) + 300.0d) / 600.0d);
        }
        if (this.f29IIIIIIIl == null) {
            return true;
        }
        this.f29IIIIIIIl.setPublicValue((((double) llillliillilliliililliiiIIIIIIII.f41IIIIIIIl) + 300.0d) / 600.0d);
        return true;
    }

    public boolean method_25406(class_11909 class_11909Var) {
        if (class_11909Var.method_74245() == 0) {
            this.f31IIIIIIII = false;
        }
        return super.method_25406(class_11909Var);
    }

    public void method_25394(class_332 class_332Var, int i, int i2, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        method_25420(class_332Var, i, i2, f);
        class_332Var.method_25294(5, 5, 220 + 5, this.field_22790 - 5, -586018282);
        class_332Var.method_73198(5, 5, 220, this.field_22790 - 10, -12961206);
        int i3 = 220 + 15;
        int i4 = (this.field_22789 - i3) - 10;
        int i5 = this.field_22790 - 40;
        class_332Var.method_25294(i3, 10, i3 + i4, 10 + i5, -1442182640);
        class_332Var.method_73198(i3, 10, i4, i5, -14013896);
        int i6 = i3 + (i4 / 2);
        int i7 = 10 + (i5 / 2);
        class_332Var.method_25294(i6 - 12, i7, i6 + 12, i7 + 1, 1728053247);
        class_332Var.method_25294(i6, i7 - 12, i6 + 1, i7 + 12, 1728053247);
        for (int i8 = 0; i8 < this.IIIIIIII.size(); i8++) {
            llIlllIIllIllIlIIlIllIII llillliillilliliililliii = this.IIIIIIII.get(i8);
            class_2960 class_2960VarIIIIIIII = lIIIllIlllIIllIlIIIlIllI.IIIIIIII(llillliillilliliililliii.IIIIIIIl);
            switch (llillliillilliliililliii.f39IIIIIIII) {
                case IIIIIIII:
                    f5 = i5 * 0.85f;
                    f4 = f5;
                    f2 = i6 - (f4 / 2.0f);
                    f3 = i7 - (f5 / 2.0f);
                    break;
                case IIIIIIIl:
                    f4 = i4 * 0.85f;
                    f5 = f4;
                    f2 = i6 - (f4 / 2.0f);
                    f3 = i7 - (f5 / 2.0f);
                    break;
                case IIIIIIlI:
                    f4 = llillliillilliliililliii.IIIIIIlI;
                    f5 = llillliillilliliililliii.IIIIIIll;
                    f2 = (i6 + llillliillilliliililliii.f40IIIIIIII) - (f4 / 2.0f);
                    f3 = (i7 + llillliillilliliililliii.f41IIIIIIIl) - (f5 / 2.0f);
                    break;
                default:
                    f2 = i6;
                    f3 = i7;
                    f4 = 64.0f;
                    f5 = 64.0f;
                    break;
            }
            class_332Var.method_25291(class_10799.field_56883, class_2960VarIIIIIIII, Math.round(f2), Math.round(f3), 0.0f, 0.0f, Math.round(f4), Math.round(f5), Math.round(f4), Math.round(f5), class_9848.method_61318(llillliillilliliililliii.IIIIIlII, 1.0f, 1.0f, 1.0f));
            if (i8 == this.f24IIIIIIII) {
                class_332Var.method_73198(Math.round(f2) - 1, Math.round(f3) - 1, Math.round(f4) + 2, Math.round(f5) + 2, -16711766);
            }
        }
        class_332Var.method_51439(this.field_22793, class_2561.method_43470(NativeEngine.s(8336)), 12, 12, 16777215, true);
        class_332Var.method_51439(this.field_22793, class_2561.method_43470(NativeEngine.s(8337)), 12, 30, 11184810, false);
        class_332Var.method_51439(this.field_22793, class_2561.method_43470("Слой " + (this.f24IIIIIIII + 1) + "/" + this.IIIIIIII.size()), 150, 12, 8956671, false);
        class_332Var.method_51439(this.field_22793, class_2561.method_43470(NativeEngine.s(8338)), i3 + 6, 10 + 6, 11184810, false);
        if (this.f37IIIIIIIl > 0 && !this.f36IIIIIIII.isEmpty()) {
            this.f37IIIIIIIl--;
            class_332Var.method_51439(this.field_22793, class_2561.method_43470(this.f36IIIIIIII), i3 + 6, (10 + i5) - 14, 16777215, true);
        }
        super.method_25394(class_332Var, i, i2, f);
    }

    public void method_25419() {
        super.method_25419();
        lIIIlllllIlllIIIllIlIlll.IIIIIIll();
    }

    public boolean method_25421() {
        return false;
    }
}
