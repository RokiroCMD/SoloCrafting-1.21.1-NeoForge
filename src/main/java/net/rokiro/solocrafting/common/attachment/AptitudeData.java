package net.rokiro.solocrafting.common.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.HashMap;
import java.util.Map;

public class AptitudeData {
    private Map<String, Integer> levels = new HashMap<>();

    public int getLevel(String key) {
        return levels.getOrDefault(key, 0);
    }

    public void setLevel(String key, int level) {
        levels.put(key, level);
    }

    public Map<String, Integer> getAllLevels() {
        return levels;
    }

    public static final Codec<AptitudeData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(Codec.STRING, Codec.INT).fieldOf("levels").forGetter(AptitudeData::getAllLevels)
    ).apply(instance, (levels) -> {
        AptitudeData d = new AptitudeData();
        d.levels = new HashMap<>(levels);
        return d;
    }));
}