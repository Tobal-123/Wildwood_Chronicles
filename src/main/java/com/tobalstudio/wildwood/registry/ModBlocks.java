package com.tobalstudio.wildwood.registry;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.world.PlantBlock;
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
