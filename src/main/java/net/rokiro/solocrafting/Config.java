package net.rokiro.solocrafting;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    // ===================== Portal world event =====================
    static {
        BUILDER.comment("Random portal world event").push("portalEvent");
    }

    public static final ModConfigSpec.BooleanValue PORTAL_EVENT_ENABLED = BUILDER
            .comment("Whether portals spawn periodically near a random player")
            .define("enabled", true);

    public static final ModConfigSpec.IntValue PORTAL_EVENT_INTERVAL_MINUTES = BUILDER
            .comment("Minutes between portal events")
            .defineInRange("intervalMinutes", 30, 1, 24 * 60);

    public static final ModConfigSpec.IntValue PORTAL_SPAWN_MIN_DISTANCE = BUILDER
            .comment("Minimum horizontal distance (blocks) from the chosen player")
            .defineInRange("minDistance", 6, 1, 64);

    public static final ModConfigSpec.IntValue PORTAL_SPAWN_MAX_DISTANCE = BUILDER
            .comment("Maximum horizontal distance (blocks) from the chosen player")
            .defineInRange("maxDistance", 16, 2, 128);

    // Rank weights (relative probabilities)
    public static final ModConfigSpec.IntValue PORTAL_WEIGHT_C = BUILDER
            .comment("Spawn weight for Rank C portals (smallest, blue)")
            .defineInRange("weightRankC", 45, 0, 1000);

    public static final ModConfigSpec.IntValue PORTAL_WEIGHT_B = BUILDER
            .comment("Spawn weight for Rank B portals (medium-small, blue)")
            .defineInRange("weightRankB", 35, 0, 1000);

    public static final ModConfigSpec.IntValue PORTAL_WEIGHT_A = BUILDER
            .comment("Spawn weight for Rank A portals (large, blue)")
            .defineInRange("weightRankA", 15, 0, 1000);

    public static final ModConfigSpec.IntValue PORTAL_WEIGHT_S = BUILDER
            .comment("Spawn weight for Rank S portals (largest, red)")
            .defineInRange("weightRankS", 5, 0, 1000);

    // Dungeon variant id range
    public static final ModConfigSpec.IntValue PORTAL_DUNGEON_VARIANT_MIN = BUILDER
            .comment("Minimum dungeon variant ID (determines template type_N to generate)")
            .defineInRange("variantMin", 1, 1, 1000);

    public static final ModConfigSpec.IntValue PORTAL_DUNGEON_VARIANT_MAX = BUILDER
            .comment("Maximum dungeon variant ID (determines template type_N to generate)")
            .defineInRange("variantMax", 2, 1, 1000);

    static {
        BUILDER.pop();
    }

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }
}
