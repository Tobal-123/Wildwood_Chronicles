package com.tobalstudio.wildwood.registry;

import com.tobalstudio.wildwood.WildwoodMod;
import com.tobalstudio.wildwood.entity.PuduEntity;
import com.tobalstudio.wildwood.entity.RedDeerEntity;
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

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(RED_DEER.get(), RedDeerEntity.createAttributes().build());
        event.put(PUDU.get(), PuduEntity.createAttributes().build());
    }

    private ModEntities() {}
}
