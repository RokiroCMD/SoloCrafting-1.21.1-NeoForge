package net.rokiro.solocrafting.common.attachment.aptitude;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.rokiro.solocrafting.client.registry.ModTextures;
import net.rokiro.solocrafting.common.registry.ModAttributes;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

import java.util.List;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

public class IntelligenceAptitude extends AptitudeDefinition {
    public static final String KEY = "intelligence";

    public IntelligenceAptitude() {
        super(KEY, "Intelligence", 0xFF5930f0, 250, ModTextures.INTELLIGENCE_ICON_TEXTURE);
    }

    @Override
    protected List<AptitudeAttributeModifier> defineAttributeModifiers() {
        return List.of(
                new AptitudeAttributeModifier(
                        ModAttributes.MAX_MANA,
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "intelligence_mana_bonus"),
                        AttributeModifier.Operation.ADD_VALUE,
                        level -> (double) (level * 10)
                ));
    }
}
