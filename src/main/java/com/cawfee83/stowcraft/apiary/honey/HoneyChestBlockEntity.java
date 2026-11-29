package com.cawfee83.stowcraft.apiary.honey;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class HoneyChestBlockEntity extends StowcraftContainerBlockEntity {
    public HoneyChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.HONEY_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.honey_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.HONEY_BLOCK_PLACE;}
    @Override protected SoundEvent closingSound(){return SoundEvents.HONEY_BLOCK_SLIDE;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .45F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
