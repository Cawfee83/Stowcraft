package com.cawfee83.stowcraft.hostility.creeper;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class CreeperChestBlockEntity extends StowcraftContainerBlockEntity {
    public CreeperChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.CREEPER_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.creeper_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.CREEPER_PRIMED;}
    @Override protected SoundEvent closingSound(){return SoundEvents.CREEPER_HURT;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .42F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
