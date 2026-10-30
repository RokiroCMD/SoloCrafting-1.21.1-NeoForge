package net.rokiro.solocrafting;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.rokiro.solocrafting.common.attachment.ModAttachments;
import net.rokiro.solocrafting.common.attachment.aptitude.*;
import net.rokiro.solocrafting.common.registry.*;
import net.rokiro.solocrafting.common.utils.AttributeCapExpander;
import net.rokiro.solocrafting.network.ModPackets;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(SoloCrafting.MOD_ID)
public class SoloCrafting {
    public static final String MOD_ID = "solo_crafting";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SoloCrafting(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);
        ModSounds.SOUNDS.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        AttributeCapExpander.expandCap(Attributes.MAX_HEALTH, 5_000_000.0);
        AttributeCapExpander.expandCap(Attributes.ATTACK_DAMAGE, 5_000_000.0);
        ModAttributes.ATTRIBUTES.register(modEventBus);
        ModItems.register(modEventBus);
        ModEntities.register(modEventBus);
        ModAttachments.ATTACHMENT_TYPES.register(modEventBus);
        AptitudeRegistry.register(new StrengthAptitude());
        AptitudeRegistry.register(new VitalityAptitude());
        AptitudeRegistry.register(new AgilityAptitude());
        AptitudeRegistry.register(new IntelligenceAptitude());
        AptitudeRegistry.register(new PerceptionAptitude());

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
