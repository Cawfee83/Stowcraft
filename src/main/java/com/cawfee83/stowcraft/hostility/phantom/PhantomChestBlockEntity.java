package com.cawfee83.stowcraft.hostility.phantom;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class PhantomChestBlockEntity extends StowcraftContainerBlockEntity {
    public PhantomChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.PHANTOM_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.phantom_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.PHANTOM_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.PHANTOM_FLAP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .30F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
