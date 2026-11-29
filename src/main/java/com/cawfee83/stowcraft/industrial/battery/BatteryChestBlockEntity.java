package com.cawfee83.stowcraft.industrial.battery;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class BatteryChestBlockEntity extends StowcraftContainerBlockEntity {
    public BatteryChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.BATTERY_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.battery_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.IRON_TRAPDOOR_OPEN;}
    @Override protected SoundEvent closingSound(){return SoundEvents.IRON_TRAPDOOR_CLOSE;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .45F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
