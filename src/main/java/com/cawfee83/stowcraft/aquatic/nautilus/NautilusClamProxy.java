package com.cawfee83.stowcraft.aquatic.nautilus;

import com.cawfee83.stowcraft.Stowcraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

/** Second half: no saved slots. All access is delegated to the single master inventory. */
public final class NautilusClamProxy extends BlockEntity implements Container {
    private LazyOptional<IItemHandler> handler=LazyOptional.of(()->new InvWrapper(this));
    public NautilusClamProxy(BlockPos pos,BlockState state){super(Stowcraft.NAUTILUS_CLAM_PROXY.get(),pos,state);}
    private NautilusClamBlockEntity master(){
        if(level==null || isRemoved())return null;
        BlockPos pos=NautilusClamBlock.partner(worldPosition,getBlockState());
        if(!level.hasChunkAt(pos) || !NautilusClamBlock.matches(getBlockState(),level.getBlockState(pos)))return null;
        return level.getBlockEntity(pos) instanceof NautilusClamBlockEntity clam?clam:null;
    }
    @Override public int getContainerSize(){return 54;}
    @Override public boolean isEmpty(){var m=master();return m==null||m.isEmpty();}
    @Override public ItemStack getItem(int slot){var m=master();return m==null?ItemStack.EMPTY:m.getItem(slot);}
    @Override public ItemStack removeItem(int slot,int count){var m=master();return m==null?ItemStack.EMPTY:m.removeItem(slot,count);}
    @Override public ItemStack removeItemNoUpdate(int slot){var m=master();return m==null?ItemStack.EMPTY:m.removeItemNoUpdate(slot);}
    @Override public void setItem(int slot,ItemStack stack){var m=master();if(m!=null)m.setItem(slot,stack);}
    @Override public boolean canPlaceItem(int slot,ItemStack stack){var m=master();return m!=null&&m.canPlaceItem(slot,stack);}
    @Override public void clearContent(){var m=master();if(m!=null)m.clearContent();}
    @Override public boolean stillValid(Player player){var m=master();return m!=null&&m.stillValid(player);}
    @Override public void setChanged(){var m=master();if(m!=null)m.setChanged();}
    @Override public <T> LazyOptional<T> getCapability(Capability<T> cap,Direction side){
        if(!isRemoved() && cap==ForgeCapabilities.ITEM_HANDLER && master()!=null)return handler.cast();
        return super.getCapability(cap,side);
    }
    @Override public void invalidateCaps(){super.invalidateCaps();handler.invalidate();}
    @Override public void reviveCaps(){super.reviveCaps();handler=LazyOptional.of(()->new InvWrapper(this));}
}
