package com.cawfee83.stowcraft.apiary.honeycomb;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class HoneycombChestBlockEntity extends StowcraftContainerBlockEntity {
    public HoneycombChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.HONEYCOMB_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.honeycomb_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.HONEY_BLOCK_PLACE;}
    @Override protected SoundEvent closingSound(){return SoundEvents.HONEY_BLOCK_BREAK;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .45F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
