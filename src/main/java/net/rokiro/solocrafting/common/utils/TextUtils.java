package net.rokiro.solocrafting.common.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.text.DecimalFormat;

public class TextUtils {

    public enum HORIZONTAL_TEXT_ANCHOR { LEFT, CENTER, RIGHT }
    public enum VERTICAL_TEXT_ANCHOR { TOP, MIDDLE, BOTTOM }

    private static float getXAnchorPos(float x, float textWidth, HORIZONTAL_TEXT_ANCHOR anchor) {
        return switch (anchor) {
            case LEFT -> x;
            case CENTER -> x - textWidth / 2f;
            case RIGHT -> x - textWidth;
        };
    }

    private static float getYAnchorPos(float y, float textHeight, VERTICAL_TEXT_ANCHOR anchor) {
        return switch (anchor) {
            case TOP -> y;
            case MIDDLE -> y - textHeight / 2f;
            case BOTTOM -> y - textHeight;
        };
    }

    // region GuiGraphics
    public static void renderTextFlex(GuiGraphics context, Component text, float x, float y, float size,
                                      HORIZONTAL_TEXT_ANCHOR horizontalAnchor,
                                      VERTICAL_TEXT_ANCHOR verticalAnchor,
                                      int color,
                                      float maxWidth, float maxHeight, @Nullable Integer outlineColor) {

        Font font = Minecraft.getInstance().font;
        int originalWidth = font.width(text);
        int originalHeight = font.lineHeight;

        float scaledWidth = originalWidth * size;
        float scaledHeight = originalHeight * size;

        float scale = size;

        if (maxWidth >= 0f && scaledWidth > maxWidth) {
            scale = (maxWidth / scaledWidth);
        }
        if (maxHeight >= 0f && scaledHeight > maxHeight) {
            scale = (maxHeight / scaledHeight);
        }

        scaledWidth = originalWidth * scale;
        scaledHeight = originalHeight * scale;

        float xText = getXAnchorPos(x, scaledWidth, horizontalAnchor);
        float yText = getYAnchorPos(y, scaledHeight, verticalAnchor);

        PoseStack matrices = context.pose();
        matrices.pushPose();
        matrices.translate(xText * (1 - scale), yText * (1 - scale), 1160f);
        matrices.scale(scale, scale, 1);

        if (outlineColor != null) {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    context.drawString(font, text, (int) xText + i, (int) yText + j, outlineColor, false);
                }
            }
        }

        context.drawString(font, text, (int) xText, (int) yText, color, false);

        matrices.popPose();
    }

    public static void renderTextFlex(GuiGraphics context, Component text, float x, float y, float size,
                                      HORIZONTAL_TEXT_ANCHOR horizontalAnchor,
                                      VERTICAL_TEXT_ANCHOR verticalAnchor,
                                      int color) {
        renderTextFlex(context, text, x, y, size, horizontalAnchor, verticalAnchor, color, -1f, -1f, null);
    }

    public static void renderTextFlex(GuiGraphics context, Component text, float x, float y, float size,
                                      HORIZONTAL_TEXT_ANCHOR horizontalAnchor,
                                      VERTICAL_TEXT_ANCHOR verticalAnchor,
                                      int color,
                                      float maxWidth, float maxHeight) {
        renderTextFlex(context, text, x, y, size, horizontalAnchor, verticalAnchor, color, maxWidth, maxHeight, null);
    }

    public static void renderTextFlex(GuiGraphics context, Component text, float x, float y, float size,
                                      HORIZONTAL_TEXT_ANCHOR horizontalAnchor,
                                      VERTICAL_TEXT_ANCHOR verticalAnchor,
                                      int color,
                                      int outlineColor) {
        renderTextFlex(context, text, x, y, size, horizontalAnchor, verticalAnchor, color, -1, -1, outlineColor);
    }
    // endregion

    // region formatNumber — sin cambios, es Java puro
    public static String formatNumber(double value) {
        if (value < 1000) {
            return String.valueOf((int) value);
        } else if (value < 1000000) {
            double thousands = value / 1000.0;
            DecimalFormat df = new DecimalFormat("#.#");
            return df.format(thousands) + "K";
        } else {
            double millions = value / 1000000.0;
            DecimalFormat df = new DecimalFormat("#.#");
            return df.format(millions) + "M";
        }
    }
    // endregion
}