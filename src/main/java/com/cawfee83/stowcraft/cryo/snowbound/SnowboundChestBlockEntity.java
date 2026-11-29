package com.cawfee83.stowcraft.cryo.snowbound;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class SnowboundChestBlockEntity extends StowcraftContainerBlockEntity {
    public SnowboundChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.SNOWBOUND_CHEST_ENTITY.get(), pos, state);
    }
    public String variant() { return ForgeRegistries.BLOCKS.getKey(getBlockState().getBlock()).getPath(); }
    @Override protected Component getDefaultName() { return Component.translatable("block.stowcraft." + variant()); }
    @Override protected SoundEvent openingSound() { return SoundEvents.SNOW_STEP; }
    @Override protected SoundEvent closingSound() { return SoundEvents.SNOW_PLACE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.85F; }
    @Override protected float closingSoundVolume() { return 0.55F; }
    @Override protected float lidOpeningPitch() { return 1.1F; }
    @Override protected float lidClosingPitch() { return 0.8F; }
    public static void clientTick(net.minecraft.world.level.Level level, BlockPos pos, BlockState state, SnowboundChestBlockEntity entity) {
        float before = entity.getOpenNess(1.0F);
        StowcraftContainerBlockEntity.clientTick(level, pos, state, entity);
        if (before < 0.01F && entity.getOpenNess(1.0F) > 0.01F) {
            for (int i = 0; i < 7; i++) {
                level.addParticle(net.minecraft.core.particles.ParticleTypes.SNOWFLAKE,
                        pos.getX() + 0.12D + level.random.nextDouble() * 0.76D,
                        pos.getY() + 0.94D,
                        pos.getZ() + 0.12D + level.random.nextDouble() * 0.76D,
                        (level.random.nextDouble() - 0.5D) * 0.06D, 0.04D,
                        (level.random.nextDouble() - 0.5D) * 0.06D);
            }
        }
    }
}
