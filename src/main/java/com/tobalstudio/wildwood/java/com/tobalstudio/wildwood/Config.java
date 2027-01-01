package com.tobalstudio.wildwood;

import net.minecraftforge.common.ForgeConfigSpec;

/** config/wildwood-common.toml */
public final class Config {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.DoubleValue FAUNA_DENSITY, VEGETATION_DENSITY, PARTICLE_DENSITY;
    public static final ForgeConfigSpec.BooleanValue IRELAND, CHILE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        FAUNA_DENSITY = builder.comment("Share of natural animal spawns that happen")
                .defineInRange("faunaDensity", 1.0D, 0.0D, 1.0D);
        VEGETATION_DENSITY = builder.comment("Share of plants and trees placed in new chunks")
                .defineInRange("vegetationDensity", 1.0D, 0.0D, 1.0D);
        PARTICLE_DENSITY = builder.comment("Insects, leaves and drops around the player")
                .defineInRange("particleDensity", 1.0D, 0.0D, 1.0D);
        IRELAND = builder.comment("Generate the Emerald Isles biomes").define("emeraldIsles", true);
        CHILE = builder.comment("Generate the Southern Wilds biomes").define("southernWilds", true);
        SPEC = builder.build();
    }

    private Config() {}
}
