package net.rokiro.solocrafting.network.payload.s2c;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.rokiro.solocrafting.SoloCrafting;

import java.util.UUID;

public record DamageIndicatorPayload(
        int damage,
        UUID entity,
        float x, float y, float z,
        DamageType damageType
) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<DamageIndicatorPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "damage_indicator"));

    public enum DamageType {
        MELEE("\uD83D\uDDE1"),
        RANGED("\uD83C\uDFF9"),
        MAGIC("⭐");

        private final String icon;

        DamageType(String icon) {
            this.icon = icon;
        }

        public String getIcon() {
            return icon;
        }
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, DamageIndicatorPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, DamageIndicatorPayload::damage,
            UUIDUtil.STREAM_CODEC, DamageIndicatorPayload::entity,
            ByteBufCodecs.FLOAT, DamageIndicatorPayload::x,
            ByteBufCodecs.FLOAT, DamageIndicatorPayload::y,
            ByteBufCodecs.FLOAT, DamageIndicatorPayload::z,
            ByteBufCodecs.STRING_UTF8.map(DamageType::valueOf, Enum::name), DamageIndicatorPayload::damageType,
            DamageIndicatorPayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}