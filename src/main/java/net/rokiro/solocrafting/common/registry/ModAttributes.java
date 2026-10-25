package net.rokiro.solocrafting.common.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rokiro.solocrafting.SoloCrafting;

public class ModAttributes {

    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, SoloCrafting.MOD_ID);

    public static final Holder<Attribute> MAX_MANA = ATTRIBUTES.register("max_mana",
            () -> new RangedAttribute("attribute.solocrafting.max_mana",
                    20.0, 20.0, 2000.0).setSyncable(true));
    public static final Holder<Attribute> MANA_REGENERATION = ATTRIBUTES.register("mana_regen",
            () -> new RangedAttribute("attribute.solocrafting.mana_regeneration",
                    1.0, 1.0, 200.0).setSyncable(true));

    public static final Holder<Attribute> MAX_FATIGUE = ATTRIBUTES.register("max_fatigue",
            () -> new RangedAttribute("attribute.solocrafting.max_fatigue",
                    100.0, 100.0, 1000.0).setSyncable(true));


}
