package com.tobalstudio.wildwood.client;

import com.tobalstudio.wildwood.Config;
import com.tobalstudio.wildwood.registry.ModParticles;
import com.tobalstudio.wildwood.registry.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Client-only insects, leaves, drops, ambient sounds and mist. */
@Mod.EventBusSubscriber(modid = "wildwood", value = Dist.CLIENT)
public final class Ambience {
    private static String biome(ClientLevel level, BlockPos pos) {
        return level.getBiome(pos).unwrapKey()
                .filter(key -> key.location().getNamespace().equals("wildwood"))
                .map(key -> key.location().getPath()).orElse("");
    }

    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END || mc.level == null || mc.player == null || mc.isPaused()) {
            return;
        }
        ClientLevel level = mc.level;
        String here = biome(level, mc.player.blockPosition());
        if (here.isEmpty()) {
            return;
        }
        RandomSource random = level.random;
        boolean dry = !level.isRaining();
        // the client does not update isDay(), so use the clock
        boolean day = level.getDayTime() % 24000L < 13000L;
        for (int i = 0; i < 6; i++) {
            if (random.nextDouble() >= Config.PARTICLE_DENSITY.get()) {
                continue;
            }
            BlockPos column = mc.player.blockPosition().offset(random.nextInt(33) - 16, 0, random.nextInt(33) - 16);
            BlockPos ground = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column);
            BlockPos pos = ground.above(random.nextInt(3));
            BlockState below = level.getBlockState(ground.below());
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + random.nextDouble();
            double z = pos.getZ() + random.nextDouble();
            if (level.getFluidState(ground.below()).is(FluidTags.WATER)) {
                if (dry && day && random.nextInt(12) == 0) {
                    level.addParticle(ModParticles.DRAGONFLY.get(), x, y, z, 0, 0, 0);
                }
            } else if (dry && !day && random.nextInt(6) == 0) {
                level.addParticle(ModParticles.FIREFLY.get(), x, y, z, 0, 0, 0);
            } else if (dry && day && random.nextInt(40) == 0) {
                level.addParticle(ModParticles.BUTTERFLY.get(), x, y, z, 0, 0, 0);
            } else if (!dry && below.is(BlockTags.LEAVES) && random.nextInt(4) == 0) {
                level.addParticle(ParticleTypes.DRIPPING_WATER, x, ground.getY(), z, 0, 0, 0);
            }
            BlockPos high = ground.above(3 + random.nextInt(8));
            if (level.getBlockState(high).is(BlockTags.LEAVES) && level.isEmptyBlock(high.below())
                    && random.nextInt(25) == 0) {
                level.addParticle(ModParticles.FALLING_LEAF.get(), x, high.getY() - 0.1D, z, 0, 0, 0);
            }
        }
        // small insects crawling beside nearby trunks
        for (int i = 0; dry && i < 12; i++) {
            BlockPos log = mc.player.blockPosition().offset(random.nextInt(17) - 8, random.nextInt(5) - 1,
                    random.nextInt(17) - 8);
            net.minecraft.core.Direction side = net.minecraft.core.Direction.Plane.HORIZONTAL.getRandomDirection(random);
            if (level.getBlockState(log).is(BlockTags.LOGS) && level.isEmptyBlock(log.relative(side))
                    && random.nextDouble() < 0.15D * Config.PARTICLE_DENSITY.get()) {
                level.addParticle(ModParticles.BEETLE.get(),
                        log.getX() + 0.5D + side.getStepX() * 0.56D, log.getY() + random.nextDouble(),
                        log.getZ() + 0.5D + side.getStepZ() * 0.56D, 0, 0, 0);
            }
        }
        if (random.nextInt(140) == 0) {
            boolean chile = here.startsWith("valdivian") || here.startsWith("magellanic");
            SoundEvent sound = switch (random.nextInt(5)) {
                case 0 -> ModSounds.WIND.get();
                case 1 -> ModSounds.RUSTLE.get();
                case 2 -> level.isRaining() || here.contains("peat") ? ModSounds.FROGS.get() : ModSounds.STREAM.get();
                case 3 -> !day ? ModSounds.OWL.get()
                        : chile ? ModSounds.CHUCAO.get() : ModSounds.SONGBIRD.get();
                default -> chile ? ModSounds.DRUMMING.get() : ModSounds.WIND.get();
            };
            // random direction, distance and volume, so sounds do not come from one spot
            level.playLocalSound(mc.player.getX() + random.nextInt(41) - 20, mc.player.getY() + random.nextInt(8),
                    mc.player.getZ() + random.nextInt(41) - 20, sound, SoundSource.AMBIENT,
                    0.8F + random.nextFloat() * 0.8F, 0.85F + random.nextFloat() * 0.3F, false);
        }
    }

    @SubscribeEvent
    public static void fog(ViewportEvent.RenderFog event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }
        String here = biome(mc.level, event.getCamera().getBlockPosition());
        if (here.equals("misty_highlands") || here.equals("irish_temperate_rainforest")
                || here.equals("magellanic_forest")) {
            event.scaleNearPlaneDistance(0.4F);
            event.scaleFarPlaneDistance(0.7F);
            event.setCanceled(true);
        }
    }

    private Ambience() {}
}
