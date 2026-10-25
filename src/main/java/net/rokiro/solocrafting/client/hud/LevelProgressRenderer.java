package net.rokiro.solocrafting.client.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.rokiro.solocrafting.client.event.custom.ExperienceUpdateClientEvent;
import net.rokiro.solocrafting.client.event.custom.LevelUpdateClientEvent;
import net.rokiro.solocrafting.client.hud.component.ProgressBarComponent;
import net.rokiro.solocrafting.common.utils.TextUtils;

import java.util.function.Function;

public class LevelProgressRenderer {

    public static int level, experienceValue, experienceMax = 0;
    private static Function<ExperienceUpdateClientEvent.ExperienceInfo, Boolean> experienceUpdateAction;
    private static Function<LevelUpdateClientEvent.LevelInfo, Boolean> levelUpdateAction;

    public static void init() {
        experienceUpdateAction = experienceInfo -> {
            LevelProgressRenderer.experienceValue = experienceInfo.xpTotal();
            LevelProgressRenderer.experienceMax = experienceInfo.requiredXp();
            return false;
        };
        ExperienceUpdateClientEvent.getInstance().addListener(experienceUpdateAction);

        levelUpdateAction = levelInfo -> {
            LevelProgressRenderer.level = levelInfo.newLevel();
            return false;
        };
        LevelUpdateClientEvent.getInstance().addListener(levelUpdateAction);
    }

    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker){
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        Player player = mc.player;
        if (player.isCreative() || player.isSpectator()) return;

        int xOrigin = guiGraphics.guiWidth() / 2;
        int yOrigin = guiGraphics.guiHeight() - 32;


        TextUtils.renderTextFlex(guiGraphics, Component.literal(String.valueOf(experienceValue+"/"+experienceMax)),
                xOrigin,yOrigin,0.75f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.BOTTOM,
                0xFF55FF55);

        TextUtils.renderTextFlex(guiGraphics, Component.literal(String.valueOf(level)),
                xOrigin,yOrigin - 6,1f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.BOTTOM,
                0xFFFFFF22);
    }
}
