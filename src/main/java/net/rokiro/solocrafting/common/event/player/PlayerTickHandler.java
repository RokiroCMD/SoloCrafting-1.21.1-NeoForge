package net.rokiro.solocrafting.common.event.player;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.rokiro.solocrafting.common.manager.ManaManager;
import net.rokiro.solocrafting.common.manager.ProgressionManager;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

@EventBusSubscriber(modid = MOD_ID)
public class PlayerTickHandler {

    @SubscribeEvent
    static void onPlayerTick(PlayerTickEvent.Post event){
        Player player = event.getEntity();

        if (player.tickCount % 20 != 0) return;
        ManaManager.addMana(player,ManaManager.getManaRegeneration(player));
//        ProgressionManager.addLevels(player,1, true);

    }

}
