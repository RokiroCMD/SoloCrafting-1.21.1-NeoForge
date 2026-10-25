package net.rokiro.solocrafting.common.item.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.rokiro.solocrafting.common.manager.AptitudeManger;
import net.rokiro.solocrafting.common.manager.ProgressionManager;

public class CharacterResetItem extends Item {
    public CharacterResetItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (!usedHand.equals(InteractionHand.MAIN_HAND)) return super.use(level, player, usedHand);
        if (level.isClientSide()) return super.use(level, player, usedHand);

        ProgressionManager.reset(player);
        AptitudeManger.resetAllAttributes(player);

        return super.use(level, player, usedHand);
    }

}
