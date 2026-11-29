package com.cawfee83.stowcraft.hostility.magma_cube;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class MagmaCubeChestBlockEntity extends StowcraftContainerBlockEntity {
    public MagmaCubeChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.MAGMA_CUBE_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.magma_cube_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.MAGMA_CUBE_SQUISH;}
    @Override protected SoundEvent closingSound(){return SoundEvents.MAGMA_CUBE_JUMP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .42F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
