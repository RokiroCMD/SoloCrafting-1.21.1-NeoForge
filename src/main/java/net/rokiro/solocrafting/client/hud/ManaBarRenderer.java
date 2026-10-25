package net.rokiro.solocrafting.client.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.rokiro.solocrafting.client.hud.component.ProgressBarComponent;
import net.rokiro.solocrafting.common.manager.ManaManager;

public class ManaBarRenderer {

    public static ProgressBarComponent manaBarComponent;

    static float lastMana;
    static float lastMaxMana;
    public static void init() {
        manaBarComponent = new ProgressBarComponent(81, 8, 50,0xFF199EC9, ProgressBarComponent.ORIENTATION.LEFT);
    }

    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker){
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        Player player = mc.player;
        if (player.isCreative() || player.isSpectator()) return;

        int xOrigin = guiGraphics.guiWidth() / 2 + 91;
        int yOrigin = guiGraphics.guiHeight() - 24;

        float maxMana = ManaManager.getMaxMana(player);
        float mana = ManaManager.getMana(player);
        if (lastMaxMana != maxMana || lastMana != mana) {
            lastMaxMana = maxMana;
            lastMana = mana;
            updatePlayerMana();
        }
        manaBarComponent.render(guiGraphics, deltaTracker.getGameTimeDeltaTicks(), xOrigin, yOrigin);
    }

    private static void updatePlayerMana(){
        try{
            manaBarComponent.changeValueMax((int) lastMana, (int) lastMaxMana);
        } catch (Exception ignore){}
    }
}
