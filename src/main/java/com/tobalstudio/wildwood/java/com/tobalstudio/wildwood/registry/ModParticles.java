package com.tobalstudio.wildwood.registry;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, "wildwood");

    public static final RegistryObject<SimpleParticleType> BUTTERFLY = register("butterfly");
    public static final RegistryObject<SimpleParticleType> FIREFLY = register("firefly");
    public static final RegistryObject<SimpleParticleType> DRAGONFLY = register("dragonfly");
    public static final RegistryObject<SimpleParticleType> FALLING_LEAF = register("falling_leaf");

    public static final RegistryObject<SimpleParticleType> BEETLE = register("beetle");

    private static RegistryObject<SimpleParticleType> register(String name) {
        return PARTICLES.register(name, () -> new SimpleParticleType(false));
    }

    private ModParticles() {}
}
