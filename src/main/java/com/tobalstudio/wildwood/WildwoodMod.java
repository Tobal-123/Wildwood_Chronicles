package com.tobalstudio.wildwood;

import com.tobalstudio.wildwood.registry.ModEntities;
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
        bus.addListener(ModEntities::registerAttributes);
        bus.addListener(ModItems::addToCreativeTabs);
    }
}
