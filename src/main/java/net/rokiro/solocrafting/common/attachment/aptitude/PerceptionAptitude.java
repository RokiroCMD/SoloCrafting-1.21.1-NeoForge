package net.rokiro.solocrafting.common.attachment.aptitude;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.rokiro.solocrafting.client.registry.ModTextures;
import net.rokiro.solocrafting.common.registry.ModAttributes;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

import java.util.List;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

public class PerceptionAptitude extends AptitudeDefinition {
    public static final String KEY = "perception";

    public PerceptionAptitude() {
        super(KEY, "Perception", 0xFFfcdd2d, 250, ModTextures.PERCEPTION_ICON_TEXTURE);
    }

    @Override
    protected List<AptitudeAttributeModifier> defineAttributeModifiers() {
        return List.of(
                new AptitudeAttributeModifier(
                        ModAttributes.MAX_FATIGUE,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "perception_fatigue_bonus"),
                        AttributeModifier.Operation.ADD_VALUE,
                        level -> (double) (level * 5)
                ));
    }
}
