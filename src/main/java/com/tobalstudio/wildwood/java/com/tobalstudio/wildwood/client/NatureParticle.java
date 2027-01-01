package com.tobalstudio.wildwood.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

/** One small drifting sprite: insects wander, leaves fall. */
public class NatureParticle extends TextureSheetParticle {
    private final float wander;
    private final boolean glow;

    private NatureParticle(ClientLevel level, double x, double y, double z, float wander, float fall, boolean glow) {
        super(level, x, y, z);
        this.wander = wander;
        this.glow = glow;
        this.gravity = fall;
        this.lifetime = 80 + random.nextInt(80);
        this.quadSize = 0.07F;
        this.xd = this.yd = this.zd = 0.0D;
    }

    @Override
    public void tick() {
        super.tick();
        xd = xd * 0.9D + (random.nextFloat() - 0.5F) * wander;
        zd = zd * 0.9D + (random.nextFloat() - 0.5F) * wander;
        if (gravity == 0.0F) {
            yd = yd * 0.9D + (random.nextFloat() - 0.5F) * wander * 0.5F;
        }
        if (glow) {
            alpha = 0.55F + 0.45F * (float) Math.sin(age * 0.3D);
        }
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public int getLightColor(float partialTick) {
        return glow ? 0xF000F0 : super.getLightColor(partialTick);
    }

    public static ParticleProvider<SimpleParticleType> provider(SpriteSet sprites, float wander, float fall, boolean glow) {
        return (type, level, x, y, z, dx, dy, dz) -> {
            NatureParticle particle = new NatureParticle(level, x, y, z, wander, fall, glow);
            particle.pickSprite(sprites);
            return particle;
        };
    }
}
