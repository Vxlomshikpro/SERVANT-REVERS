package ru.kameshekf.servantmod.v263.client.gui;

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
import ru.kameshekf.servantmod.v263.client.image.CustomImageManager;
import ru.kameshekf.servantmod.v263.client.image.DisplayMode;
import ru.kameshekf.servantmod.v263.client.image.TexturePathHelper;
import ru.kameshekf.servantmod.v263.client.security.ClientSecurityManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/gui/GuiConstructorScreen.class */
public class GuiConstructorScreen extends Screen {
    private final List<LayerConfig> layers;
    private int selectedLayerIndex;
    private EditBox idField;
    private EditBox textureField;
    private Button modeCubeBtn;
    private Button modeFullBtn;
    private Button modeFixedBtn;
    private CustomValueSlider xOffsetSlider;
    private CustomValueSlider yOffsetSlider;
    private CustomValueSlider widthSlider;
    private CustomValueSlider heightSlider;
    private CustomValueSlider alphaSlider;
    private CustomValueSlider fadeInSlider;
    private CustomValueSlider fadeOutSlider;
    private CustomValueSlider zIndexSlider;
    private boolean isDragging;
    private double dragStartX;
    private double dragStartY;
    private float initialOffsetX;
    private float initialOffsetY;
    private String statusMessage;
    private int statusMessageTicks;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/gui/GuiConstructorScreen$LayerConfig.class */
    public static class LayerConfig {
        public String id;
        public String texturePath;
        public DisplayMode mode = DisplayMode.FIXED;
        public float offsetX = 0.0f;
        public float offsetY = 0.0f;
        public float width = 96.0f;
        public float height = 96.0f;
        public float alpha = 1.0f;
        public int durationTicks = 0;
        public int fadeInTicks = 10;
        public int fadeOutTicks = 15;
        public int zIndex = 0;

        public LayerConfig(String str, String str2) {
            this.id = str;
            this.texturePath = str2;
        }
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/gui/GuiConstructorScreen$CustomValueSlider.class */
    public static class CustomValueSlider extends AbstractSliderButton {
        private final Consumer<Double> onValueChange;
        private final Function<Double, Component> messageProvider;

        public CustomValueSlider(int i, int i2, int i3, int i4, double d, Consumer<Double> consumer, Function<Double, Component> function) {
            super(i, i2, i3, i4, CommonComponents.EMPTY, d);
            this.onValueChange = consumer;
            this.messageProvider = function;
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
            if (this.messageProvider != null) {
                setMessage(this.messageProvider.apply(Double.valueOf(this.value)));
            }
        }

        protected void applyValue() {
            if (this.onValueChange != null) {
                this.onValueChange.accept(Double.valueOf(this.value));
            }
        }
    }

    public GuiConstructorScreen() {
        super(Component.literal("ServantMod GUI Constructor"));
        this.layers = new ArrayList();
        this.selectedLayerIndex = 0;
        this.isDragging = false;
        this.dragStartX = 0.0d;
        this.dragStartY = 0.0d;
        this.initialOffsetX = 0.0f;
        this.initialOffsetY = 0.0f;
        this.statusMessage = "";
        this.statusMessageTicks = 0;
        this.layers.add(new LayerConfig("layer_1", "minecraft:item/clock"));
    }

