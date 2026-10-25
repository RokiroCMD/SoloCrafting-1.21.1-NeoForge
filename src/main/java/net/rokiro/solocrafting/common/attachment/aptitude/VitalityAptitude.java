package net.rokiro.solocrafting.common.attachment.aptitude;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.rokiro.solocrafting.client.registry.ModTextures;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

import java.util.List;

import static net.rokiro.solocrafting.SoloCrafting.MOD_ID;

public class VitalityAptitude extends AptitudeDefinition {

    public static final String KEY = "vitality";
    public VitalityAptitude() {
        super(KEY, "Vitality", 0xFFFFFFFF, 250, ModTextures.VITALITY_ICON_TEXTURE);
    }

    @Override
    protected List<AptitudeAttributeModifier> defineAttributeModifiers() {
        return List.of(new AptitudeAttributeModifier(
                Attributes.MAX_HEALTH,
                ResourceLocation.fromNamespaceAndPath(MOD_ID,"vitality_health_bonus"),
                AttributeModifier.Operation.ADD_VALUE,
                level -> level * 20.0
        ));
    }
}
