package net.rokiro.solocrafting.common.registry;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rokiro.solocrafting.SoloCrafting;
import net.rokiro.solocrafting.common.item.custom.CharacterResetItem;
import net.rokiro.solocrafting.common.item.custom.DebugItem;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SoloCrafting.MOD_ID);

    public static final DeferredItem<Item> DEBUG_ITEM = ITEMS.register("debug",
            () -> new DebugItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> CHARACTER_RESET_ITEM = ITEMS.register("character_reset",
            () -> new CharacterResetItem(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}
