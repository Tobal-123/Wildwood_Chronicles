package com.tobalstudio.wildwood.culture;

import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import java.util.function.Supplier;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.ArrayList;
import java.util.List;

/** The cultural villager entity and the carved friezes of the Greek and Egyptian towns. */
public final class MythCultures {
    private static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, WildwoodMod.MOD_ID);
    private static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, WildwoodMod.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WildwoodMod.MOD_ID);
    private static final List<RegistryObject<Item>> FRIEZES = new ArrayList<>();

    public static final RegistryObject<EntityType<CultureVillager>> VILLAGER = ENTITIES.register("culture_villager",
            () -> EntityType.Builder.<CultureVillager>of(CultureVillager::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F).clientTrackingRange(10).build("wildwood:culture_villager"));

    public static final RegistryObject<EntityType<CultureZombieVillager>> ZOMBIE =
            ENTITIES.register("culture_zombie_villager",
                    () -> EntityType.Builder.<CultureZombieVillager>of(CultureZombieVillager::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F).clientTrackingRange(8).build("wildwood:culture_zombie_villager"));

    static {
        for (String name : new String[] {"greek_meander", "greek_wave", "egyptian_hieroglyph",
                "egyptian_lotus", "egyptian_geometric",
                "egyptian_mural", "egyptian_mural_offering", "greek_fresco"}) {
            RegistryObject<Block> block = BLOCKS.register(name,
                    () -> new Block(BlockBehaviour.Properties.copy(Blocks.SMOOTH_SANDSTONE)));
            FRIEZES.add(ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())));
        }
    }

    private static RegistryObject<Block> block(String name, Supplier<Block> factory) {
        RegistryObject<Block> block = BLOCKS.register(name, factory);
        FRIEZES.add(ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())));
        return block;
    }

    private static BlockBehaviour.Properties stone() {
        return BlockBehaviour.Properties.copy(Blocks.SMOOTH_SANDSTONE);
    }

    static {
        block("greek_column", () -> new DecorBlock(stone().noOcclusion(), 3, 16));
        block("greek_doric_capital", () -> new DecorBlock(stone().noOcclusion(), 0, 16));
        block("greek_ionic_capital", () -> new DecorBlock(stone().noOcclusion(), 0, 16));
        block("greek_corinthian_capital", () -> new DecorBlock(stone().noOcclusion(), 0, 16));
        block("greek_mosaic", () -> new Block(stone()));
        RegistryObject<Block> tiles = block("greek_roof_tiles", () -> new Block(stone()));
        block("greek_roof_tile_stairs",
                () -> new StairBlock(() -> tiles.get().defaultBlockState(), stone()));
        block("amphora", () -> new DecorBlock(stone().noOcclusion(), 4, 15));
        block("egyptian_column", () -> new DecorBlock(stone().noOcclusion(), 3, 16));
        block("egyptian_lotus_capital", () -> new DecorBlock(stone().noOcclusion(), 0, 16));
        block("reed_basket", () -> new DecorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).noOcclusion(),
                2, 9));
        block("palm_mat", () -> new CarpetBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_CARPET)));
        block("linen_awning", () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));
    }

    private MythCultures() {}

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent event) ->
                event.put(VILLAGER.get(), Villager.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent event) ->
                event.put(ZOMBIE.get(), Zombie.createAttributes().build()));
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
                FRIEZES.forEach(event::accept);
            }
        });
    }
}
