package com.cawfee83.stowcraft.aquatic.nautilus;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;

public final class NautilusClamMenu extends StowcraftContainerMenu {
    public NautilusClamMenu(int id,Inventory inv,FriendlyByteBuf buf){this(id,inv,new SimpleContainer(54),buf.readBlockPos());}
    public NautilusClamMenu(int id,Inventory inv,Container container,BlockPos pos){super(Stowcraft.NAUTILUS_CLAM_MENU.get(),id,inv,container,pos,6);}
}
