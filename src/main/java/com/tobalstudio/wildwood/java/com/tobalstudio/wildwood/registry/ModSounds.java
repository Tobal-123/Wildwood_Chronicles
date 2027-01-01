package com.tobalstudio.wildwood.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "wildwood");

    public static final RegistryObject<SoundEvent> SONGBIRD = register("songbird");
    public static final RegistryObject<SoundEvent> CHUCAO = register("chucao");
    public static final RegistryObject<SoundEvent> FROGS = register("frogs");
    public static final RegistryObject<SoundEvent> DRUMMING = register("drumming");
    public static final RegistryObject<SoundEvent> OWL = register("owl");
    public static final RegistryObject<SoundEvent> WIND = register("wind");
    public static final RegistryObject<SoundEvent> STREAM = register("stream");
    public static final RegistryObject<SoundEvent> RUSTLE = register("rustle");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wildwood", name)));
    }

    private ModSounds() {}
}
