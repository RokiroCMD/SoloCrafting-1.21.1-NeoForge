package net.rokiro.solocrafting.client.hud.component;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.rokiro.solocrafting.client.registry.ModShaders;
import net.rokiro.solocrafting.common.utils.ColorUtils;
import net.rokiro.solocrafting.common.utils.TextUtils;
import org.joml.Matrix4f;

public class ProgressBarComponent {

    int width;
    int height;
    int borderThickness = 3;
    int value = 0;
    int max = 10;
    float progress = 1f;
    float newProgress = 0f;
    long startTime;
    float time = 0f;
    float animationDuration = 0.5f;
    boolean isOnAnimation = false;
    ORIENTATION orientation;
    float[] color;
    int textColor;
    Component textValue;


    public ProgressBarComponent(int width, int height, int max, int color, ORIENTATION orientation) {
        this.width = width;
        this.height = height;
        changeValueMax(max, max);
        this.color = ColorUtils.extractARGB(color);
        this.textColor = ColorUtils.darken(color, 0.45f);
        this.orientation = orientation;
        startTime = System.currentTimeMillis();
    }

    public void render(GuiGraphics context, float delta, float xPosition, float yPosition) {
        if (isOnAnimation) {
            time = (System.currentTimeMillis() - startTime) / 1000f;
            if (time >= animationDuration) {
                time = animationDuration;
                progress = newProgress;
                newProgress = progress;
                isOnAnimation = false;
            }
        }
        RenderSystem.disableDepthTest();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        Matrix4f matrix = context.pose().last().pose();
        drawBack(matrix, xPosition, yPosition);
        drawInnerBar(matrix, xPosition, yPosition);
        drawDeco(matrix, xPosition, yPosition);

        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();

        drawInnerText(context, xPosition, yPosition - height / 2f + 1);
    }

    private void setSimpleProgressBarShader() {
        ShaderInstance shader = ModShaders.getProgressBarShader();
        RenderSystem.setShader(ModShaders::getProgressBarShader);
        if (shader != null) {
            shader.getUniform("ProgressColor").set(color[1], color[2], color[3]);
            shader.getUniform("Progress").set(progress);
            shader.getUniform("NewProgress").set(newProgress);
            shader.getUniform("BorderThicknes").set(isOnAnimation ? Math.abs(newProgress - progress) : 0.0f);
            shader.getUniform("AnimationTime").set(time);
            shader.getUniform("AnimationDuration").set(animationDuration);
            shader.getUniform("BackColor").set(0.106f, 0.118f, 0.22f);
        }
    }

    private void setMiddleProgressBarShader() {
        ShaderInstance shader = ModShaders.getMiddleProgressBarShader();
        RenderSystem.setShader(ModShaders::getMiddleProgressBarShader);
        if (shader != null) {
            shader.getUniform("ProgressColor").set(color[1], color[2], color[3]);
            shader.getUniform("Progress").set(progress);
            shader.getUniform("NewProgress").set(newProgress);
            shader.getUniform("BorderThicknes").set(isOnAnimation ? 0.04f : 0.0f);
            shader.getUniform("AnimationTime").set(time);
            shader.getUniform("AnimationDuration").set(animationDuration);
            shader.getUniform("BackColor").set(0.106f, 0.118f, 0.22f);
        }
    }

