package net.rokiro.solocrafting.common.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rokiro.solocrafting.SoloCrafting;

public class ModSounds {

    public static DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, SoloCrafting.MOD_ID);

    public static final Holder<SoundEvent> HOLOGRAM_GENERIC = SOUNDS.register("hologram_generic", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "hologram_generic")));
    public static final Holder<SoundEvent> APTITUDE_UPGRADE = SOUNDS.register("aptitude_upgrade", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "aptitude_upgrade")));
    public static final Holder<SoundEvent> APTITUDE_SELECT = SOUNDS.register("aptitude_select", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "aptitude_select")));
    public static final Holder<SoundEvent> APTITUDE_SELECT2 = SOUNDS.register("aptitude_select2", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "aptitude_select2")));

}
