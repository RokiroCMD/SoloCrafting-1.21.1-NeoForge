package net.rokiro.solocrafting.common.event.player;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.common.attachment.AptitudeData;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.attachment.ProgressionData;
import net.rokiro.solocrafting.common.manager.AptitudeManger;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID)
public class PlayerCloneHandler {

    @SubscribeEvent
    static void onPlayerClone(PlayerEvent.Clone event){
        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();

        // Progression data
        ProgressionData oldProgressionData = oldPlayer.getData(ModAttachments.PROGRESSION);
        newPlayer.setData(ModAttachments.PROGRESSION, oldProgressionData);

        // Aptitudes data
        AptitudeData oldAptitudeData = oldPlayer.getData(ModAttachments.APTITUDES);
        newPlayer.setData(ModAttachments.APTITUDES,oldAptitudeData);
        AptitudeManger.updateAllAttributes(newPlayer);
    }

}
