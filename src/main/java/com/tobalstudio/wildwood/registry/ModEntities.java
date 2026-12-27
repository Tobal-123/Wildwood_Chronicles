package com.tobalstudio.wildwood.registry;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.entity.PuduEntity;
import com.tobalstudio.wildwood.entity.RedDeerEntity;
import com.tobalstudio.wildwood.entity.Species;
import com.tobalstudio.wildwood.entity.SpeciesAnimal;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, WildwoodMod.MOD_ID);

    public static final RegistryObject<EntityType<RedDeerEntity>> RED_DEER = ENTITIES.register("red_deer",
            () -> EntityType.Builder.of(RedDeerEntity::new, MobCategory.CREATURE)
                    .sized(1.0F, 1.5F).clientTrackingRange(10).build("red_deer"));

    public static final RegistryObject<EntityType<PuduEntity>> PUDU = ENTITIES.register("pudu",
            () -> EntityType.Builder.of(PuduEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 0.65F).clientTrackingRange(8).build("pudu"));

    public static final Map<Species, RegistryObject<EntityType<SpeciesAnimal>>> SPECIES = new EnumMap<>(Species.class);

    static {
        for (Species species : Species.values()) {
            SPECIES.put(species, ENTITIES.register(species.id(),
                    () -> EntityType.Builder.<SpeciesAnimal>of(SpeciesAnimal::new, MobCategory.CREATURE)
                            .sized(species.width, species.height).clientTrackingRange(8).build(species.id())));
        }
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(RED_DEER.get(), RedDeerEntity.createAttributes().build());
        event.put(PUDU.get(), PuduEntity.createAttributes().build());
        SPECIES.forEach((species, type) -> {
            AttributeSupplier.Builder builder = Mob.createMobAttributes()
                    .add(Attributes.MAX_HEALTH, species.health)
                    .add(Attributes.MOVEMENT_SPEED, species.speed)
                    .add(Attributes.ATTACK_DAMAGE, 2.0D)
                    .add(Attributes.FLYING_SPEED, 0.45D);
            event.put(type.get(), builder.build());
        });
    }

    private ModEntities() {}
}
