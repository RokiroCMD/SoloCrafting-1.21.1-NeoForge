package net.rokiro.solocrafting.network.handler;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.rokiro.solocrafting.common.manager.AptitudeManger;
import net.rokiro.solocrafting.common.manager.ProgressionManager;
import net.rokiro.solocrafting.network.payload.c2s.RequestAllAptitudesPayload;
import net.rokiro.solocrafting.network.payload.c2s.RequestAptitudeUpgradePayload;
import net.rokiro.solocrafting.network.payload.s2c.AptitudeDataPayload;

import java.util.List;
import java.util.Map;

public class C2SPayloadsHandler {

    public static void handleAptitudesRequest(RequestAllAptitudesPayload payload, IPayloadContext context){
        ServerPlayer player = (ServerPlayer) context.player();
        Map<String, Integer> aptitudes = AptitudeManger.getAllAptitudes(player);

        aptitudes.forEach((key, level) -> {
            PacketDistributor.sendToPlayer(player, new AptitudeDataPayload(key,level));
        });
    }

    public static void handleAptitudeUpgradeRequest(RequestAptitudeUpgradePayload payload, IPayloadContext context){
        ServerPlayer player = (ServerPlayer) context.player();
        if (ProgressionManager.getPoints(player) < 1) return;
        ProgressionManager.addPoints(player,-1, true);
        AptitudeManger.addLevels(player, payload.key(),payload.levels());

    }
}
