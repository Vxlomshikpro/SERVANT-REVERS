package ru.kameshekf.servantmod.v263.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llllIlIIlIlIIlIIlIIIIllI.class */
public class llllIlIIlIlIIlIIlIIIIllI extends Screen {
    private final List<lIIIlIIIIIlIIIllIllllllI> IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f252IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private EditBox f253IIIIIIII;
    private EditBox IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private Button f254IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private Button f255IIIIIIIl;
    private Button IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private IlllllIllllllllIllIlllll f256IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private IlllllIllllllllIllIlllll f257IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private IlllllIllllllllIllIlllll f258IIIIIIlI;
    private IlllllIllllllllIllIlllll IIIIIIll;
    private IlllllIllllllllIllIlllll IIIIIlII;
    private IlllllIllllllllIllIlllll IIIIIlIl;
    private IlllllIllllllllIllIlllll IIIIIllI;
    private IlllllIllllllllIllIlllll IIIIIlll;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f259IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private double f260IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private double f261IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f262IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f263IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private String f264IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private int f265IIIIIIIl;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llllIlIIlIlIIlIIlIIIIllI$IlllllIllllllllIllIlllll.class */
    public static class IlllllIllllllllIllIlllll extends AbstractSliderButton {
        private final Consumer<Double> IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        private final Function<Double, Component> f266IIIIIIII;

        public IlllllIllllllllIllIlllll(int i, int i2, int i3, int i4, double d, Consumer<Double> consumer, Function<Double, Component> function) {
            super(i, i2, i3, i4, CommonComponents.EMPTY, d);
            this.IIIIIIII = consumer;
            this.f266IIIIIIII = function;
            updateMessage();
        }

        public void setPublicValue(double d) {
            setValue(d);
            updateMessage();
        }

        public double getPublicValue() {
            return this.value;
        }

        protected void updateMessage() {
            if (this.f266IIIIIIII != null) {
                setMessage(this.f266IIIIIIII.apply(Double.valueOf(this.value)));
            }
        }

