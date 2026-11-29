package com.cawfee83.stowcraft.hostility.skeleton;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
public final class SkeletonChestRenderer implements BlockEntityRenderer<SkeletonChestBlockEntity> {
    private static final ResourceLocation TEXTURE=new ResourceLocation(Stowcraft.MODID,"textures/block/skeleton_chest.png");
    private final SkeletonChestModel model;
    public SkeletonChestRenderer(BlockEntityRendererProvider.Context context){model=new SkeletonChestModel(context.bakeLayer(SkeletonChestModel.LAYER_LOCATION));}
    @Override public void render(SkeletonChestBlockEntity chest,float partialTick,PoseStack pose,MultiBufferSource buffer,int light,int overlay){
        Direction facing=chest.getBlockState().getValue(SkeletonChestBlock.FACING);
        pose.pushPose(); pose.translate(.5,1.5,.5); pose.mulPose(Vector3f.YP.rotationDegrees(180F-facing.toYRot())); pose.scale(-1F,-1F,1F);
        float openness=chest.getOpenNess(partialTick);
        double time=chest.getLevel()==null?0D:chest.getLevel().getGameTime()+partialTick;
        model.setAnimation(openness,time); model.render(pose,buffer,TEXTURE,light,overlay);
        String label=chest.getLabel();
        if(!label.isEmpty()){
            var font=net.minecraft.client.Minecraft.getInstance().font;
            int width=font.width(label); float scale=Math.min(.010F,0.4375F/Math.max(1,width));
            pose.pushPose(); pose.translate(0,19/16.0,-6.85/16.0); pose.scale(scale,scale,scale);
            font.drawInBatch(label,-width/2F,-4F,0xffffffff,false,pose.last().pose(),buffer,false,0,light); pose.popPose();
        }
        pose.popPose();
    }
    @Override public boolean shouldRenderOffScreen(SkeletonChestBlockEntity chest){return true;}
}
