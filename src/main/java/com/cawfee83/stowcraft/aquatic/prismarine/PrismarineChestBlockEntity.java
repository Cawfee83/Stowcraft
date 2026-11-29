package com.cawfee83.stowcraft.aquatic.prismarine;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class PrismarineChestBlockEntity extends StowcraftContainerBlockEntity {
    public PrismarineChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.PRISMARINE_CHEST_ENTITY.get(), pos, state);
    }
    public String variant() { return ForgeRegistries.BLOCKS.getKey(getBlockState().getBlock()).getPath(); }
    @Override protected Component getDefaultName() { return Component.translatable("block.stowcraft." + variant()); }
    @Override protected SoundEvent openingSound() { return variant().equals("tidal_chest") ? SoundEvents.CONDUIT_ACTIVATE : variant().equals("sea_lantern_chest") ? SoundEvents.AMETHYST_BLOCK_STEP : SoundEvents.STONE_STEP; }
    @Override protected SoundEvent closingSound() { return variant().equals("tidal_chest") ? SoundEvents.CONDUIT_DEACTIVATE : variant().equals("sea_lantern_chest") ? SoundEvents.AMETHYST_BLOCK_PLACE : SoundEvents.STONE_PLACE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.55F; }
    @Override protected float closingSoundVolume() { return 0.4F; }
    @Override protected float lidOpeningPitch() { return 0.85F; }
    @Override protected float lidClosingPitch() { return 0.7F; }

    public static void clientTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, PrismarineChestBlockEntity entity) {
        StowcraftContainerBlockEntity.clientTick(level, pos, state, entity);
        if (!entity.variant().equals("tidal_chest") || entity.getOpenNess(1F) < .75F) return;
        long time = level.getGameTime();
        if ((time + pos.asLong()) % 3L != 0L) return;
        // Two short-lived, opposing streams trace a slow ring around the orb.
        double angle = time * .16D;
        for (int i = 0; i < 2; i++) {
            double a = angle + i * Math.PI;
            double radius = .29D;
            double y = pos.getY() + .73D + Math.sin(a * 2D) * .08D;
            level.addParticle(net.minecraft.core.particles.ParticleTypes.NAUTILUS,
                    pos.getX() + .5D + Math.cos(a) * radius, y,
                    pos.getZ() + .5D + Math.sin(a) * radius,
                    -Math.sin(a) * .07D, .015D, Math.cos(a) * .07D);
        }
    }
}
