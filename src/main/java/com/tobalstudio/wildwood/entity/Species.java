package com.tobalstudio.wildwood.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/** Data for every species that shares the generic animal class. */
public enum Species {
    MARTEN(0.300F, 0.350F, 8, 0.3D, Items.SWEET_BERRIES, SoundEvents.FOX_AMBIENT,
            0x6b4024, 0xe8c46a, "climb,hunt,hollow"),
    BADGER(0.510F, 0.510F, 14, 0.22D, Items.CARROT, SoundEvents.FOX_SNIFF,
            0x7c7c80, 0xd8d6d0, "night,burrow"),
    RED_SQUIRREL(0.300F, 0.300F, 5, 0.32D, Items.WHEAT_SEEDS, SoundEvents.RABBIT_AMBIENT,
            0xb4561e, 0xf0dcc0, "climb,shy,hollow"),
    IRISH_STOAT(0.300F, 0.300F, 6, 0.33D, Items.CHICKEN, SoundEvents.FOX_AMBIENT,
            0x8a5a30, 0xefe4c8, "hunt"),
    OTTER(0.350F, 0.320F, 10, 0.25D, Items.COD, SoundEvents.DOLPHIN_AMBIENT,
            0x63462f, 0xc2a888, "water"),
    HEDGEHOG(0.320F, 0.300F, 6, 0.18D, Items.SWEET_BERRIES, SoundEvents.RABBIT_AMBIENT,
            0x6e5a44, 0xc8b090, "night,shy,burrow"),
    CULPEO(0.410F, 0.810F, 14, 0.31D, Items.CHICKEN, SoundEvents.FOX_AMBIENT,
            0xa86a3a, 0xe8d8c0, "hunt"),
    CHILLA(0.310F, 0.590F, 10, 0.32D, Items.CHICKEN, SoundEvents.FOX_SCREECH,
            0x9a938a, 0xddd6c8, "hunt"),
    DARWINS_FOX(0.350F, 0.370F, 10, 0.28D, Items.SWEET_BERRIES, SoundEvents.FOX_SNIFF,
            0x4a3830, 0xa8663c, "hunt,shy,night"),
    HUEMUL(0.570F, 1.190F, 20, 0.25D, Items.WHEAT, SoundEvents.GOAT_AMBIENT,
            0x7a6048, 0xd8c8a8, "shy,antler"),
    GUIGNA(0.300F, 0.330F, 8, 0.3D, Items.CHICKEN, SoundEvents.CAT_AMBIENT,
            0xa88a5c, 0xe4d4b0, "climb,hunt,night"),
    MONITO_DEL_MONTE(0.300F, 0.300F, 4, 0.22D, Items.SWEET_BERRIES, SoundEvents.BAT_AMBIENT,
            0x8a8072, 0xe0d8c4, "climb,night,shy,hollow"),
    GUANACO(0.570F, 1.810F, 22, 0.27D, Items.WHEAT, SoundEvents.LLAMA_AMBIENT,
            0xb8763c, 0xf0e6d4, "herd"),
    VICUNA(0.390F, 1.420F, 14, 0.3D, Items.WHEAT, SoundEvents.LLAMA_AMBIENT,
            0xd29a58, 0xf6eede, "herd,shy"),
    VISCACHA(0.300F, 0.330F, 6, 0.28D, Items.WHEAT, SoundEvents.RABBIT_AMBIENT,
            0xa89a80, 0xded2b8, "shy,herd,rock"),
    DEGU(0.300F, 0.300F, 4, 0.3D, Items.WHEAT_SEEDS, SoundEvents.RABBIT_AMBIENT,
            0x9a7444, 0xe4cc9c, "shy,herd,rock"),
    CHUNGUNGO(0.300F, 0.300F, 9, 0.24D, Items.COD, SoundEvents.DOLPHIN_AMBIENT,
            0x4e3a2c, 0x8a7460, "water,shy"),
    DARWINS_FROG(0.300F, 0.300F, 3, 0.18D, Items.SPIDER_EYE, SoundEvents.FROG_AMBIENT,
            0x4c8c34, 0xd8c870, "water"),
    EMERALD_FROG(0.300F, 0.300F, 3, 0.2D, Items.SPIDER_EYE, SoundEvents.FROG_AMBIENT,
            0x1e9a5a, 0xa8d8a0, "water,night"),
    FOUR_EYED_FROG(0.300F, 0.300F, 3, 0.18D, Items.SPIDER_EYE, SoundEvents.FROG_AMBIENT,
            0x8a7a4a, 0xd8d0b0, "water"),
    ROBIN(0.300F, 0.300F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_AMBIENT,
            0x7a6448, 0xddd4c4, "fly"),
    WREN(0.300F, 0.300F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_AMBIENT,
            0x7a4a26, 0xc8a678, "fly"),
    BLACKBIRD(0.300F, 0.330F, 4, 0.2D, Items.SWEET_BERRIES, SoundEvents.PARROT_AMBIENT,
            0x181616, 0x221e1e, "fly"),
    EURASIAN_JAY(0.310F, 0.390F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_WITCH,
            0xb88a78, 0xc8a090, "fly"),
    BARN_OWL(0.420F, 0.800F, 4, 0.2D, Items.RABBIT, SoundEvents.PARROT_IMITATE_PHANTOM,
            0xc89a5c, 0xf8f4ec, "fly,night,hollow"),
    WOODPECKER(0.300F, 0.300F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_SKELETON,
            0x161414, 0xe8e0d4, "fly"),
    CHUCAO(0.300F, 0.370F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_VEX,
            0x4a3624, 0x8a8884, "fly"),
    HUET_HUET(0.370F, 0.440F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_VINDICATOR,
            0x221a18, 0x6a2c18, "fly"),
    MAGELLANIC_WOODPECKER(0.370F, 0.480F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_SKELETON,
            0x121010, 0x181414, "fly"),
    IBIS(0.470F, 0.790F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_GUARDIAN,
            0x8a8a90, 0xd8b070, "fly"),
    QUELTEHUE(0.330F, 0.610F, 4, 0.2D, Items.WHEAT_SEEDS, SoundEvents.PARROT_IMITATE_PILLAGER,
            0x8a7a64, 0xf0ece4, "fly"),
    CACHANA(0.300F, 0.330F, 4, 0.2D, Items.SWEET_BERRIES, SoundEvents.PARROT_AMBIENT,
            0x3c8a30, 0x6a8a30, "fly,herd"),
    CONDOR(1.020F, 1.380F, 30, 0.2D, Items.ROTTEN_FLESH, SoundEvents.PARROT_IMITATE_GHAST,
            0x181616, 0x221e1e, "fly,shy");

    public final float width, height;
    public final int health, eggBase, eggSpots;
    public final double speed;
    public final Item food;
    public final SoundEvent sound;
    private final String flags;

    Species(float width, float height, int health, double speed, Item food, SoundEvent sound,
            int eggBase, int eggSpots, String flags) {
        this.width = width;
        this.height = height;
        this.health = health;
        this.speed = speed;
        this.food = food;
        this.sound = sound;
        this.eggBase = eggBase;
        this.eggSpots = eggSpots;
        this.flags = "," + flags + ",";
    }

    public boolean is(String flag) {
        return flags.contains("," + flag + ",");
    }

    public String id() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }

    /** Looked up from the type because goals are registered inside the Mob constructor. */
    public static Species of(EntityType<?> type) {
        return valueOf(EntityType.getKey(type).getPath().toUpperCase(java.util.Locale.ROOT));
    }
}
