package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.common.StowcraftContainerMenu;
import com.cawfee83.stowcraft.common.StowcraftContainerScreen;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.DyeColor;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;

/** Three independent selectors above the regular 27-slot container. */
public final class AquariumChestScreen extends StowcraftContainerScreen {
    private static final int HEADER=44;
    private AquariumFishRenderer preview;
    private static final String[] TITLES={"Type","Body","Pattern"};
    public AquariumChestScreen(StowcraftContainerMenu menu,Inventory inv,Component title){super(menu,inv,title);}
    @Override protected int topExtension(){return HEADER;}
    private AquariumFish selection(){
        if(minecraft.level!=null && minecraft.level.getBlockEntity(menu.pos) instanceof AquariumChestBlockEntity entity)
            return entity.getFish();
        return AquariumFish.initial(menu.pos);
    }
    private void send(int selector,int direction){
        AquariumChestNetwork.CHANNEL.sendToServer(new AquariumChestNetwork.Select(menu.containerId,selector,direction));
    }
    @Override protected void init(){
        super.init();
        for(int i=0;i<3;i++){
            final int selector=i;
            int x=leftPos+42+i*44;
            addRenderableWidget(new Button(x,topPos-20,15,16,Component.literal("<"),b->send(selector,-1)));
            addRenderableWidget(new Button(x+28,topPos-20,15,16,Component.literal(">"),b->send(selector,1)));
        }
    }
    private String colorName(int id){return DyeColor.byId(id).getName().replace('_',' ');}
    private int color(int id){
        float[] rgb=DyeColor.byId(id).getTextureDiffuseColors();
        return 0xff000000|((int)(rgb[0]*255)<<16)|((int)(rgb[1]*255)<<8)|(int)(rgb[2]*255);
    }
    private void centered(PoseStack pose,String text,int center,int y,int max,int ink){
        float scale=Math.min(1F,(float)max/Math.max(1,font.width(text)));
        pose.pushPose();pose.translate(center,y,0);pose.scale(scale,scale,1F);
        font.draw(pose,text,-font.width(text)/2F,0,ink);pose.popPose();
    }
    @Override protected void renderBg(PoseStack pose,float partial,int mouseX,int mouseY){
        super.renderBg(pose,partial,mouseX,mouseY);
        int y=topPos-HEADER;
        fill(pose,leftPos,y,leftPos+176,y+1,panelColor(0xff373737));
        fill(pose,leftPos,topPos-2,leftPos+176,topPos-1,panelColor(0xff373737));
        fill(pose,leftPos,y+1,leftPos+1,topPos-2,panelColor(0xff373737));
        fill(pose,leftPos+175,y+1,leftPos+176,topPos-2,panelColor(0xff373737));
        fill(pose,leftPos+1,y+1,leftPos+175,topPos-2,panelColor(0xffc6c6c6));
        fill(pose,leftPos+3,y+3,leftPos+39,topPos-4,panelColor(0xff24454d));
        AquariumFish f=selection();
        String[] values={f.typeName(),colorName(f.body()),colorName(f.pattern())};
        for(int i=0;i<3;i++){
            int x=leftPos+42+i*44;
            centered(pose,TITLES[i],x+21,topPos-41,42,0xff333333);
            centered(pose,values[i],x+21,topPos-31,42,0xff333333);
            if(i==0)centered(pose,Integer.toString(f.type()+1),x+21,topPos-16,12,0xff333333);
            else {
                fill(pose,x+16,topPos-17,x+27,topPos-7,0xff555555);
                fill(pose,x+17,topPos-16,x+26,topPos-8,color(i==1?f.body():f.pattern()));
            }
        }
    }
    @Override public void render(PoseStack pose,int mouseX,int mouseY,float partial){
        super.render(pose,mouseX,mouseY,partial);
        if(preview==null) preview=new AquariumFishRenderer(minecraft.getEntityModels()::bakeLayer);
        AquariumFish f=selection();
        // GUI is Y-down, just like the vanilla fish model. Rotate 90 degrees to show its flank.
        // Scale each shape independently and center its full silhouette (including the tail).
        float pixelsPerUnit=f.large()?2.9F:3.4F;
        float centerY=f.large()?19.5F:22F;
        float centerZ=f.large()?2.5F:1.5F;
        float tailAngle=.20F*(float)Math.sin((System.currentTimeMillis()%10000L)*.010D);
        var buffers=minecraft.renderBuffers().bufferSource();
        buffers.endBatch();
        pose.pushPose();
        try {
            pose.translate(leftPos+21,topPos-22.5D,200D);
            pose.scale(pixelsPerUnit*16F,pixelsPerUnit*16F,pixelsPerUnit*16F);
            pose.mulPose(Vector3f.YP.rotationDegrees(90F));
            pose.translate(0,-centerY/16F,-centerZ/16F);
            Lighting.setupForFlatItems();
            RenderSystem.enableDepthTest();
            preview.render(f,tailAngle,pose,buffers,LightTexture.FULL_BRIGHT,OverlayTexture.NO_OVERLAY);
            buffers.endBatch();
        } finally {
            pose.popPose();
            Lighting.setupFor3DItems();
        }
    }
    @Override protected boolean hasClickedOutside(double mouseX,double mouseY,int left,int top,int button){
        if(mouseX>=left && mouseX<left+imageWidth && mouseY>=top-HEADER && mouseY<top)return false;
        return super.hasClickedOutside(mouseX,mouseY,left,top,button);
    }
}
