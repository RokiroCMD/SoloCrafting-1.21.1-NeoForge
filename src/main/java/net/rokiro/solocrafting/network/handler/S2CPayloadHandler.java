package net.rokiro.solocrafting.network.handler;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.rokiro.solocrafting.client.event.custom.AptitudeDataUpdateClientEvent;
import net.rokiro.solocrafting.client.event.custom.ExperienceUpdateClientEvent;
import net.rokiro.solocrafting.client.event.custom.LevelUpdateClientEvent;
import net.rokiro.solocrafting.client.hud.PortalCrossFeedback;
import net.rokiro.solocrafting.common.manager.DamageIndicatorManager;
import net.rokiro.solocrafting.network.payload.s2c.AptitudeDataPayload;
import net.rokiro.solocrafting.network.payload.s2c.DamageIndicatorPayload;
import net.rokiro.solocrafting.network.payload.s2c.PlayerExpUpdatePayload;
import net.rokiro.solocrafting.network.payload.s2c.PlayerLevelUpdatePayload;
import net.rokiro.solocrafting.network.payload.s2c.PortalCrossPayload;

public class S2CPayloadHandler {


    public static void handleExpUpdate(PlayerExpUpdatePayload payload, IPayloadContext context){
        context.enqueueWork(() -> {
            ExperienceUpdateClientEvent.getInstance().invoke(new ExperienceUpdateClientEvent.ExperienceInfo(payload.xpIncrement(),payload.xpTotal(),payload.requiredXp()));
        });
    }

    public static void handleDamageIndicator(DamageIndicatorPayload payload, IPayloadContext context){
        context.enqueueWork(() -> {
            DamageIndicatorManager.addDamageIndicator(
                    payload.x(), payload.y(), payload.z(), payload.entity(),
                    payload.damage(), payload.damageType()
            );
        });
    }

    public static void handleLevelUpdate(PlayerLevelUpdatePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            LevelUpdateClientEvent.getInstance().invoke(new LevelUpdateClientEvent.LevelInfo(payload.lastLevel(), payload.newLevel()));
        });
    }

    public static void handleAptitudeData(AptitudeDataPayload payload, IPayloadContext context){
        AptitudeDataUpdateClientEvent.getInstance().invoke(new AptitudeDataUpdateClientEvent.AptitudeInfo(payload.key(), payload.level()));
    }

    public static void handlePortalCross(PortalCrossPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> PortalCrossFeedback.trigger(payload.rank()));
    }
}
