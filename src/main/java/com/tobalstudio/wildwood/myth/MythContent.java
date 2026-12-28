package com.tobalstudio.wildwood.myth;

import com.tobalstudio.wildwood.WildwoodMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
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

    public static final RegistryObject<EntityType<Minotaur>> MINOTAUR = ENTITIES.register("minotaur",
            () -> EntityType.Builder.of(Minotaur::new, MobCategory.MONSTER).sized(1.4F, 2.8F)
                    .clientTrackingRange(10).build("wildwood:minotaur"));
    public static final RegistryObject<Item> MINOTAUR_EGG = ITEMS.register("minotaur_spawn_egg",
            () -> new ForgeSpawnEggItem(MINOTAUR, 0x4A2C1A, 0xD8C39A, new Item.Properties()));
    public static final RegistryObject<SoundEvent> IDLE = sound("entity.minotaur.idle");
    public static final RegistryObject<SoundEvent> HURT = sound("entity.minotaur.hurt");
    public static final RegistryObject<SoundEvent> DEATH = sound("entity.minotaur.death");
    public static final RegistryObject<SoundEvent> CHARGE = sound("entity.minotaur.charge");

    public static final RegistryObject<EntityType<Chimera>> CHIMERA = ENTITIES.register("chimera",
            () -> EntityType.Builder.of(Chimera::new, MobCategory.MONSTER).sized(1.4F, 1.8F)
                    .clientTrackingRange(10).build("wildwood:chimera"));
    public static final RegistryObject<Item> CHIMERA_EGG = ITEMS.register("chimera_spawn_egg",
            () -> new ForgeSpawnEggItem(CHIMERA, 0xB07A35, 0x4F7A3A, new Item.Properties()));

    public static final RegistryObject<EntityType<Manticore>> MANTICORE = ENTITIES.register("manticore",
            () -> EntityType.Builder.of(Manticore::new, MobCategory.MONSTER).sized(1.4F, 1.6F)
                    .clientTrackingRange(10).build("wildwood:manticore"));
    public static final RegistryObject<Item> MANTICORE_EGG = ITEMS.register("manticore_spawn_egg",
            () -> new ForgeSpawnEggItem(MANTICORE, 0xA83E28, 0xE0B48C, new Item.Properties()));

    public static final RegistryObject<EntityType<Griffin>> GRIFFIN = ENTITIES.register("griffin",
            () -> EntityType.Builder.of(Griffin::new, MobCategory.MONSTER).sized(1.5F, 1.9F)
                    .clientTrackingRange(10).build("wildwood:griffin"));
    public static final RegistryObject<Item> GRIFFIN_EGG = ITEMS.register("griffin_spawn_egg",
            () -> new ForgeSpawnEggItem(GRIFFIN, 0xEDE6D6, 0xC08A2E, new Item.Properties()));

    public static final RegistryObject<EntityType<Scylla>> SCYLLA = ENTITIES.register("scylla",
            () -> EntityType.Builder.of(Scylla::new, MobCategory.MONSTER).sized(2.2F, 3.5F)
                    .clientTrackingRange(12).build("wildwood:scylla"));
    public static final RegistryObject<Item> SCYLLA_EGG = ITEMS.register("scylla_spawn_egg",
            () -> new ForgeSpawnEggItem(SCYLLA, 0x2F5D62, 0xB23A48, new Item.Properties()));

    public static final RegistryObject<EntityType<Charybdis>> CHARYBDIS = ENTITIES.register("charybdis",
            () -> EntityType.Builder.of(Charybdis::new, MobCategory.MONSTER).sized(2.5F, 1.5F)
                    .clientTrackingRange(12).build("wildwood:charybdis"));
    public static final RegistryObject<Item> CHARYBDIS_EGG = ITEMS.register("charybdis_spawn_egg",
            () -> new ForgeSpawnEggItem(CHARYBDIS, 0x14304A, 0x7FD1D8, new Item.Properties()));

    static {
        for (String beast : new String[] {"chimera", "manticore", "griffin", "scylla", "charybdis"}) {
            for (String kind : new String[] {"idle", "hurt", "death", "attack"}) {
                sound("entity." + beast + "." + kind);
            }
        }
    }

    private MythContent() {}

    private static RegistryObject<SoundEvent> sound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                new ResourceLocation(WildwoodMod.MOD_ID, name)));
    }

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
        ITEMS.register(bus);
        SOUNDS.register(bus);
        bus.addListener((EntityAttributeCreationEvent event) ->
                event.put(MINOTAUR.get(), Minotaur.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent event) -> {
            event.put(CHIMERA.get(), Chimera.createAttributes().build());
            event.put(MANTICORE.get(), Manticore.createAttributes().build());
            event.put(GRIFFIN.get(), Griffin.createAttributes().build());
            event.put(SCYLLA.get(), Scylla.createAttributes().build());
            event.put(CHARYBDIS.get(), Charybdis.createAttributes().build());
        });
        bus.addListener((SpawnPlacementRegisterEvent event) -> {
            event.register(CHIMERA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    MythBeast::canSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
            event.register(MANTICORE.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    MythBeast::canSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        });
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                event.accept(MINOTAUR_EGG);
                event.accept(CHIMERA_EGG);
                event.accept(MANTICORE_EGG);
                event.accept(GRIFFIN_EGG);
                event.accept(SCYLLA_EGG);
                event.accept(CHARYBDIS_EGG);
            }
        });
    }
}
