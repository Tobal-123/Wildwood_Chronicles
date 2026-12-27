package com.tobalstudio.wildwood.registry;

import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, WildwoodMod.MOD_ID);

    public static final RegistryObject<Item> RED_DEER_SPAWN_EGG = ITEMS.register("red_deer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RED_DEER, 0x8B4A2B, 0xD9B38C, new Item.Properties()));
    public static final RegistryObject<Item> PUDU_SPAWN_EGG = ITEMS.register("pudu_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PUDU, 0x6E3B22, 0x2E1C12, new Item.Properties()));

    public static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(RED_DEER_SPAWN_EGG);
            event.accept(PUDU_SPAWN_EGG);
        }
    }

    private ModItems() {}
}
