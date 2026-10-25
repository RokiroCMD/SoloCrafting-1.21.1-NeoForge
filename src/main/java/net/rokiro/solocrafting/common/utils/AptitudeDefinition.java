package net.rokiro.solocrafting.common.utils;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

public abstract class AptitudeDefinition {
    private final String key;
    private final String customName;
    private final String shortName;
    private final int color;
    private final int darkerColor;
    private final int maxLevel;
    private final List<AptitudeAttributeModifier> attributeModifiers;
    private final ResourceLocation iconTexture;

    public AptitudeDefinition(String key, String customName, int color, int maxLevel, ResourceLocation iconTexture) {
        this.key = key;
        this.customName = customName;
        this.color = color;
        this.darkerColor = ColorUtils.darken(color, 0.3f);
        this.maxLevel = maxLevel;
        this.attributeModifiers = defineAttributeModifiers();
        this.shortName = customName.substring(0,3).toUpperCase(Locale.ROOT);
        this.iconTexture = iconTexture;
    }

    public String getKey() { return key; }
    public String getCustomName() { return customName; }
    public String getShortName() {
        return shortName;
    }
    public int getColor() { return color; }
    public int getDarkerColor() { return darkerColor; }
    public int getMaxLevel() { return maxLevel; }
    public ResourceLocation getIconTexture() {
        return iconTexture;
    }

    public List<AptitudeAttributeModifier> getAttributeModifiers() {
        return attributeModifiers;
    }

    protected abstract List<AptitudeAttributeModifier> defineAttributeModifiers();

    public void applyAttribute(LivingEntity entity, int level) {
        for (AptitudeAttributeModifier modifier : attributeModifiers){
            if (modifier.baseAttribute() == null) continue;

            AttributeInstance attributeInstance = entity.getAttribute(modifier.baseAttribute());
            if (attributeInstance == null) continue;

            attributeInstance.removeModifier(modifier.modifierID());
            double bonus = modifier.increment().apply(level);

            attributeInstance.addPermanentModifier(new AttributeModifier(
                    modifier.modifierID(), bonus, modifier.operation()
            ));
        }
    }

    public record AptitudeAttributeModifier(
            Holder<Attribute> baseAttribute,
            ResourceLocation modifierID,
            AttributeModifier.Operation operation,
            Function<Integer, Double> increment){}

}