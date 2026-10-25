package net.rokiro.solocrafting.common.utils;

public class Easings {
    public static float easeOutExpo(float x){
        return x == 1 ? 1 : (float) (1 - Math.pow(2, -10 * x));
    }
    public static float easeInExpo(float x){
        return x == 0f ? 0f : (float) Math.pow(2f, 10f * x - 10f);
    }


    public static float easeOutElastic(float x){
        float c4 = (float) (2f * Math.PI) / 3f;

        return x == 0
                ? 0
                : (float) (x == 1
                ? 1
                : Math.pow(2f, -10f * x) * Math.sin((x * 10f - 0.75f) * c4) + 1f);
    }

    public static float easeOutBack(float x){
        float c1 = 1.70158f;
        float c3 = c1 + 1;

        return (float) (1 + c3 * Math.pow(x - 1, 3) + c1 * Math.pow(x - 1, 2));
    }

    public static float easeInOutCubic(float x){
        return x < 0.5f ? 4f * x * x * x : (1f - (float)Math.pow(-2.0 * x + 2.0, 3.0) / 2f);

    }
}
