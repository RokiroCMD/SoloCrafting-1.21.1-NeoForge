package net.rokiro.solocrafting.common.event.entity;

import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.common.registry.ModAttributes;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID)
public class ModifyAttributeEvent {

    @SubscribeEvent
    static void onModifyAttributes(EntityAttributeModificationEvent event){
        event.add(EntityType.PLAYER, ModAttributes.MAX_MANA);
        event.add(EntityType.PLAYER, ModAttributes.MANA_REGENERATION);
        event.add(EntityType.PLAYER, ModAttributes.MAX_FATIGUE);
    }

}