    protected void init() {
        if (!ClientSecurityManager.isGuiConstructorAuthorized()) {
            if (this.minecraft != null) {
                this.minecraft.setScreenAndShow((Screen) null);
                if (this.minecraft.player != null) {
                    this.minecraft.player.sendSystemMessage(Component.literal("§c[ServantMod] Ошибка: Доступ к Конструктору GUI не авторизован сервером!"));
                    return;
                }
                return;
            }
            return;
        }
        super.init();
        LayerConfig selectedLayer = getSelectedLayer();
        this.idField = new EditBox(this.font, 10 + 30, 26, 210 - 30, 16, Component.literal("ID"));
        this.idField.setValue(selectedLayer.id);
        this.idField.setResponder(str -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.id = str.trim();
            }
        });
        addRenderableWidget(this.idField);
        int i = 26 + 28;
        this.textureField = new EditBox(this.font, 10, i, 210, 16, Component.literal("Texture"));
        this.textureField.setMaxLength(256);
        this.textureField.setValue(selectedLayer.texturePath);
        this.textureField.setResponder(str2 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.texturePath = str2.trim();
            }
        });
        addRenderableWidget(this.textureField);
        int i2 = i + 20;
        int i3 = (210 - 6) / 4;
        addRenderableWidget(Button.builder(Component.literal("Clock"), button -> {
            setQuickTexture("minecraft:item/clock");
        }).bounds(10, i2, i3, 14).build());
        addRenderableWidget(Button.builder(Component.literal("Sword"), button2 -> {
            setQuickTexture("minecraft:item/diamond_sword");
        }).bounds(10 + i3 + 2, i2, i3, 14).build());
        addRenderableWidget(Button.builder(Component.literal("Book"), button3 -> {
            setQuickTexture("custom:misc/book");
        }).bounds(10 + ((i3 + 2) * 2), i2, i3, 14).build());
        addRenderableWidget(Button.builder(Component.literal("Photo"), button4 -> {
            setQuickTexture("custom:photo");
        }).bounds(10 + ((i3 + 2) * 3), i2, i3, 14).build());
        int i4 = i2 + 24;
        int i5 = (210 - 4) / 3;
        this.modeCubeBtn = Button.builder(Component.literal("CUBE"), button5 -> {
            setMode(DisplayMode.CUBE);
        }).bounds(10, i4, i5, 16).build();
        this.modeFullBtn = Button.builder(Component.literal("FULL"), button6 -> {
            setMode(DisplayMode.FULL);
        }).bounds(10 + i5 + 2, i4, i5, 16).build();
        this.modeFixedBtn = Button.builder(Component.literal("FIXED"), button7 -> {
            setMode(DisplayMode.FIXED);
        }).bounds(10 + ((i5 + 2) * 2), i4, i5, 16).build();
        addRenderableWidget(this.modeCubeBtn);
        addRenderableWidget(this.modeFullBtn);
        addRenderableWidget(this.modeFixedBtn);
        updateModeButtons();
        int i6 = i4 + 22;
        this.xOffsetSlider = new CustomValueSlider(10, i6, 210, 16, (((double) selectedLayer.offsetX) + 300.0d) / 600.0d, d -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.offsetX = Math.round((d.doubleValue() * 600.0d) - 300.0d);
            }
        }, d2 -> {
            return Component.literal("X Offset: " + ((int) Math.round((d2.doubleValue() * 600.0d) - 300.0d)) + " px");
        });
        addRenderableWidget(this.xOffsetSlider);
        int i7 = i6 + 20;
        this.yOffsetSlider = new CustomValueSlider(10, i7, 210, 16, (((double) selectedLayer.offsetY) + 300.0d) / 600.0d, d3 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.offsetY = Math.round((d3.doubleValue() * 600.0d) - 300.0d);
            }
        }, d4 -> {
            return Component.literal("Y Offset: " + ((int) Math.round((d4.doubleValue() * 600.0d) - 300.0d)) + " px");
        });
        addRenderableWidget(this.yOffsetSlider);
        int i8 = i7 + 20;
        this.widthSlider = new CustomValueSlider(10, i8, (210 / 2) - 2, 16, (((double) selectedLayer.width) - 16.0d) / 496.0d, d5 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.width = Math.round((d5.doubleValue() * 496.0d) + 16.0d);
            }
        }, d6 -> {
            return Component.literal("W: " + ((int) Math.round((d6.doubleValue() * 496.0d) + 16.0d)));
        });
        addRenderableWidget(this.widthSlider);
        this.heightSlider = new CustomValueSlider(10 + (210 / 2) + 2, i8, (210 / 2) - 2, 16, (((double) selectedLayer.height) - 16.0d) / 496.0d, d7 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.height = Math.round((d7.doubleValue() * 496.0d) + 16.0d);
            }
        }, d8 -> {
            return Component.literal("H: " + ((int) Math.round((d8.doubleValue() * 496.0d) + 16.0d)));
        });
        addRenderableWidget(this.heightSlider);
        int i9 = i8 + 22;
        this.alphaSlider = new CustomValueSlider(10, i9, 210, 16, selectedLayer.alpha, d9 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.alpha = d9.floatValue();
            }
        }, d10 -> {
            return Component.literal("Прозрачность: " + ((int) Math.round(d10.doubleValue() * 100.0d)) + "%");
        });
        addRenderableWidget(this.alphaSlider);
        int i10 = i9 + 20;
        this.fadeInSlider = new CustomValueSlider(10, i10, (210 / 2) - 2, 16, ((double) selectedLayer.fadeInTicks) / 60.0d, d11 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.fadeInTicks = (int) Math.round(d11.doubleValue() * 60.0d);
            }
        }, d12 -> {
            return Component.literal("FadeIn: " + ((int) Math.round(d12.doubleValue() * 60.0d)) + "т");
        });
        addRenderableWidget(this.fadeInSlider);
        this.fadeOutSlider = new CustomValueSlider(10 + (210 / 2) + 2, i10, (210 / 2) - 2, 16, ((double) selectedLayer.fadeOutTicks) / 60.0d, d13 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.fadeOutTicks = (int) Math.round(d13.doubleValue() * 60.0d);
            }
        }, d14 -> {
            return Component.literal("FadeOut: " + ((int) Math.round(d14.doubleValue() * 60.0d)) + "т");
        });
        addRenderableWidget(this.fadeOutSlider);
        int i11 = i10 + 20;
        this.zIndexSlider = new CustomValueSlider(10, i11, 210, 16, ((double) selectedLayer.zIndex) / 10.0d, d15 -> {
            LayerConfig selectedLayer2 = getSelectedLayer();
            if (selectedLayer2 != null) {
                selectedLayer2.zIndex = (int) Math.round(d15.doubleValue() * 10.0d);
            }
        }, d16 -> {
            return Component.literal("Z-Index (Слой): " + ((int) Math.round(d16.doubleValue() * 10.0d)));
        });
        addRenderableWidget(this.zIndexSlider);
        int i12 = i11 + 24;
        addRenderableWidget(Button.builder(Component.literal("+ Слой"), button8 -> {
            addLayer();
        }).bounds(10, i12, 60, 16).build());
        addRenderableWidget(Button.builder(Component.literal("- Удалить"), button9 -> {
            removeLayer();
        }).bounds(10 + 64, i12, 64, 16).build());
        addRenderableWidget(Button.builder(Component.literal("След. слой"), button10 -> {
            switchLayer(1);
        }).bounds(10 + 132, i12, 78, 16).build());
        int i13 = this.height - 24;
        addRenderableWidget(Button.builder(Component.literal("§aПрименить в игре"), button11 -> {
            applyToGame();
        }).bounds(10, i13, 100, 18).build());
        addRenderableWidget(Button.builder(Component.literal("§eКопировать команду"), button12 -> {
            copyCommandToClipboard();
        }).bounds(10 + 104, i13, 110, 18).build());
        addRenderableWidget(Button.builder(Component.literal("§cОчистить всё"), button13 -> {
            clearGameImages();
        }).bounds(10 + 220, i13, 80, 18).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), button14 -> {
            onClose();
        }).bounds(this.width - 70, i13, 60, 18).build());
    }

    private LayerConfig getSelectedLayer() {
        if (this.layers.isEmpty()) {
            this.layers.add(new LayerConfig("layer_1", "minecraft:item/clock"));
        }
        if (this.selectedLayerIndex < 0 || this.selectedLayerIndex >= this.layers.size()) {
            this.selectedLayerIndex = 0;
        }
        return this.layers.get(this.selectedLayerIndex);
    }

    private void setQuickTexture(String str) {
        LayerConfig selectedLayer = getSelectedLayer();
        if (selectedLayer != null) {
            selectedLayer.texturePath = str;
            if (this.textureField != null) {
                this.textureField.setValue(str);
            }
        }
    }

    private void setMode(DisplayMode displayMode) {
        LayerConfig selectedLayer = getSelectedLayer();
        if (selectedLayer != null) {
            selectedLayer.mode = displayMode;
            updateModeButtons();
        }
    }

    private void updateModeButtons() {
        LayerConfig selectedLayer = getSelectedLayer();
        if (selectedLayer == null) {
            return;
        }
        this.modeCubeBtn.setMessage(Component.literal((selectedLayer.mode == DisplayMode.CUBE ? "§a§l" : "§7") + "CUBE"));
        this.modeFullBtn.setMessage(Component.literal((selectedLayer.mode == DisplayMode.FULL ? "§a§l" : "§7") + "FULL"));
        this.modeFixedBtn.setMessage(Component.literal((selectedLayer.mode == DisplayMode.FIXED ? "§a§l" : "§7") + "FIXED"));
        boolean z = selectedLayer.mode == DisplayMode.FIXED;
        this.xOffsetSlider.active = z;
        this.yOffsetSlider.active = z;
        this.widthSlider.active = z;
        this.heightSlider.active = z;
    }

    private void addLayer() {
        int size = this.layers.size() + 1;
        LayerConfig layerConfig = new LayerConfig("layer_" + size, "minecraft:item/diamond_sword");
        layerConfig.zIndex = size - 1;
        this.layers.add(layerConfig);
        this.selectedLayerIndex = this.layers.size() - 1;
        refreshWidgetsForSelectedLayer();
    }

    private void removeLayer() {
        if (this.layers.size() > 1) {
            this.layers.remove(this.selectedLayerIndex);
            this.selectedLayerIndex = Math.max(0, this.selectedLayerIndex - 1);
            refreshWidgetsForSelectedLayer();
        }
    }

    private void switchLayer(int i) {
        if (this.layers.isEmpty()) {
            return;
        }
        this.selectedLayerIndex = ((this.selectedLayerIndex + i) + this.layers.size()) % this.layers.size();
        refreshWidgetsForSelectedLayer();
    }

    private void refreshWidgetsForSelectedLayer() {
        LayerConfig selectedLayer = getSelectedLayer();
        if (selectedLayer == null) {
            return;
        }
        if (this.idField != null) {
            this.idField.setValue(selectedLayer.id);
        }
        if (this.textureField != null) {
            this.textureField.setValue(selectedLayer.texturePath);
        }
        if (this.xOffsetSlider != null) {
            this.xOffsetSlider.setPublicValue((((double) selectedLayer.offsetX) + 300.0d) / 600.0d);
        }
        if (this.yOffsetSlider != null) {
            this.yOffsetSlider.setPublicValue((((double) selectedLayer.offsetY) + 300.0d) / 600.0d);
        }
        if (this.widthSlider != null) {
            this.widthSlider.setPublicValue((((double) selectedLayer.width) - 16.0d) / 496.0d);
        }
        if (this.heightSlider != null) {
            this.heightSlider.setPublicValue((((double) selectedLayer.height) - 16.0d) / 496.0d);
        }
        if (this.alphaSlider != null) {
            this.alphaSlider.setPublicValue(selectedLayer.alpha);
        }
        if (this.fadeInSlider != null) {
            this.fadeInSlider.setPublicValue(((double) selectedLayer.fadeInTicks) / 60.0d);
        }
        if (this.fadeOutSlider != null) {
            this.fadeOutSlider.setPublicValue(((double) selectedLayer.fadeOutTicks) / 60.0d);
        }
        if (this.zIndexSlider != null) {
            this.zIndexSlider.setPublicValue(((double) selectedLayer.zIndex) / 10.0d);
        }
        updateModeButtons();
    }

    private void applyToGame() {
        for (LayerConfig layerConfig : this.layers) {
            CustomImageManager.getInstance().showImage(layerConfig.id, layerConfig.texturePath, layerConfig.mode, layerConfig.offsetX, layerConfig.offsetY, layerConfig.width, layerConfig.height, layerConfig.alpha, layerConfig.durationTicks, layerConfig.fadeInTicks, layerConfig.fadeOutTicks, layerConfig.zIndex);
        }
        setStatus("§aПрименено на экран! (" + this.layers.size() + " слоев)");
    }

    private void clearGameImages() {
        CustomImageManager.getInstance().clearAll(10);
        setStatus("§eВсе экранные изображения очищены.");
    }

    private void copyCommandToClipboard() {
        String str;
        LayerConfig selectedLayer = getSelectedLayer();
        if (selectedLayer == null) {
            return;
        }
        if (selectedLayer.mode == DisplayMode.FIXED) {
            str = String.format("/servant png @a fixed %s %.0f %.0f %.0f %.0f %.2f %d %d %d %d %s", selectedLayer.texturePath, Float.valueOf(selectedLayer.offsetX), Float.valueOf(selectedLayer.offsetY), Float.valueOf(selectedLayer.width), Float.valueOf(selectedLayer.height), Float.valueOf(selectedLayer.alpha), Integer.valueOf(selectedLayer.durationTicks), Integer.valueOf(selectedLayer.fadeInTicks), Integer.valueOf(selectedLayer.fadeOutTicks), Integer.valueOf(selectedLayer.zIndex), selectedLayer.id);
        } else {
            str = String.format("/servant png @a %s %s %.2f %d %d %d %s", selectedLayer.mode.name().toLowerCase(), selectedLayer.texturePath, Float.valueOf(selectedLayer.alpha), Integer.valueOf(selectedLayer.durationTicks), Integer.valueOf(selectedLayer.fadeInTicks), Integer.valueOf(selectedLayer.fadeOutTicks), selectedLayer.id);
        }
        if (this.minecraft != null && this.minecraft.keyboardHandler != null) {
            this.minecraft.keyboardHandler.setClipboard(str);
            setStatus("§aКоманда скопирована в буфер обмена!");
        }
    }

    private void setStatus(String str) {
        this.statusMessage = str;
        this.statusMessageTicks = 60;
    }

    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean z) {
        LayerConfig selectedLayer;
        if (mouseButtonEvent.button() == 0) {
            double dX = mouseButtonEvent.x();
            double dY = mouseButtonEvent.y();
            if (dX >= 230 && dX <= this.width && dY >= 10.0d && dY <= this.height - 30 && (selectedLayer = getSelectedLayer()) != null && selectedLayer.mode == DisplayMode.FIXED) {
                this.isDragging = true;
                this.dragStartX = dX;
                this.dragStartY = dY;
                this.initialOffsetX = selectedLayer.offsetX;
                this.initialOffsetY = selectedLayer.offsetY;
            }
        }
        return super.mouseClicked(mouseButtonEvent, z);
    }

    public boolean mouseDragged(MouseButtonEvent mouseButtonEvent, double d, double d2) {
        if (this.isDragging) {
            LayerConfig selectedLayer = getSelectedLayer();
            if (selectedLayer != null && selectedLayer.mode == DisplayMode.FIXED) {
                double dX = mouseButtonEvent.x();
                double dY = mouseButtonEvent.y();
                double d3 = dX - this.dragStartX;
                double d4 = dY - this.dragStartY;
                selectedLayer.offsetX = Mth.clamp(this.initialOffsetX + ((float) d3), -300.0f, 300.0f);
                selectedLayer.offsetY = Mth.clamp(this.initialOffsetY + ((float) d4), -300.0f, 300.0f);
                if (this.xOffsetSlider != null) {
                    this.xOffsetSlider.setPublicValue((((double) selectedLayer.offsetX) + 300.0d) / 600.0d);
                }
                if (this.yOffsetSlider != null) {
                    this.yOffsetSlider.setPublicValue((((double) selectedLayer.offsetY) + 300.0d) / 600.0d);
                    return true;
                }
                return true;
            }
            return true;
        }
        return super.mouseDragged(mouseButtonEvent, d, d2);
    }

    public boolean mouseReleased(MouseButtonEvent mouseButtonEvent) {
        if (mouseButtonEvent.button() == 0) {
            this.isDragging = false;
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
        for (int i8 = 0; i8 < this.layers.size(); i8++) {
            LayerConfig layerConfig = this.layers.get(i8);
            Identifier texture = TexturePathHelper.parseTexture(layerConfig.texturePath);
            switch (layerConfig.mode) {
                case CUBE:
                    f5 = i5 * 0.85f;
                    f4 = f5;
                    f2 = i6 - (f4 / 2.0f);
                    f3 = i7 - (f5 / 2.0f);
                    break;
                case FULL:
                    f4 = i4 * 0.85f;
                    f5 = f4;
                    f2 = i6 - (f4 / 2.0f);
                    f3 = i7 - (f5 / 2.0f);
                    break;
                case FIXED:
                    f4 = layerConfig.width;
                    f5 = layerConfig.height;
                    f2 = (i6 + layerConfig.offsetX) - (f4 / 2.0f);
                    f3 = (i7 + layerConfig.offsetY) - (f5 / 2.0f);
                    break;
                default:
                    f2 = i6;
                    f3 = i7;
                    f4 = 64.0f;
                    f5 = 64.0f;
                    break;
            }
            guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, texture, Math.round(f2), Math.round(f3), 0.0f, 0.0f, Math.round(f4), Math.round(f5), Math.round(f4), Math.round(f5), ARGB.colorFromFloat(layerConfig.alpha, 1.0f, 1.0f, 1.0f));
            if (i8 == this.selectedLayerIndex) {
                guiGraphicsExtractor.outline(Math.round(f2) - 1, Math.round(f3) - 1, Math.round(f4) + 2, Math.round(f5) + 2, -16711766);
            }
        }
        guiGraphicsExtractor.text(this.font, Component.literal("§6§lGUI CONSTRUCTOR"), 12, 12, 16777215, true);
        guiGraphicsExtractor.text(this.font, Component.literal("ID:"), 12, 30, 11184810, false);
        guiGraphicsExtractor.text(this.font, Component.literal("Слой " + (this.selectedLayerIndex + 1) + "/" + this.layers.size()), 150, 12, 8956671, false);
        guiGraphicsExtractor.text(this.font, Component.literal("§7[ Холст предпросмотра ] §8(Перетаскивайте мышью в режиме FIXED)"), i3 + 6, 10 + 6, 11184810, false);
        if (this.statusMessageTicks > 0 && !this.statusMessage.isEmpty()) {
            this.statusMessageTicks--;
            guiGraphicsExtractor.text(this.font, Component.literal(this.statusMessage), i3 + 6, (10 + i5) - 14, 16777215, true);
        }
        super.extractRenderState(guiGraphicsExtractor, i, i2, f);
    }

    public void onClose() {
        super.onClose();
        ClientSecurityManager.invalidateGuiConstructorSession();
    }

    public boolean isPauseScreen() {
        return false;
    }
}
