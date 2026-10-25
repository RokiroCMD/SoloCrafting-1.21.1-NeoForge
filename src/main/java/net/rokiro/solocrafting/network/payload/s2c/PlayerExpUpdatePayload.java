package net.rokiro.solocrafting.network.payload.s2c;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;

public record PlayerExpUpdatePayload (int xpIncrement, int xpTotal, int requiredXp, boolean shouldNotify) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<PlayerExpUpdatePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "player_exp_update"));

    public static final StreamCodec<ByteBuf, PlayerExpUpdatePayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, PlayerExpUpdatePayload::xpIncrement,
            ByteBufCodecs.VAR_INT, PlayerExpUpdatePayload::xpTotal,
            ByteBufCodecs.VAR_INT, PlayerExpUpdatePayload::requiredXp,
            ByteBufCodecs.BOOL, PlayerExpUpdatePayload::shouldNotify,
            PlayerExpUpdatePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