        protected void applyValue() {
            if (this.IIIIIIII != null) {
                this.IIIIIIII.accept(Double.valueOf(this.value));
            }
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llllIlIIlIlIIlIIlIIIIllI$lIIIlIIIIIlIIIllIllllllI.class */
    public static class lIIIlIIIIIlIIIllIllllllI {
        public String IIIIIIII;
        public String IIIIIIIl;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public llIlIllIIIlllIIIIllIllIl f267IIIIIIII = llIlIllIIIlllIIIIllIllIl.IIIIIIlI;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public float f268IIIIIIII = 0.0f;

        /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
        public float f269IIIIIIIl = 0.0f;
        public float IIIIIIlI = 96.0f;
        public float IIIIIIll = 96.0f;
        public float IIIIIlII = 1.0f;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public int f270IIIIIIII = 0;

        /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
        public int f271IIIIIIIl = 10;

        /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
        public int f272IIIIIIlI = 15;

        /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
        public int f273IIIIIIll = 0;

        public lIIIlIIIIIlIIIllIllllllI(String str, String str2) {
            this.IIIIIIII = str;
            this.IIIIIIIl = str2;
        }
    }

    public llllIlIIlIlIIlIIlIIIIllI() {
        super(Component.literal(NativeEngine.s(12486)));
        this.IIIIIIII = new ArrayList();
        this.f252IIIIIIII = 0;
        this.f259IIIIIIII = false;
        this.f260IIIIIIII = 0.0d;
        this.f261IIIIIIIl = 0.0d;
        this.f262IIIIIIII = 0.0f;
        this.f263IIIIIIIl = 0.0f;
        this.f264IIIIIIII = "";
        this.f265IIIIIIIl = 0;
        this.IIIIIIII.add(new lIIIlIIIIIlIIIllIllllllI(NativeEngine.s(12487), NativeEngine.s(12488)));
    }

    protected void init() {
        if (!IIlIlIIllIllIlIIIlIlIIlI.m173IIIIIIlI()) {
            if (this.minecraft != null) {
                this.minecraft.setScreenAndShow((Screen) null);
                if (this.minecraft.player != null) {
                    this.minecraft.player.sendSystemMessage(Component.literal(NativeEngine.s(12489)));
                    return;
                }
                return;
            }
            return;
        }
        super.init();
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        this.f253IIIIIIII = new EditBox(this.font, 10 + 30, 26, 210 - 30, 16, Component.literal(NativeEngine.s(12490)));
        this.f253IIIIIIII.setValue(liiiliiiiiliiillilllllliIIIIIIII.IIIIIIII);
        this.f253IIIIIIII.setResponder(str -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.IIIIIIII = str.trim();
            }
        });
        addRenderableWidget(this.f253IIIIIIII);
        int i = 26 + 28;
        this.IIIIIIIl = new EditBox(this.font, 10, i, 210, 16, Component.literal(NativeEngine.s(12491)));
        this.IIIIIIIl.setMaxLength(256);
        this.IIIIIIIl.setValue(liiiliiiiiliiillilllllliIIIIIIII.IIIIIIIl);
        this.IIIIIIIl.setResponder(str2 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.IIIIIIIl = str2.trim();
            }
        });
        addRenderableWidget(this.IIIIIIIl);
        int i2 = i + 20;
        int i3 = (210 - 6) / 4;
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12492)), button -> {
            IIIIIIII(NativeEngine.s(12488));
        }).bounds(10, i2, i3, 14).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12493)), button2 -> {
            IIIIIIII(NativeEngine.s(12508));
        }).bounds(10 + i3 + 2, i2, i3, 14).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12494)), button3 -> {
            IIIIIIII(NativeEngine.s(12517));
        }).bounds(10 + ((i3 + 2) * 2), i2, i3, 14).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12495)), button4 -> {
            IIIIIIII(NativeEngine.s(12516));
        }).bounds(10 + ((i3 + 2) * 3), i2, i3, 14).build());
        int i4 = i2 + 24;
        int i5 = (210 - 4) / 3;
        this.f254IIIIIIII = Button.builder(Component.literal(NativeEngine.s(12496)), button5 -> {
            IIIIIIII(llIlIllIIIlllIIIIllIllIl.IIIIIIII);
        }).bounds(10, i4, i5, 16).build();
        this.f255IIIIIIIl = Button.builder(Component.literal(NativeEngine.s(12497)), button6 -> {
            IIIIIIII(llIlIllIIIlllIIIIllIllIl.IIIIIIIl);
        }).bounds(10 + i5 + 2, i4, i5, 16).build();
        this.IIIIIIlI = Button.builder(Component.literal(NativeEngine.s(12498)), button7 -> {
            IIIIIIII(llIlIllIIIlllIIIIllIllIl.IIIIIIlI);
        }).bounds(10 + ((i5 + 2) * 2), i4, i5, 16).build();
        addRenderableWidget(this.f254IIIIIIII);
        addRenderableWidget(this.f255IIIIIIIl);
        addRenderableWidget(this.IIIIIIlI);
        m267IIIIIIII();
        int i6 = i4 + 22;
        this.f256IIIIIIII = new IlllllIllllllllIllIlllll(10, i6, 210, 16, (((double) liiiliiiiiliiillilllllliIIIIIIII.f268IIIIIIII) + 300.0d) / 600.0d, d -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.f268IIIIIIII = Math.round((d.doubleValue() * 600.0d) - 300.0d);
            }
        }, d2 -> {
            return Component.literal("X Offset: " + ((int) Math.round((d2.doubleValue() * 600.0d) - 300.0d)) + " px");
        });
        addRenderableWidget(this.f256IIIIIIII);
        int i7 = i6 + 20;
        this.f257IIIIIIIl = new IlllllIllllllllIllIlllll(10, i7, 210, 16, (((double) liiiliiiiiliiillilllllliIIIIIIII.f269IIIIIIIl) + 300.0d) / 600.0d, d3 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.f269IIIIIIIl = Math.round((d3.doubleValue() * 600.0d) - 300.0d);
            }
        }, d4 -> {
            return Component.literal("Y Offset: " + ((int) Math.round((d4.doubleValue() * 600.0d) - 300.0d)) + " px");
        });
        addRenderableWidget(this.f257IIIIIIIl);
        int i8 = i7 + 20;
        this.f258IIIIIIlI = new IlllllIllllllllIllIlllll(10, i8, (210 / 2) - 2, 16, (((double) liiiliiiiiliiillilllllliIIIIIIII.IIIIIIlI) - 16.0d) / 496.0d, d5 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.IIIIIIlI = Math.round((d5.doubleValue() * 496.0d) + 16.0d);
            }
        }, d6 -> {
            return Component.literal("W: " + ((int) Math.round((d6.doubleValue() * 496.0d) + 16.0d)));
        });
        addRenderableWidget(this.f258IIIIIIlI);
        this.IIIIIIll = new IlllllIllllllllIllIlllll(10 + (210 / 2) + 2, i8, (210 / 2) - 2, 16, (((double) liiiliiiiiliiillilllllliIIIIIIII.IIIIIIll) - 16.0d) / 496.0d, d7 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.IIIIIIll = Math.round((d7.doubleValue() * 496.0d) + 16.0d);
            }
        }, d8 -> {
            return Component.literal("H: " + ((int) Math.round((d8.doubleValue() * 496.0d) + 16.0d)));
        });
        addRenderableWidget(this.IIIIIIll);
        int i9 = i8 + 22;
        this.IIIIIlII = new IlllllIllllllllIllIlllll(10, i9, 210, 16, liiiliiiiiliiillilllllliIIIIIIII.IIIIIlII, d9 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.IIIIIlII = d9.floatValue();
            }
        }, d10 -> {
            return Component.literal("Прозрачность: " + ((int) Math.round(d10.doubleValue() * 100.0d)) + "%");
        });
        addRenderableWidget(this.IIIIIlII);
        int i10 = i9 + 20;
        this.IIIIIlIl = new IlllllIllllllllIllIlllll(10, i10, (210 / 2) - 2, 16, ((double) liiiliiiiiliiillilllllliIIIIIIII.f271IIIIIIIl) / 60.0d, d11 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.f271IIIIIIIl = (int) Math.round(d11.doubleValue() * 60.0d);
            }
        }, d12 -> {
            return Component.literal("FadeIn: " + ((int) Math.round(d12.doubleValue() * 60.0d)) + "т");
        });
        addRenderableWidget(this.IIIIIlIl);
        this.IIIIIllI = new IlllllIllllllllIllIlllll(10 + (210 / 2) + 2, i10, (210 / 2) - 2, 16, ((double) liiiliiiiiliiillilllllliIIIIIIII.f272IIIIIIlI) / 60.0d, d13 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.f272IIIIIIlI = (int) Math.round(d13.doubleValue() * 60.0d);
            }
        }, d14 -> {
            return Component.literal("FadeOut: " + ((int) Math.round(d14.doubleValue() * 60.0d)) + "т");
        });
        addRenderableWidget(this.IIIIIllI);
        int i11 = i10 + 20;
        this.IIIIIlll = new IlllllIllllllllIllIlllll(10, i11, 210, 16, ((double) liiiliiiiiliiillilllllliIIIIIIII.f273IIIIIIll) / 10.0d, d15 -> {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII2 = IIIIIIII();
            if (liiiliiiiiliiillilllllliIIIIIIII2 != null) {
                liiiliiiiiliiillilllllliIIIIIIII2.f273IIIIIIll = (int) Math.round(d15.doubleValue() * 10.0d);
            }
        }, d16 -> {
            return Component.literal("Z-Index (Слой): " + ((int) Math.round(d16.doubleValue() * 10.0d)));
        });
        addRenderableWidget(this.IIIIIlll);
        int i12 = i11 + 24;
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12499)), button8 -> {
            IIIIIIIl();
        }).bounds(10, i12, 60, 16).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12500)), button9 -> {
            IIIIIIlI();
        }).bounds(10 + 64, i12, 64, 16).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12501)), button10 -> {
            IIIIIIII(1);
        }).bounds(10 + 132, i12, 78, 16).build());
        int i13 = this.height - 24;
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12502)), button11 -> {
            IIIIIlII();
        }).bounds(10, i13, 100, 18).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12503)), button12 -> {
            IIIIIllI();
        }).bounds(10 + 104, i13, 110, 18).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12504)), button13 -> {
            IIIIIlIl();
        }).bounds(10 + 220, i13, 80, 18).build());
        addRenderableWidget(Button.builder(Component.literal(NativeEngine.s(12505)), button14 -> {
            onClose();
        }).bounds(this.width - 70, i13, 60, 18).build());
    }

    private lIIIlIIIIIlIIIllIllllllI IIIIIIII() {
        if (this.IIIIIIII.isEmpty()) {
            this.IIIIIIII.add(new lIIIlIIIIIlIIIllIllllllI(NativeEngine.s(12487), NativeEngine.s(12488)));
        }
        if (this.f252IIIIIIII < 0 || this.f252IIIIIIII >= this.IIIIIIII.size()) {
            this.f252IIIIIIII = 0;
        }
        return this.IIIIIIII.get(this.f252IIIIIIII);
    }

    private void IIIIIIII(String str) {
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        if (liiiliiiiiliiillilllllliIIIIIIII != null) {
            liiiliiiiiliiillilllllliIIIIIIII.IIIIIIIl = str;
            if (this.IIIIIIIl != null) {
                this.IIIIIIIl.setValue(str);
            }
        }
    }

    private void IIIIIIII(llIlIllIIIlllIIIIllIllIl llililliiillliiiillillil) {
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        if (liiiliiiiiliiillilllllliIIIIIIII != null) {
            liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII = llililliiillliiiillillil;
            m267IIIIIIII();
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private void m267IIIIIIII() {
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        if (liiiliiiiiliiillilllllliIIIIIIII == null) {
            return;
        }
        this.f254IIIIIIII.setMessage(Component.literal((liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII == llIlIllIIIlllIIIIllIllIl.IIIIIIII ? NativeEngine.s(12506) : NativeEngine.s(12507)) + "CUBE"));
        this.f255IIIIIIIl.setMessage(Component.literal((liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII == llIlIllIIIlllIIIIllIllIl.IIIIIIIl ? NativeEngine.s(12506) : NativeEngine.s(12507)) + "FULL"));
        this.IIIIIIlI.setMessage(Component.literal((liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII == llIlIllIIIlllIIIIllIllIl.IIIIIIlI ? NativeEngine.s(12506) : NativeEngine.s(12507)) + "FIXED"));
        boolean z = liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII == llIlIllIIIlllIIIIllIllIl.IIIIIIlI;
        this.f256IIIIIIII.active = z;
        this.f257IIIIIIIl.active = z;
        this.f258IIIIIIlI.active = z;
        this.IIIIIIll.active = z;
    }

    private void IIIIIIIl() {
        int size = this.IIIIIIII.size() + 1;
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllli = new lIIIlIIIIIlIIIllIllllllI("layer_" + size, NativeEngine.s(12508));
        liiiliiiiiliiillilllllli.f273IIIIIIll = size - 1;
        this.IIIIIIII.add(liiiliiiiiliiillilllllli);
        this.f252IIIIIIII = this.IIIIIIII.size() - 1;
        IIIIIIll();
    }

    private void IIIIIIlI() {
        if (this.IIIIIIII.size() > 1) {
            this.IIIIIIII.remove(this.f252IIIIIIII);
            this.f252IIIIIIII = Math.max(0, this.f252IIIIIIII - 1);
            IIIIIIll();
        }
    }

    private void IIIIIIII(int i) {
        if (this.IIIIIIII.isEmpty()) {
            return;
        }
        this.f252IIIIIIII = ((this.f252IIIIIIII + i) + this.IIIIIIII.size()) % this.IIIIIIII.size();
        IIIIIIll();
    }

    private void IIIIIIll() {
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        if (liiiliiiiiliiillilllllliIIIIIIII == null) {
            return;
        }
        if (this.f253IIIIIIII != null) {
            this.f253IIIIIIII.setValue(liiiliiiiiliiillilllllliIIIIIIII.IIIIIIII);
        }
        if (this.IIIIIIIl != null) {
            this.IIIIIIIl.setValue(liiiliiiiiliiillilllllliIIIIIIII.IIIIIIIl);
        }
        if (this.f256IIIIIIII != null) {
            this.f256IIIIIIII.setPublicValue((((double) liiiliiiiiliiillilllllliIIIIIIII.f268IIIIIIII) + 300.0d) / 600.0d);
        }
        if (this.f257IIIIIIIl != null) {
            this.f257IIIIIIIl.setPublicValue((((double) liiiliiiiiliiillilllllliIIIIIIII.f269IIIIIIIl) + 300.0d) / 600.0d);
        }
        if (this.f258IIIIIIlI != null) {
            this.f258IIIIIIlI.setPublicValue((((double) liiiliiiiiliiillilllllliIIIIIIII.IIIIIIlI) - 16.0d) / 496.0d);
        }
        if (this.IIIIIIll != null) {
            this.IIIIIIll.setPublicValue((((double) liiiliiiiiliiillilllllliIIIIIIII.IIIIIIll) - 16.0d) / 496.0d);
        }
        if (this.IIIIIlII != null) {
            this.IIIIIlII.setPublicValue(liiiliiiiiliiillilllllliIIIIIIII.IIIIIlII);
        }
        if (this.IIIIIlIl != null) {
            this.IIIIIlIl.setPublicValue(((double) liiiliiiiiliiillilllllliIIIIIIII.f271IIIIIIIl) / 60.0d);
        }
        if (this.IIIIIllI != null) {
            this.IIIIIllI.setPublicValue(((double) liiiliiiiiliiillilllllliIIIIIIII.f272IIIIIIlI) / 60.0d);
        }
        if (this.IIIIIlll != null) {
            this.IIIIIlll.setPublicValue(((double) liiiliiiiiliiillilllllliIIIIIIII.f273IIIIIIll) / 10.0d);
        }
        m267IIIIIIII();
    }

    private void IIIIIlII() {
        for (lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllli : this.IIIIIIII) {
            IIIlIIlllllllIlIlIllllll.IIIIIIII().IIIIIIII(liiiliiiiiliiillilllllli.IIIIIIII, liiiliiiiiliiillilllllli.IIIIIIIl, liiiliiiiiliiillilllllli.f267IIIIIIII, liiiliiiiiliiillilllllli.f268IIIIIIII, liiiliiiiiliiillilllllli.f269IIIIIIIl, liiiliiiiiliiillilllllli.IIIIIIlI, liiiliiiiiliiillilllllli.IIIIIIll, liiiliiiiiliiillilllllli.IIIIIlII, liiiliiiiiliiillilllllli.f270IIIIIIII, liiiliiiiiliiillilllllli.f271IIIIIIIl, liiiliiiiiliiillilllllli.f272IIIIIIlI, liiiliiiiiliiillilllllli.f273IIIIIIll);
        }
        IIIIIIIl("§aПрименено на экран! (" + this.IIIIIIII.size() + " слоев)");
    }

    private void IIIIIlIl() {
        IIIlIIlllllllIlIlIllllll.IIIIIIII().IIIIIIII(10);
        IIIIIIIl(NativeEngine.s(12509));
    }

    private void IIIIIllI() {
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        if (liiiliiiiiliiillilllllliIIIIIIII == null) {
            return;
        }
        String str = liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII == llIlIllIIIlllIIIIllIllIl.IIIIIIlI ? String.format(NativeEngine.s(12510), liiiliiiiiliiillilllllliIIIIIIII.IIIIIIIl, Float.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f268IIIIIIII), Float.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f269IIIIIIIl), Float.valueOf(liiiliiiiiliiillilllllliIIIIIIII.IIIIIIlI), Float.valueOf(liiiliiiiiliiillilllllliIIIIIIII.IIIIIIll), Float.valueOf(liiiliiiiiliiillilllllliIIIIIIII.IIIIIlII), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f270IIIIIIII), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f271IIIIIIIl), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f272IIIIIIlI), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f273IIIIIIll), liiiliiiiiliiillilllllliIIIIIIII.IIIIIIII) : String.format(NativeEngine.s(12511), liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII.name().toLowerCase(), liiiliiiiiliiillilllllliIIIIIIII.IIIIIIIl, Float.valueOf(liiiliiiiiliiillilllllliIIIIIIII.IIIIIlII), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f270IIIIIIII), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f271IIIIIIIl), Integer.valueOf(liiiliiiiiliiillilllllliIIIIIIII.f272IIIIIIlI), liiiliiiiiliiillilllllliIIIIIIII.IIIIIIII);
        if (this.minecraft == null || this.minecraft.keyboardHandler == null) {
            return;
        }
        this.minecraft.keyboardHandler.setClipboard(str);
        IIIIIIIl(NativeEngine.s(12512));
    }

    private void IIIIIIIl(String str) {
        this.f264IIIIIIII = str;
        this.f265IIIIIIIl = 60;
    }

    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean z) {
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII;
        if (mouseButtonEvent.button() == 0) {
            double dX = mouseButtonEvent.x();
            double dY = mouseButtonEvent.y();
            if (dX >= 230 && dX <= this.width && dY >= 10.0d && dY <= this.height - 30 && (liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII()) != null && liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII == llIlIllIIIlllIIIIllIllIl.IIIIIIlI) {
                this.f259IIIIIIII = true;
                this.f260IIIIIIII = dX;
                this.f261IIIIIIIl = dY;
                this.f262IIIIIIII = liiiliiiiiliiillilllllliIIIIIIII.f268IIIIIIII;
                this.f263IIIIIIIl = liiiliiiiiliiillilllllliIIIIIIII.f269IIIIIIIl;
            }
        }
        return super.mouseClicked(mouseButtonEvent, z);
    }

    public boolean mouseDragged(MouseButtonEvent mouseButtonEvent, double d, double d2) {
        if (!this.f259IIIIIIII) {
            return super.mouseDragged(mouseButtonEvent, d, d2);
        }
        lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllliIIIIIIII = IIIIIIII();
        if (liiiliiiiiliiillilllllliIIIIIIII == null || liiiliiiiiliiillilllllliIIIIIIII.f267IIIIIIII != llIlIllIIIlllIIIIllIllIl.IIIIIIlI) {
            return true;
        }
        double dX = mouseButtonEvent.x();
        double dY = mouseButtonEvent.y();
        double d3 = dX - this.f260IIIIIIII;
        double d4 = dY - this.f261IIIIIIIl;
        liiiliiiiiliiillilllllliIIIIIIII.f268IIIIIIII = Mth.clamp(this.f262IIIIIIII + ((float) d3), -300.0f, 300.0f);
        liiiliiiiiliiillilllllliIIIIIIII.f269IIIIIIIl = Mth.clamp(this.f263IIIIIIIl + ((float) d4), -300.0f, 300.0f);
        if (this.f256IIIIIIII != null) {
            this.f256IIIIIIII.setPublicValue((((double) liiiliiiiiliiillilllllliIIIIIIII.f268IIIIIIII) + 300.0d) / 600.0d);
        }
        if (this.f257IIIIIIIl == null) {
            return true;
        }
        this.f257IIIIIIIl.setPublicValue((((double) liiiliiiiiliiillilllllliIIIIIIII.f269IIIIIIIl) + 300.0d) / 600.0d);
        return true;
    }

    public boolean mouseReleased(MouseButtonEvent mouseButtonEvent) {
        if (mouseButtonEvent.button() == 0) {
            this.f259IIIIIIII = false;
        }
        return super.mouseReleased(mouseButtonEvent);
    }

    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i2, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        extractBackground(guiGraphicsExtractor, i, i2, f);
        guiGraphicsExtractor.fill(5, 5, 220 + 5, this.height - 5, -586018282);
        guiGraphicsExtractor.outline(5, 5, 220, this.height - 10, -12961206);
        int i3 = 220 + 15;
        int i4 = (this.width - i3) - 10;
        int i5 = this.height - 40;
        guiGraphicsExtractor.fill(i3, 10, i3 + i4, 10 + i5, -1442182640);
        guiGraphicsExtractor.outline(i3, 10, i4, i5, -14013896);
        int i6 = i3 + (i4 / 2);
        int i7 = 10 + (i5 / 2);
        guiGraphicsExtractor.fill(i6 - 12, i7, i6 + 12, i7 + 1, 1728053247);
        guiGraphicsExtractor.fill(i6, i7 - 12, i6 + 1, i7 + 12, 1728053247);
        for (int i8 = 0; i8 < this.IIIIIIII.size(); i8++) {
            lIIIlIIIIIlIIIllIllllllI liiiliiiiiliiillilllllli = this.IIIIIIII.get(i8);
            Identifier identifierIIIIIIII = llIlIllIIllllllIIIIIlIIl.IIIIIIII(liiiliiiiiliiillilllllli.IIIIIIIl);
            switch (liiiliiiiiliiillilllllli.f267IIIIIIII) {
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
                    f4 = liiiliiiiiliiillilllllli.IIIIIIlI;
                    f5 = liiiliiiiiliiillilllllli.IIIIIIll;
                    f2 = (i6 + liiiliiiiiliiillilllllli.f268IIIIIIII) - (f4 / 2.0f);
                    f3 = (i7 + liiiliiiiiliiillilllllli.f269IIIIIIIl) - (f5 / 2.0f);
                    break;
                default:
                    f2 = i6;
                    f3 = i7;
                    f4 = 64.0f;
                    f5 = 64.0f;
                    break;
            }
            guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, identifierIIIIIIII, Math.round(f2), Math.round(f3), 0.0f, 0.0f, Math.round(f4), Math.round(f5), Math.round(f4), Math.round(f5), ARGB.colorFromFloat(liiiliiiiiliiillilllllli.IIIIIlII, 1.0f, 1.0f, 1.0f));
            if (i8 == this.f252IIIIIIII) {
                guiGraphicsExtractor.outline(Math.round(f2) - 1, Math.round(f3) - 1, Math.round(f4) + 2, Math.round(f5) + 2, -16711766);
            }
        }
        guiGraphicsExtractor.text(this.font, Component.literal(NativeEngine.s(12513)), 12, 12, 16777215, true);
        guiGraphicsExtractor.text(this.font, Component.literal(NativeEngine.s(12514)), 12, 30, 11184810, false);
        guiGraphicsExtractor.text(this.font, Component.literal("Слой " + (this.f252IIIIIIII + 1) + "/" + this.IIIIIIII.size()), 150, 12, 8956671, false);
        guiGraphicsExtractor.text(this.font, Component.literal(NativeEngine.s(12515)), i3 + 6, 10 + 6, 11184810, false);
        if (this.f265IIIIIIIl > 0 && !this.f264IIIIIIII.isEmpty()) {
            this.f265IIIIIIIl--;
            guiGraphicsExtractor.text(this.font, Component.literal(this.f264IIIIIIII), i3 + 6, (10 + i5) - 14, 16777215, true);
        }
        super.extractRenderState(guiGraphicsExtractor, i, i2, f);
    }

    public void onClose() {
        super.onClose();
        IIlIlIIllIllIlIIIlIlIIlI.IIIIIIll();
    }

    public boolean isPauseScreen() {
        return false;
    }
}
