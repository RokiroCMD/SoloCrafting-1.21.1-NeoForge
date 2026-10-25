package net.rokiro.solocrafting.network.payload.s2c;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;

public record PlayerLevelUpPayload(int levelsGained, int actualLevel, boolean shouldNotify) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<PlayerLevelUpPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "player_level_up"));

    public static final StreamCodec<ByteBuf, PlayerLevelUpPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, PlayerLevelUpPayload::levelsGained,
            ByteBufCodecs.VAR_INT, PlayerLevelUpPayload::actualLevel,
            ByteBufCodecs.BOOL, PlayerLevelUpPayload::shouldNotify,
            PlayerLevelUpPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
