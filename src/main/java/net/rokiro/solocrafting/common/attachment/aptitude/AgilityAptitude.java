package net.rokiro.solocrafting.common.attachment.aptitude;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.rokiro.solocrafting.client.registry.ModTextures;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

import java.util.List;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

public class AgilityAptitude extends AptitudeDefinition {
    public static final String KEY = "agility";

    public AgilityAptitude() {
        super(KEY, "Agility", 0xFF62fa57, 250, ModTextures.AGILITY_ICON_TEXTURE);
    }

    @Override
    protected List<AptitudeAttributeModifier> defineAttributeModifiers() {
        return List.of(
                new AptitudeAttributeModifier(
                    Attributes.MOVEMENT_SPEED,
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "agility_speed_bonus"),
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE,
                level -> (level / (double) getMaxLevel() ) *  2.0
                ),
                new AptitudeAttributeModifier(
                    NeoForgeMod.SWIM_SPEED,
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "agility_swim_bonus"),
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE,
                    level -> (level / (double) getMaxLevel() ) *  1.75
                ),
                new AptitudeAttributeModifier(
                        Attributes.GRAVITY,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "agility_gravity_bonus"),
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE,
                        level -> (level / (double) getMaxLevel() ) *  0.85
                ),
                new AptitudeAttributeModifier(
                        Attributes.JUMP_STRENGTH,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "agility_jump_bonus"),
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE,
                        level -> (level / (double) getMaxLevel() ) *  0.55
                ),
                new AptitudeAttributeModifier(
                        Attributes.STEP_HEIGHT,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "agility_step_bonus"),
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE,
                        level ->  Math.min (0.8, (level / (double) getMaxLevel())  *  1.8)
                )

        );
    }
}
