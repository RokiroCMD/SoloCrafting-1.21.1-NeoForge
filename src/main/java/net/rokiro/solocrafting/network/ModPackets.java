package net.rokiro.solocrafting.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.client.rendering.custom.DamageIndicator;
import net.rokiro.solocrafting.network.handler.C2SPayloadsHandler;
import net.rokiro.solocrafting.network.handler.S2CPayloadHandler;
import net.rokiro.solocrafting.network.payload.c2s.RequestAllAptitudesPayload;
import net.rokiro.solocrafting.network.payload.c2s.RequestAptitudeUpgradePayload;
import net.rokiro.solocrafting.network.payload.s2c.AptitudeDataPayload;
import net.rokiro.solocrafting.network.payload.s2c.DamageIndicatorPayload;
import net.rokiro.solocrafting.network.payload.s2c.PlayerExpUpdatePayload;
import net.rokiro.solocrafting.network.payload.s2c.PlayerLevelUpdatePayload;
import net.rokiro.solocrafting.network.payload.s2c.PortalCrossPayload;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID)
public class ModPackets {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToClient(
                PlayerExpUpdatePayload.TYPE,
                PlayerExpUpdatePayload.STREAM_CODEC,
                S2CPayloadHandler::handleExpUpdate
        );


        registrar.playToClient(
                DamageIndicatorPayload.TYPE,
                DamageIndicatorPayload.STREAM_CODEC,
                S2CPayloadHandler::handleDamageIndicator
        );

        registrar.playToClient(
                PlayerLevelUpdatePayload.TYPE,
                PlayerLevelUpdatePayload.STREAM_CODEC,
                S2CPayloadHandler::handleLevelUpdate
        );

        registrar.playToServer(
                RequestAllAptitudesPayload.TYPE,
                RequestAllAptitudesPayload.STREAM_CODEC,
                C2SPayloadsHandler::handleAptitudesRequest
        );

        registrar.playToClient(
                AptitudeDataPayload.TYPE,
                AptitudeDataPayload.STREAM_CODEC,
                S2CPayloadHandler::handleAptitudeData
        );

        registrar.playToServer(
                RequestAptitudeUpgradePayload.TYPE,
                RequestAptitudeUpgradePayload.STREAM_CODEC,
                C2SPayloadsHandler::handleAptitudeUpgradeRequest
        );

        registrar.playToClient(
                PortalCrossPayload.TYPE,
                PortalCrossPayload.STREAM_CODEC,
                S2CPayloadHandler::handlePortalCross
        );

    }


}
