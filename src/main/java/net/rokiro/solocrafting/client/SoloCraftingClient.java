package net.rokiro.solocrafting.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.rokiro.solocrafting.SoloCrafting;

@Mod(value = SoloCrafting.MOD_ID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = SoloCrafting.MOD_ID, value = Dist.CLIENT)
public class SoloCraftingClient {
    public SoloCraftingClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }
}
