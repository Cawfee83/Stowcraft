package com.cawfee83.stowcraft.hostility.zombie;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class ZombieChestBlockEntity extends StowcraftContainerBlockEntity {
    public ZombieChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.ZOMBIE_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.zombie_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.ZOMBIE_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.ZOMBIE_STEP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .42F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
