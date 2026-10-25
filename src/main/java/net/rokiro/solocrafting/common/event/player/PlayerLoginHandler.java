package net.rokiro.solocrafting.common.event.player;


import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.common.attachment.AptitudeData;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.registry.AptitudeRegistry;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID)
public class PlayerLoginHandler {

    @ SubscribeEvent
    static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {

        Player player = event.getEntity();

        AptitudeData aptitudeData = event.getEntity().getData(ModAttachments.APTITUDES);

        boolean changed = false;
        for (AptitudeDefinition def : AptitudeRegistry.getAll()) {
            if (!aptitudeData.getAllLevels().containsKey(def.getKey())) {
                aptitudeData.setLevel(def.getKey(), 0);
                changed = true;
            }
        }

        if (changed) player.setData(ModAttachments.APTITUDES, aptitudeData);
    }
}
