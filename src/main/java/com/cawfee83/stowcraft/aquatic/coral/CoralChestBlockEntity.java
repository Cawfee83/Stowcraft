package com.cawfee83.stowcraft.aquatic.coral;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class CoralChestBlockEntity extends StowcraftContainerBlockEntity {
    public CoralChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.CORAL_CHEST_ENTITY.get(), pos, state);
    }
    public String variant() { return ForgeRegistries.BLOCKS.getKey(getBlockState().getBlock()).getPath(); }
    @Override protected Component getDefaultName() { return Component.translatable("block.stowcraft." + variant()); }
    @Override protected SoundEvent openingSound() { return variant().equals("dead_coral_chest") ? SoundEvents.STONE_STEP : SoundEvents.CORAL_BLOCK_STEP; }
    @Override protected SoundEvent closingSound() { return variant().equals("dead_coral_chest") ? SoundEvents.STONE_PLACE : SoundEvents.CORAL_BLOCK_PLACE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.5F; }
    @Override protected float closingSoundVolume() { return 0.35F; }
    @Override protected float lidOpeningPitch() { return 1.1F; }
    @Override protected float lidClosingPitch() { return 0.8F; }
    public static void clientTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, CoralChestBlockEntity entity) {
        float before = entity.getOpenNess(1.0F);
        StowcraftContainerBlockEntity.clientTick(level, pos, state, entity);
        if (!entity.variant().equals("dead_coral_chest") && before < 0.01F && entity.getOpenNess(1.0F) > 0.01F) {
            for (int i = 0; i < 7; i++) {
                level.addParticle(net.minecraft.core.particles.ParticleTypes.SPLASH,
                        pos.getX() + 0.12D + level.random.nextDouble() * 0.76D,
                        pos.getY() + 0.75D,
                        pos.getZ() + 0.12D + level.random.nextDouble() * 0.76D,
                        (level.random.nextDouble() - 0.5D) * 0.06D, 0.04D,
                        (level.random.nextDouble() - 0.5D) * 0.06D);
            }
        }
    }
}
