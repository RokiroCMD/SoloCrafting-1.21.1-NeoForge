package net.rokiro.solocrafting.client.rendering;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.rokiro.solocrafting.client.rendering.custom.DamageIndicator;
import net.rokiro.solocrafting.common.manager.DamageIndicatorManager;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

@EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
public class DamageIndicatorRenderHandler {

    @SubscribeEvent
    static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) return;
        DamageIndicatorManager.render(event);
    }

}
