package net.rokiro.solocrafting.client.registry;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.rokiro.solocrafting.SoloCrafting;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID, value = Dist.CLIENT)
public class ModKeyMappings {

    public static final KeyMapping OPEN_LEVELLING_MENU = new KeyMapping(
            "key.solo_crafting.open_levelling_menu",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_C,
            "key.categories.solo_crafting"
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event){
        event.register(OPEN_LEVELLING_MENU);
    }

}
