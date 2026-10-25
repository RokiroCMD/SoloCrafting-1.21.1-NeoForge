package net.rokiro.solocrafting.common.manager;

import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.rokiro.solocrafting.client.rendering.custom.DamageIndicator;
import net.rokiro.solocrafting.network.payload.s2c.DamageIndicatorPayload;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DamageIndicatorManager
{

    private static final List<DamageIndicator> damageIndicators = new ArrayList<>();

    public static void render(RenderLevelStageEvent event ){
        try{
            for (DamageIndicator damageIndicator : damageIndicators) {
                damageIndicator.render(event);
            }
        } catch (Exception ignored){
            System.out.println("Concurrent");
        }
    }

    public static void addDamageIndicator(float x, float y , float z, UUID entity, int damage, DamageIndicatorPayload.DamageType damageType){
        DamageIndicator damageIndicator = getDamageIndicator(entity);
        if (damageIndicator != null){
            damageIndicator.setNewPosition(x,y,z);
            damageIndicator.addDamage(damage, damageType);
            return;
        }
        damageIndicator = new DamageIndicator(x,y,z, entity);
        damageIndicator.addDamage(damage, damageType);
        damageIndicators.add(damageIndicator);
    }

    public static DamageIndicator getDamageIndicator(UUID entity){
        try {
            for (DamageIndicator damageIndicator : damageIndicators) {
                if (damageIndicator.getEntity().equals(entity) ) return damageIndicator;
            }
        }catch (Exception ignored){}
            return null;
    }

    public static void removeDamageIndicator(DamageIndicator damageIndicator){
        damageIndicators.remove(damageIndicator);
    }

    public static void clear(){
        damageIndicators.clear();
    }

}
