package net.rokiro.solocrafting.common.manager;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.PacketDistributor;
import net.rokiro.solocrafting.common.attachment.AptitudeData;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.registry.AptitudeRegistry;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;
import net.rokiro.solocrafting.network.payload.s2c.AptitudeDataPayload;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AptitudeManger {
    public static int getLevel(LivingEntity entity, String key){
        return entity.getData(ModAttachments.APTITUDES).getLevel(key);
    }

    public static void setLevel(LivingEntity entity, String key, int newLevel){
        AptitudeDefinition def = AptitudeRegistry.get(key);
        if (def == null) return;

        newLevel = Math.min(newLevel, def.getMaxLevel());

        AptitudeData data = entity.getData(ModAttachments.APTITUDES);
        data.setLevel(key, newLevel);
        entity.setData(ModAttachments.APTITUDES,data);
        if (entity instanceof ServerPlayer player){
            PacketDistributor.sendToPlayer(player,new AptitudeDataPayload(key,newLevel));
        }
        applyAttribute(entity, def, newLevel);
    }

    public static int addLevels(LivingEntity entity, String key, int increment){
        int newLevel = getLevel(entity, key) + increment;
        setLevel(entity, key, newLevel);
        return newLevel;
    }

    private static void applyAttribute(LivingEntity entity, AptitudeDefinition def, int level){
        def.applyAttribute(entity,level);
        if (entity.getHealth() > entity.getMaxHealth()){
            entity.setHealth(entity.getMaxHealth());
        }
        if (ManaManager.getMana(entity ) > ManaManager.getMaxMana(entity)){
            ManaManager.setMana(entity, ManaManager.getMaxMana(entity));
        }
    }

    public static void updateAllAttributes(LivingEntity entity){
        AptitudeData data = entity.getData(ModAttachments.APTITUDES);
        for (AptitudeDefinition def : AptitudeRegistry.getAll()){
            applyAttribute(entity, def, data.getLevel(def.getKey()));
        }
    }

    public static void resetAllAttributes(LivingEntity entity){
        for (AptitudeDefinition def : AptitudeRegistry.getAll()){
            setLevel(entity,def.getKey(),0);
        }
    }

    public static Map<String, Integer> getAllAptitudes(ServerPlayer player) {
            Map<String, Integer> aptitudes = new HashMap<>();
        try {
            for (AptitudeDefinition def : AptitudeRegistry.getAll()){
                aptitudes.put(def.getKey(), getLevel(player,def.getKey()));
            }
        } catch (Exception ignore){}
        return aptitudes;
    }
}
