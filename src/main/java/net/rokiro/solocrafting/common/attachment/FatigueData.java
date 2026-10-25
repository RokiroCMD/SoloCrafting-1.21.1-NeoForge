package net.rokiro.solocrafting.common.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class FatigueData {
    private int fatigue = 0;

    public int getFatigue() {
        return fatigue;
    }

    public void setFatigue(int fatigue) {
        this.fatigue = fatigue;
    }

    public static final Codec<FatigueData> CODEC = Codec.INT.xmap(
            fatigue -> {
                FatigueData d = new FatigueData();
                d.setFatigue(fatigue);
                return d;
            },
            FatigueData::getFatigue
    );

    public static final StreamCodec<ByteBuf, FatigueData> STREAM_CODEC = ByteBufCodecs.INT.map(
            fatigue -> {
                FatigueData data = new FatigueData();
                data.setFatigue(fatigue);
                return data;
            },
            FatigueData::getFatigue
    );
}
