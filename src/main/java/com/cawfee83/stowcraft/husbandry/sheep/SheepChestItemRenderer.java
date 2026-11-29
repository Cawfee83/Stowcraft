package com.cawfee83.stowcraft.husbandry.sheep;




import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;

public final class SheepChestItemRenderer extends BlockEntityWithoutLevelRenderer {
    public SheepChestItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),Minecraft.getInstance().getEntityModels());
    }
    @Override public void renderByItem(ItemStack stack, ItemTransforms.TransformType transform,
                                      PoseStack pose, MultiBufferSource buffer, int light, int overlay) {
        var state = ((net.minecraft.world.item.BlockItem)stack.getItem()).getBlock().defaultBlockState();
        var entity = new SheepChestBlockEntity(BlockPos.ZERO,state);
        var tag = stack.getTagElement("BlockEntityTag");
        if (tag != null && tag.contains("WoolColor",99)) entity.setWoolColor(tag.getInt("WoolColor"));
        Minecraft.getInstance().getBlockEntityRenderDispatcher().renderItem(entity,pose,buffer,light,overlay);
    }
}