    private void drawBack(Matrix4f matrix, float x, float y) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);

        switch (orientation) {
            case LEFT -> {
                buffer.addVertex(matrix, x, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - width + 4, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - width, y, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - 4, y, 0f).setColor(0xFF222943);
            }
            case RIGHT -> {
                buffer.addVertex(matrix, x, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + width - 4, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + width, y, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + 4, y, 0f).setColor(0xFF222943);
            }
            case CENTER -> {
                buffer.addVertex(matrix, x - width, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + width, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + width - 4, y, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - width + 4, y, 0f).setColor(0xFF222943);
            }
        }

        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    private void drawInnerBar(Matrix4f matrix, float x, float y) {
        BufferBuilder buffer;

        switch (orientation) {
            case LEFT -> {
                setSimpleProgressBarShader();
                buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
                buffer.addVertex(matrix, x - borderThickness, y - height + borderThickness / 2f, 0f).setUv(0f, 1f);
                buffer.addVertex(matrix, x - width + 4 + borderThickness / 2f, y - height + borderThickness / 2f, 0f).setUv(1f, 1f);
                buffer.addVertex(matrix, x - width + borderThickness, y - borderThickness / 2f, 0f).setUv(1f, 0f);
                buffer.addVertex(matrix, x - 4 - borderThickness / 2f, y - borderThickness / 2f, 0f).setUv(0f, 0f);
            }
            case RIGHT -> {
                setSimpleProgressBarShader();
                buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
                buffer.addVertex(matrix, x + borderThickness, y - height + borderThickness / 2f, 0f).setUv(0f, 1f);
                buffer.addVertex(matrix, x + width - 4 - borderThickness / 2f, y - height + borderThickness / 2f, 0f).setUv(1f, 1f);
                buffer.addVertex(matrix, x + width - borderThickness, y - borderThickness / 2f, 0f).setUv(1f, 0f);
                buffer.addVertex(matrix, x + 4 + borderThickness / 2f, y - borderThickness / 2f, 0f).setUv(0f, 0f);
            }
            default -> { // CENTER
                setMiddleProgressBarShader();
                buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
                buffer.addVertex(matrix, x - width + borderThickness + 1, y - height + borderThickness / 2f, 0f).setUv(0f, 1f);
                buffer.addVertex(matrix, x + width - 2 - borderThickness / 2f, y - height + borderThickness / 2f, 0f).setUv(1f, 1f);
                buffer.addVertex(matrix, x + width - 2 - borderThickness, y - borderThickness / 2f, 0f).setUv(1f, 0f);
                buffer.addVertex(matrix, x - width + 4 + borderThickness / 2f, y - borderThickness / 2f, 0f).setUv(0f, 0f);
            }
        }

        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    private void drawDeco(Matrix4f matrix, float x, float y) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        int decoWidth = 6;

        BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);

        switch (orientation) {
            case LEFT -> {
                buffer.addVertex(matrix, x - 6, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - 6 - decoWidth + 4, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - 6 - decoWidth, y, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - 6 - 4, y, 0f).setColor(0xFF222943);
                BufferUploader.drawWithShader(buffer.buildOrThrow());
            }
            case RIGHT -> {
                buffer.addVertex(matrix, x + 6, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + 6 + decoWidth - 4, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + 6 + decoWidth, y, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x + 6 + 4, y, 0f).setColor(0xFF222943);
                BufferUploader.drawWithShader(buffer.buildOrThrow());
            }
            case CENTER -> {
                buffer.addVertex(matrix, x - width + 6, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - width + 6 + decoWidth - 4, y - height, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - width + 6 + decoWidth, y, 0f).setColor(0xFf222943);
                buffer.addVertex(matrix, x - width + 6 + 4, y, 0f).setColor(0xFF222943);
                BufferUploader.drawWithShader(buffer.buildOrThrow());

                RenderSystem.setShader(GameRenderer::getPositionColorShader);
                BufferBuilder buffer2 = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
                buffer2.addVertex(matrix, x + width - 6, y - height, 0f).setColor(0xFf222943);
                buffer2.addVertex(matrix, x + width - 6 - decoWidth + 4, y - height, 0f).setColor(0xFf222943);
                buffer2.addVertex(matrix, x + width - 6 - decoWidth, y, 0f).setColor(0xFf222943);
                buffer2.addVertex(matrix, x + width - 6 - 4, y, 0f).setColor(0xFF222943);
                BufferUploader.drawWithShader(buffer2.buildOrThrow());
            }
        }
    }

    private void drawInnerText(GuiGraphics context, float xPosition, float yPosition) {
        switch (orientation) {
            case LEFT -> {
                float x = xPosition - width + borderThickness + 3;
                TextUtils.renderTextFlex(context, textValue, x, yPosition, 0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.LEFT, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE, 0xFFFFFFFF);
            }
            case RIGHT -> {
                float x = xPosition + width - borderThickness - 2;
                TextUtils.renderTextFlex(context, textValue, x, yPosition, 0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.RIGHT, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE, 0xFFFFFFFF);
            }
            default -> {}
        }
    }

    public void changeValue(int newValue) {
        startTime = System.currentTimeMillis();
        if (isOnAnimation) {
            progress = (float) (progress - (progress - newProgress) * Math.abs(Math.sin((time * (Math.PI / 2.0) / animationDuration))));
        }
        value = Math.max(0, Math.min(max, newValue));
        newProgress = (float) value / max;
        isOnAnimation = true;

        Component valueTxt = Component.literal(String.valueOf(TextUtils.formatNumber(value)))
                .setStyle(Style.EMPTY.withColor(0xFFFFFFFF).withBold(true));
        Component maxTxt = Component.literal("/" + TextUtils.formatNumber(max))
                .setStyle(Style.EMPTY.withColor(textColor));

        textValue = Component.literal("").append(valueTxt).append(maxTxt);
    }

    public void changeMax(int max) {
        this.max = max;
        changeValue(value);
    }

    public void changeValueMax(int newValue, int newMax) {
        this.max = newMax;
        changeValue(newValue);
    }

    public void incrementValue(int increment) {
        changeValue(value + increment);
    }

    // getters sin cambios...

    public enum ORIENTATION { LEFT, CENTER, RIGHT }
}


