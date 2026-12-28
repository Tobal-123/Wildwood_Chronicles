package com.tobalstudio.wildwood.myth;

import com.tobalstudio.wildwood.WildwoodMod;
import java.lang.reflect.Constructor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Greek and Egyptian villagers, and the Minotaur. */
public final class MythContent {
    private static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, WildwoodMod.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WildwoodMod.MOD_ID);
    private static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, WildwoodMod.MOD_ID);
    private static final DeferredRegister<VillagerType> VILLAGER_TYPES =
            DeferredRegister.create(Registries.VILLAGER_TYPE, WildwoodMod.MOD_ID);

    public static final RegistryObject<EntityType<Minotaur>> MINOTAUR = ENTITIES.register("minotaur",
            () -> EntityType.Builder.of(Minotaur::new, MobCategory.MONSTER).sized(1.4F, 2.8F)
                    .clientTrackingRange(10).build("wildwood:minotaur"));
    public static final RegistryObject<Item> MINOTAUR_EGG = ITEMS.register("minotaur_spawn_egg",
            () -> new ForgeSpawnEggItem(MINOTAUR, 0x4A2C1A, 0xD8C39A, new Item.Properties()));
    public static final RegistryObject<SoundEvent> IDLE = sound("entity.minotaur.idle");
    public static final RegistryObject<SoundEvent> HURT = sound("entity.minotaur.hurt");
    public static final RegistryObject<SoundEvent> DEATH = sound("entity.minotaur.death");
    public static final RegistryObject<SoundEvent> CHARGE = sound("entity.minotaur.charge");

    static {
        VILLAGER_TYPES.register("greek", () -> villagerType("greek"));
        VILLAGER_TYPES.register("egyptian", () -> villagerType("egyptian"));
    }

    private MythContent() {}

    private static RegistryObject<SoundEvent> sound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                new ResourceLocation(WildwoodMod.MOD_ID, name)));
    }

    /** The vanilla constructor is private; reflection on a constructor needs no mappings. */
    private static VillagerType villagerType(String name) {
        try {
            Constructor<VillagerType> constructor = VillagerType.class.getDeclaredConstructor(String.class);
            constructor.setAccessible(true);
            return constructor.newInstance(name);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create villager type " + name, e);
        }
    }

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
        ITEMS.register(bus);
        SOUNDS.register(bus);
        VILLAGER_TYPES.register(bus);
        bus.addListener((EntityAttributeCreationEvent event) ->
                event.put(MINOTAUR.get(), Minotaur.createAttributes().build()));
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                event.accept(MINOTAUR_EGG);
            }
        });
    }
}
