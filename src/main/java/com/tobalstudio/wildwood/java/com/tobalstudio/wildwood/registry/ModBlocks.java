package com.tobalstudio.wildwood.registry;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.world.PlantBlock;
import com.tobalstudio.wildwood.world.TrunkGrowthBlock;
import com.tobalstudio.wildwood.world.WebBlock;
import net.minecraft.world.level.block.SoundType;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, WildwoodMod.MOD_ID);

    static {
        plant("irish_fern");
        plant("bracken");
        plant("heather");
        plant("wildflowers");
        plant("nalca");
        plant("quila");
        plant("notro_shrub");
        plant("coiron");
        plant("fallen_leaves_tuft");
        plant("forest_mushrooms");
        register("coigue_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("coigue_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("lenga_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("lenga_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("holly_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("holly_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("ulmo_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("ulmo_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("quillay_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("quillay_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("boldo_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("boldo_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("peumo_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("peumo_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("tree_fern_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("tree_fern_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("irish_oak_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("irish_oak_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
        register("burrow", () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIRT)));
        register("rock_crevice", () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE)));
        register("hollow_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("spider_web", () -> new WebBlock(BlockBehaviour.Properties.of().noCollission().noOcclusion()
                .instabreak().sound(SoundType.WOOL)));
        register("trunk_moss", () -> new TrunkGrowthBlock(BlockBehaviour.Properties.of().noCollission().noOcclusion()
                .instabreak().sound(SoundType.MOSS)));
        register("shelf_fungus", () -> new TrunkGrowthBlock(BlockBehaviour.Properties.of().noCollission().noOcclusion()
                .instabreak().sound(SoundType.FUNGUS)));
        register("small_branch", () -> new TrunkGrowthBlock(BlockBehaviour.Properties.of().noCollission().noOcclusion()
                .instabreak().sound(SoundType.WOOD)));
        register("arrayan_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
        register("araucaria_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.SPRUCE_LOG)));
        register("araucaria_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.SPRUCE_LEAVES)));
    }

    private static void plant(String name) {
        register(name, () -> new PlantBlock(BlockBehaviour.Properties.copy(Blocks.FERN)));
    }

    private static void register(String name, Supplier<Block> supplier) {
        var block = BLOCKS.register(name, supplier);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private ModBlocks() {}
}
