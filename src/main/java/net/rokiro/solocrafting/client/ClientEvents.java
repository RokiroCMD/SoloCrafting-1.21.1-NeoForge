package net.rokiro.solocrafting.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.client.registry.ModKeyMappings;
import net.rokiro.solocrafting.client.screen.LevellingScreen;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    static void onClientTick(ClientTickEvent.Post event){
        if (ModKeyMappings.OPEN_LEVELLING_MENU.consumeClick()){
            Minecraft client = Minecraft.getInstance();
            LocalPlayer player = client.player;

            if (player!=null){
                client.setScreen(new LevellingScreen());
            }
        }
    }

}
