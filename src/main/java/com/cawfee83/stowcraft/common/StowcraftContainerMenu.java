package com.cawfee83.stowcraft.common;

import com.cawfee83.stowcraft.Stowcraft;

import net.minecraft.world.inventory.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.SimpleContainer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;
public class StowcraftContainerMenu extends ChestMenu {
    public final BlockPos pos;
    public StowcraftContainerMenu(int id, Inventory inv, FriendlyByteBuf buf) {
        this(id, inv, new SimpleContainer(27), buf.readBlockPos());
    }
    public StowcraftContainerMenu(int id, Inventory inv, net.minecraft.world.Container container, BlockPos pos) {
        this(Stowcraft.SATCHEL_MENU.get(), id, inv, container, pos);
    }
    protected StowcraftContainerMenu(MenuType<?> type, int id, Inventory inv, net.minecraft.world.Container container, BlockPos pos) {
        this(type,id,inv,container,pos,3);
    }
    protected StowcraftContainerMenu(MenuType<?> type, int id, Inventory inv, net.minecraft.world.Container container, BlockPos pos, int rows) {
        super((MenuType<? extends ChestMenu>)type, id, inv, container, rows);
        this.pos = pos;
    }
}
