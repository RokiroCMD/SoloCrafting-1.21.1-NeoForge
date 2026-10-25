package net.rokiro.solocrafting.common.manager;

import net.minecraft.world.entity.LivingEntity;
import net.rokiro.solocrafting.common.attachment.FatigueData;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.registry.ModAttributes;

public class FatigueManager {

    public static int getFatigue(LivingEntity entity){
        return entity.getData(ModAttachments.FATIGUE).getFatigue();
    }

    public static void setFatigue(LivingEntity entity, int newFatigue){
        FatigueData data = entity.getData(ModAttachments.FATIGUE);
        newFatigue = Math.max(0, newFatigue);
        int oldFatigue = data.getFatigue();
        int maxFatigue = getMaxFatigue(entity);
        if (newFatigue > maxFatigue) newFatigue = maxFatigue;
        if (oldFatigue == newFatigue) return;
        data.setFatigue(newFatigue);
        entity.setData(ModAttachments.FATIGUE,data);
    }

    public static void addFatigue(LivingEntity entity, int increment){
        setFatigue(entity, getFatigue(entity) + increment);
    }

    public static int getMaxFatigue(LivingEntity entity){
        return (int) entity.getAttributeValue(ModAttributes.MAX_FATIGUE);
    }

}
