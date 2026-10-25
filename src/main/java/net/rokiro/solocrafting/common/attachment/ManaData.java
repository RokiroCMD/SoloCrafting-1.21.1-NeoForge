package net.rokiro.solocrafting.common.attachment;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class ManaData {
    private int mana = 0;

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public static final Codec<ManaData> CODEC = Codec.INT.xmap(
            mana -> {
                ManaData d = new ManaData();
                d.setMana(mana);
                return d;
            },
            ManaData::getMana
    );

    public static final StreamCodec<ByteBuf, ManaData> STREAM_CODEC = ByteBufCodecs.INT.map(
            mana -> {
                ManaData data = new ManaData();
                data.setMana(mana);
                return data;
            },
            ManaData::getMana
    );
}
