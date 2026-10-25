package net.rokiro.solocrafting.common.manager;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.PacketDistributor;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.attachment.ProgressionData;
import net.rokiro.solocrafting.common.attachment.aptitude.AgilityAptitude;
import net.rokiro.solocrafting.common.attachment.aptitude.IntelligenceAptitude;
import net.rokiro.solocrafting.common.attachment.aptitude.StrengthAptitude;
import net.rokiro.solocrafting.common.attachment.aptitude.VitalityAptitude;
import net.rokiro.solocrafting.common.registry.AptitudeRegistry;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;
import net.rokiro.solocrafting.network.payload.s2c.PlayerExpUpdatePayload;
import net.rokiro.solocrafting.network.payload.s2c.PlayerLevelUpPayload;
import net.rokiro.solocrafting.network.payload.s2c.PlayerLevelUpdatePayload;

public class ProgressionManager {
    // region Experience
    public static int getExperience(LivingEntity entity){
        return getData(entity).getExperience();
    }


    public static void setExperience(LivingEntity entity, int experience){
        setExperience(entity, getData(entity),experience, true);
    }
    public static void setExperience(LivingEntity entity, ProgressionData data, int experience, boolean shouldSync){
        int lastXp = data.getExperience();
        int gainedLevels = 0;
        int requiredExp = getRequiredExp(data.getLevel());
        boolean canLevelUp = true;
        if (data.getLevel() == 100){
            if (experience >= requiredExp) {
                experience = requiredExp;
                canLevelUp = false;
            }
        }
        data.setExperience(experience);

        while (data.getExperience() >= requiredExp && canLevelUp){
            int expLeft = data.getExperience() - requiredExp;
            data.setExperience(Math.max(0,expLeft));
            gainedLevels++;
            requiredExp = getRequiredExp(data.getLevel() + gainedLevels);
        }
        if (entity instanceof ServerPlayer player){
            PacketDistributor.sendToPlayer(player,
                    new PlayerExpUpdatePayload(experience - lastXp,data.getExperience(), getRequiredExp(data.getLevel() + gainedLevels),true));
        }
        if (gainedLevels > 0){
            addLevels(entity, gainedLevels, shouldSync);
            return;
        }
        if (shouldSync) {
            syncData(entity,data);
        }
    }

    public static void addExperience(LivingEntity entity, int experience){
        int actualXp = getData(entity).getExperience();
        setExperience(entity,actualXp+experience);
    }

    // endregion
    // region Level
    public static int getLevel(LivingEntity entity){
        return getData(entity).getLevel();
    }

    public static void setLevel(LivingEntity entity, int level){
        setLevel(entity, getData(entity), level, true);
    }

    public static void setLevel(LivingEntity entity, ProgressionData data, int newLevel, boolean shouldSync){
        int lastLevel = data.getLevel();
        if (newLevel > 100) return;
        data.setLevel(Math.min(100, Math.max(1, newLevel)));
        levelUp(entity,data, data.getLevel() -lastLevel);
        if (shouldSync) {
            syncData(entity,data);
            if (entity instanceof ServerPlayer player){
                PacketDistributor.sendToPlayer(player,
                        new PlayerLevelUpdatePayload(lastLevel, data.getLevel()));
            }
        }
    }

    public static void addLevels(LivingEntity entity, int levels, boolean shouldSync){
        setLevel(entity, getData(entity), getData(entity).getLevel() + levels, shouldSync);
    }

    // endregion
    // region Points
    public static int getPoints(LivingEntity entity){
        return getData(entity).getPoints();
    }

    public static void setPoints(LivingEntity entity, int newPoints){
        setPoints(entity, getData(entity), newPoints, true);
    }

    public static void setPoints(LivingEntity entity, ProgressionData data, int newPoints, boolean shouldSync){
        data.setPoints(newPoints);
        if (shouldSync){
            syncData(entity,data);
        }
    }

    public static void addPoints(LivingEntity entity, ProgressionData data, int points, boolean shouldSync){
        setPoints(entity,data, data.getPoints() + points, shouldSync);
    }
    public static void addPoints(LivingEntity entity, int points, boolean shouldSync){
        setPoints(entity, getData(entity), getPoints(entity) + points, shouldSync);
    }



    // endregion
    // region Utilities

    public static void reset(LivingEntity entity){
        ProgressionData data = entity.getData(ModAttachments.PROGRESSION);
        data.setLevel(1);
        data.setExperience(0);
        data.setPoints(calculateGainedPoints(0));
        entity.setData(ModAttachments.PROGRESSION,data);

        if (entity instanceof ServerPlayer player){
            PacketDistributor.sendToPlayer(player,
                    new PlayerExpUpdatePayload(0 ,data.getExperience(), getRequiredExp(data.getLevel()),true));
            PacketDistributor.sendToPlayer(player,
                    new PlayerLevelUpdatePayload(0, data.getLevel()));
        }
    }

    private static void levelUp(LivingEntity entity, ProgressionData data, int levels){

        for (AptitudeDefinition apt : AptitudeRegistry.getAll()) {
            AptitudeManger.addLevels(entity,apt.getKey(), levels);
        }
        addPoints(entity, data, calculateGainedPoints(levels),false);
    }
    public static int getRequiredExp(int level){
        return level * 52;
    }
    private static int calculateGainedPoints(int gainedLevels){
        return gainedLevels * 5;
    }
    private static void syncData(LivingEntity entity, ProgressionData data){
        entity.setData(ModAttachments.PROGRESSION, data);
    }
    private static ProgressionData getData(LivingEntity entity){
        return entity.getData(ModAttachments.PROGRESSION);
    }
    // endregion
}
