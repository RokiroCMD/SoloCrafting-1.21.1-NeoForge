package net.rokiro.solocrafting.common.attachment.aptitude;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.rokiro.solocrafting.client.registry.ModTextures;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

import java.util.List;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

public class StrengthAptitude extends AptitudeDefinition {

    public static final String KEY = "strength";

    public StrengthAptitude() {
        super(KEY, "Strength",  0xFFed7839, 250, ModTextures.STRENGTH_ICON_TEXTURE);
    }

    @Override
    public List<AptitudeAttributeModifier> defineAttributeModifiers() {
        return List.of(
                new AptitudeAttributeModifier(
                        Attributes.ATTACK_DAMAGE,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID,"strength_damage_bonus"),
                        AttributeModifier.Operation.ADD_VALUE,
                        level -> (level * 2.0)),
                new AptitudeAttributeModifier(Attributes.ATTACK_DAMAGE,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "strength_multiplier_bonus"),
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
                        level -> (level / getMaxLevel()) * 1.5)
        );
    }
}
