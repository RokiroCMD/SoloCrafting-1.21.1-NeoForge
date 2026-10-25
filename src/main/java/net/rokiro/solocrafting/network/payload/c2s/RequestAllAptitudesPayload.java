package net.rokiro.solocrafting.network.payload.c2s;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;

public class RequestAllAptitudesPayload implements CustomPacketPayload {

    public static final RequestAllAptitudesPayload INSTANCE = new RequestAllAptitudesPayload();

    public static final CustomPacketPayload.Type<RequestAllAptitudesPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "request_all_aptitudes"));

    public static final StreamCodec<ByteBuf, RequestAllAptitudesPayload> STREAM_CODEC =
            StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
