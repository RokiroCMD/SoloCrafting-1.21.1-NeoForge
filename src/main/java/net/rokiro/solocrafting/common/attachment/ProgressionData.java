package net.rokiro.solocrafting.common.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class ProgressionData {

    private int level = 1;
    private int experience = 0;
    private int points = 0;

    public int getLevel() {
        return level;
    }
    public void setLevel(int level) {
        this.level = level;
    }
    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }

    public static final Codec<ProgressionData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Codec.INT.fieldOf("level").forGetter(ProgressionData::getLevel),
        Codec.INT.fieldOf("experience").forGetter(ProgressionData::getExperience),
        Codec.INT.fieldOf("points").forGetter(ProgressionData::getPoints)
    ).apply(instance, (level, xp, points) -> {
        ProgressionData data = new ProgressionData();
        data.setLevel(level);
        data.setExperience(xp);
        data.setPoints(points);
        return data;
        }));

    public static final StreamCodec<ByteBuf, ProgressionData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ProgressionData::getLevel,
            ByteBufCodecs.VAR_INT, ProgressionData::getExperience,
            ByteBufCodecs.VAR_INT, ProgressionData::getPoints,
            (level, experience, points) -> {
                ProgressionData data = new ProgressionData();
                data.setLevel(level);
                data.setExperience(experience);
                data.setPoints(points);
                return data;
            }
    );

}
