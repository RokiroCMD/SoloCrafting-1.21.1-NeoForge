package net.rokiro.solocrafting.common.attachment;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.rokiro.solocrafting.SoloCrafting;

import java.util.function.Supplier;

public class ModAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, SoloCrafting.MOD_ID);

    public static final Supplier<AttachmentType<ProgressionData>> PROGRESSION =
            ATTACHMENT_TYPES.register("progression",() ->
                    AttachmentType.builder(ProgressionData::new)
                            .serialize(ProgressionData.CODEC)
                            .sync((holder, to) -> holder == to, ProgressionData.STREAM_CODEC)
                            .build());

    public static final Supplier<AttachmentType<AptitudeData>> APTITUDES =
            ATTACHMENT_TYPES.register("aptitudes", () ->
                    AttachmentType.builder(AptitudeData::new)
                            .serialize(AptitudeData.CODEC)
                            .build());


    public static final Supplier<AttachmentType<ManaData>> MANA =
            ATTACHMENT_TYPES.register("mana",() ->
                    AttachmentType.builder(ManaData::new)
                            .serialize(ManaData.CODEC)
                            .sync((holder, to) -> holder == to, ManaData.STREAM_CODEC)
                            .build());

    public static final Supplier<AttachmentType<FatigueData>> FATIGUE =
            ATTACHMENT_TYPES.register("fatigue",() ->
                    AttachmentType.builder(FatigueData::new)
                            .serialize(FatigueData.CODEC)
                            .sync((holder, to) -> holder == to, FatigueData.STREAM_CODEC)
                            .build());

}
