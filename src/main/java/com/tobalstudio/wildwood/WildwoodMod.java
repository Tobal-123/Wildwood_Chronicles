package com.tobalstudio.wildwood;

import com.tobalstudio.wildwood.registry.ModBlocks;
import com.tobalstudio.wildwood.registry.ModEntities;
import com.tobalstudio.wildwood.world.DensityFilter;
import com.tobalstudio.wildwood.world.SpawnRules;
import com.tobalstudio.wildwood.world.WildwoodRegion;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import terrablender.api.Regions;
import com.tobalstudio.wildwood.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(WildwoodMod.MOD_ID)
public class WildwoodMod {
    public static final String MOD_ID = "wildwood";

    public WildwoodMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        DensityFilter.TYPES.register(bus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        bus.addListener(SpawnRules::register);
        bus.addListener(this::setup);
        bus.addListener(ModEntities::registerAttributes);
        bus.addListener(ModItems::addToCreativeTabs);
    }

    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            if (Config.IRELAND.get()) {
                Regions.register(WildwoodRegion.ireland());
            }
            if (Config.CHILE.get()) {
                Regions.register(WildwoodRegion.chile());
            }
        });
    }
}
