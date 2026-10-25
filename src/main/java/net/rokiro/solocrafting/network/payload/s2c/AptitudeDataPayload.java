package net.rokiro.solocrafting.network.payload.s2c;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.common.attachment.AptitudeData;

public record AptitudeDataPayload(String key, int level) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<AptitudeDataPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "aptitude_data"));

    public static final StreamCodec<ByteBuf, AptitudeDataPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, AptitudeDataPayload::key,
            ByteBufCodecs.VAR_INT, AptitudeDataPayload::level,
            AptitudeDataPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
