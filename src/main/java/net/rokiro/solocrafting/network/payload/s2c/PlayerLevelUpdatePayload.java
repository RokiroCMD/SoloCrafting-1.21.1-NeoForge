package net.rokiro.solocrafting.network.payload.s2c;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;

public record PlayerLevelUpdatePayload (int lastLevel, int newLevel) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<PlayerLevelUpdatePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "player_level_update"));


    public static final StreamCodec<ByteBuf, PlayerLevelUpdatePayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, PlayerLevelUpdatePayload::lastLevel,
            ByteBufCodecs.VAR_INT, PlayerLevelUpdatePayload::newLevel,
            PlayerLevelUpdatePayload::new
    );


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
