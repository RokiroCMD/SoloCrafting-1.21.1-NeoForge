package net.rokiro.solocrafting.client.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.rokiro.solocrafting.client.hud.component.ProgressBarComponent;

public class CustomHealthBarRenderer {

    public static ProgressBarComponent healthBarComponent;


    public static void init() {
        healthBarComponent = new ProgressBarComponent(81, 8, 20,0xFFB5051A, ProgressBarComponent.ORIENTATION.RIGHT);
    }

    static float lastHealth = -1f;
    static float lastMaxHealth = -1f;
    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker){

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        Player player = mc.player;
        if (player.isCreative() || player.isSpectator()) return;

        int xOrigin = guiGraphics.guiWidth() / 2 - 91;
        int yOrigin = guiGraphics.guiHeight() - 24;
        float maxHealth = player.getMaxHealth()  + player.getAbsorptionAmount();
        float health = (float) (Math.ceil(player.getHealth()  + player.getAbsorptionAmount()));
        if (lastMaxHealth != maxHealth | lastHealth != health){
            lastMaxHealth = maxHealth;
            lastHealth = health;
            updatePlayerHealth();
        }
        if (lastHealth>=0){
            healthBarComponent.render(guiGraphics, deltaTracker.getGameTimeDeltaTicks(), xOrigin, yOrigin);
        }

    }

    private static void updatePlayerHealth() {
        try{
            healthBarComponent.changeValueMax((int) lastHealth, (int) lastMaxHealth);
        } catch (Exception ignore){}
    }


}
