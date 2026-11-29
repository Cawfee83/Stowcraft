package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerMenu;
import com.cawfee83.stowcraft.common.StowcraftContainerScreen;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;

/** Three independent selectors above the regular 27-slot container. */
public final class AquariumChestScreen extends StowcraftContainerScreen {
    private static final int HEADER=44;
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
        fill(pose,leftPos,topPos-HEADER,leftPos+176,topPos-1,0xff373737);
        fill(pose,leftPos+1,topPos-HEADER+1,leftPos+175,topPos-2,0xffc6c6c6);
        fill(pose,leftPos+3,topPos-HEADER+3,leftPos+39,topPos-4,0xff24454d);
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
        ItemStack sample=new ItemStack(Stowcraft.AQUARIUM_CHESTS.get(0).get());
        selection().write(sample.getOrCreateTagElement("BlockEntityTag"));
        PoseStack mv=RenderSystem.getModelViewStack();
        mv.pushPose();
        try {
            mv.translate(leftPos+5,topPos-39,0);
            mv.scale(2F,2F,1F);
            RenderSystem.applyModelViewMatrix();
            itemRenderer.renderAndDecorateItem(sample,0,0);
        } finally {
            mv.popPose();RenderSystem.applyModelViewMatrix();
        }
    }
    @Override protected boolean hasClickedOutside(double mouseX,double mouseY,int left,int top,int button){
        if(mouseX>=left && mouseX<left+imageWidth && mouseY>=top-HEADER && mouseY<top)return false;
        return super.hasClickedOutside(mouseX,mouseY,left,top,button);
    }
}
