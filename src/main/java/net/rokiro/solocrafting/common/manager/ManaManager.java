package net.rokiro.solocrafting.common.manager;

import net.minecraft.world.entity.LivingEntity;
import net.rokiro.solocrafting.common.attachment.ManaData;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.registry.ModAttributes;

public class ManaManager {

    public static int getMana(LivingEntity entity){
        return entity.getData(ModAttachments.MANA).getMana();
    }

    public static void setMana(LivingEntity entity, int newMana){
        ManaData data = entity.getData(ModAttachments.MANA);
        newMana = Math.max(0, newMana);
        int oldMana = data.getMana();
        int maxMana = getMaxMana(entity);
        if (newMana > maxMana) newMana = maxMana;
        if (oldMana == newMana) return;
        data.setMana(newMana);
        entity.setData(ModAttachments.MANA,data);
    }

    public static void addMana(LivingEntity entity, int increment){
        setMana(entity, getMana(entity) + increment);
    }

    public static int getMaxMana(LivingEntity entity){
        return (int) entity.getAttributeValue(ModAttributes.MAX_MANA);
    }

    public static int getManaRegeneration(LivingEntity entity){
        return (int) entity.getAttributeValue(ModAttributes.MANA_REGENERATION);
    }

}
