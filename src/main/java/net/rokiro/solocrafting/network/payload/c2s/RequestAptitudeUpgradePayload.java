package net.rokiro.solocrafting.network.payload.c2s;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;

public record RequestAptitudeUpgradePayload(String key, int levels) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<RequestAptitudeUpgradePayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "request_aptitude_upgrade"));

    public static final StreamCodec<ByteBuf, RequestAptitudeUpgradePayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, RequestAptitudeUpgradePayload::key,
            ByteBufCodecs.VAR_INT, RequestAptitudeUpgradePayload::levels,
            RequestAptitudeUpgradePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
