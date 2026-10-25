package net.rokiro.solocrafting.common.event.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.network.payload.s2c.DamageIndicatorPayload;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID)
public class DamageIndicatorHandler {

    @SubscribeEvent
    static void onLivingDamagePost(LivingDamageEvent.Post event){
        LivingEntity entity = event.getEntity();
        DamageSource source = event.getSource();
        float amount = Math.round(event.getNewDamage());
        if (!(source.getEntity() instanceof ServerPlayer attacker)) return;

        DamageIndicatorPayload.DamageType damageType = DamageIndicatorPayload.DamageType.MELEE;

        if (source.is(DamageTypes.ARROW) || source.is(DamageTypes.MOB_PROJECTILE)) {
            damageType = DamageIndicatorPayload.DamageType.RANGED;
        }
        if (source.is(DamageTypes.MAGIC) || source.is(DamageTypes.INDIRECT_MAGIC)) {
            damageType = DamageIndicatorPayload.DamageType.MAGIC;
        }
//        if (source.getDirectEntity() instanceof CharoiteArrowEntity) {
//            damageType = DamageIndicatorPayload.DamageType.MAGIC;
//        }

        PacketDistributor.sendToPlayer(attacker, new DamageIndicatorPayload(
                (int) amount,
                entity.getUUID(),
                (float) entity.getX(),
                (float) (entity.getY() + entity.getBbHeight() / 2),
                (float) entity.getZ(),
                damageType
        ));
    }
}

