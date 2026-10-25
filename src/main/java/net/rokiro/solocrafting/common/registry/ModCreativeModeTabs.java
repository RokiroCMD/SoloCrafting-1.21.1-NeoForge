package net.rokiro.solocrafting.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rokiro.solocrafting.SoloCrafting;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoloCrafting.MOD_ID);

    public static final Supplier<CreativeModeTab> DEBUG_ITEMS_TAB = CREATIVE_MOD_TAB.register(
            "debug_items_tab",() -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DEBUG_ITEM.get()))
                    .title(Component.literal("Debug"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.DEBUG_ITEM);
                        output.accept(ModItems.CHARACTER_RESET_ITEM);
                    })
                    .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MOD_TAB.register(eventBus);
    }
}
