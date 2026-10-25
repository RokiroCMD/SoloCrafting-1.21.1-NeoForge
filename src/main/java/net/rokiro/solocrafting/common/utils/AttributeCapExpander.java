package net.rokiro.solocrafting.common.utils;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.rokiro.solocrafting.SoloCrafting;

import java.lang.reflect.Field;

public class AttributeCapExpander {

    public static void expandCap(Holder<Attribute> attributeHolder, double newMax) {
        try {
            Attribute attribute = attributeHolder.value();
            if (!(attribute instanceof RangedAttribute rangedAttribute)) return;

            Field maxField = RangedAttribute.class.getDeclaredField("maxValue");
            maxField.setAccessible(true);
            maxField.setDouble(rangedAttribute, newMax);

        } catch (Exception e) {
            SoloCrafting.LOGGER.error("No se pudo expandir el límite de {}", attributeHolder, e);
        }
    }
}