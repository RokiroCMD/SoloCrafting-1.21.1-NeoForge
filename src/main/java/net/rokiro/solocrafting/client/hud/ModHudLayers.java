package net.rokiro.solocrafting.client.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.rokiro.solocrafting.SoloCrafting;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID, value = Dist.CLIENT)
public class ModHudLayers {

    private static final ResourceLocation MANA_LAYER =
            ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "mana_bar");

    private static final ResourceLocation LEVEL_PROGRESSION_LAYER =
            ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "level_progression");

    private static final ResourceLocation PORTAL_FLASH_LAYER =
            ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "portal_flash");

    @SubscribeEvent
    static void onRegisterGuiLayers(RegisterGuiLayersEvent event){

        CustomHealthBarRenderer.init();
        ManaBarRenderer.init();
        LevelProgressRenderer.init();

        event.wrapLayer(
                VanillaGuiLayers.PLAYER_HEALTH,
                originalLayer -> (CustomHealthBarRenderer::render)
                );

        event.wrapLayer(VanillaGuiLayers.EXPERIENCE_BAR,
                originalLayer -> ModHudLayers::renderNothing);
        event.wrapLayer(VanillaGuiLayers.EXPERIENCE_LEVEL,
                originalLayer -> ModHudLayers::renderNothing);
        event.wrapLayer(VanillaGuiLayers.ARMOR_LEVEL,
                originalLayer -> ModHudLayers::renderNothing);
        event.wrapLayer(VanillaGuiLayers.FOOD_LEVEL,
                originalLayer -> ModHudLayers::renderNothing);
        event.wrapLayer(VanillaGuiLayers.AIR_LEVEL,
                originalLayer -> ModHudLayers::renderNothing);
        event.wrapLayer(VanillaGuiLayers.VEHICLE_HEALTH,
                originalLayer -> ModHudLayers::renderNothing);
        event.wrapLayer(VanillaGuiLayers.JUMP_METER,
                originalLayer -> ModHudLayers::renderNothing);
        event.registerAbove(
                VanillaGuiLayers.HOTBAR,
                MANA_LAYER,
                ManaBarRenderer::render
        );
        event.registerAbove(
                VanillaGuiLayers.HOTBAR,
                LEVEL_PROGRESSION_LAYER,
                LevelProgressRenderer::render

        );
        // Full-screen flash when crossing a portal (drawn over everything else in the HUD)
        event.registerAboveAll(
                PORTAL_FLASH_LAYER,
                PortalCrossFeedback::render
        );
    }

    private static void renderNothing(GuiGraphics graphics, DeltaTracker deltaTracker){

    }

}
