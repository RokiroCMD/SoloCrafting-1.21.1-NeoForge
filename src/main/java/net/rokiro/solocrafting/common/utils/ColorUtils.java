package net.rokiro.solocrafting.common.utils;

public class ColorUtils {

    public static int lerpColor(int color1, int color2, float t) {
        t = Math.max(0.0f, Math.min(1.0f, t));

        int a1 = (color1 >> 24) & 0xFF;
        int r1 = (color1 >> 16) & 0xFF;
        int g1 = (color1 >> 8) & 0xFF;
        int b1 = color1 & 0xFF;

        int a2 = (color2 >> 24) & 0xFF;
        int r2 = (color2 >> 16) & 0xFF;
        int g2 = (color2 >> 8) & 0xFF;
        int b2 = color2 & 0xFF;

        int a = (int) (a1 + (a2 - a1) * t);
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int b = (int) (b1 + (b2 - b1) * t);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static int darken(int color, float percent) {
        percent = Math.max(0.0f, Math.min(1.0f, percent));

        float factor = 1.0f - percent;

        int a = (color >> 24) & 0xFF;
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;

        r = (int) (r * factor);
        g = (int) (g * factor);
        b = (int) (b * factor);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static int lighten(int color, float percent) {
        percent = Math.max(0.0f, Math.min(1.0f, percent));

        int a = (color >> 24) & 0xFF;
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;

        r = (int) (r + (255 - r) * percent);
        g = (int) (g + (255 - g) * percent);
        b = (int) (b + (255 - b) * percent);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static float[] extractARGB(int color) {
        float[] components = new float[4];

        components[0] = ((color >> 24) & 0xFF) / 255.0f; // Alpha (opacidad)
        components[1] = ((color >> 16) & 0xFF) / 255.0f; // Red (rojo)
        components[2] = ((color >> 8) & 0xFF) / 255.0f;  // Green (verde)
        components[3] = (color & 0xFF) / 255.0f;         // Blue (azul)

        return components;
    }

    public static float[] extractRGB(int color) {
        float[] components = new float[3];

        components[0] = ((color >> 16) & 0xFF) / 255.0f; // Red (rojo)
        components[1] = ((color >> 8) & 0xFF) / 255.0f;  // Green (verde)
        components[2] = (color & 0xFF) / 255.0f;         // Blue (azul)

        return components;
    }

}
