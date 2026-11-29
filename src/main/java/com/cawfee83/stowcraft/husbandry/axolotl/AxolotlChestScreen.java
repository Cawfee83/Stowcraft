package com.cawfee83.stowcraft.husbandry.axolotl;
import com.cawfee83.stowcraft.common.StowcraftContainerMenu;
import com.cawfee83.stowcraft.common.StowcraftContainerScreen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
public final class AxolotlChestScreen extends StowcraftContainerScreen {
    private static final int HEADER=32;
    public AxolotlChestScreen(StowcraftContainerMenu menu,Inventory inv,Component title){super(menu,inv,title);}
    @Override protected int topExtension(){return HEADER;}
    private AxolotlChestBlockEntity cat(){
        if(minecraft.level!=null&&minecraft.level.getBlockEntity(menu.pos) instanceof AxolotlChestBlockEntity cat)return cat;
        return null;
    }
    private void send(int direction){AxolotlChestNetwork.CHANNEL.sendToServer(new AxolotlChestNetwork.Select(menu.containerId,direction));}
    @Override protected void init(){
        super.init();
        addRenderableWidget(new Button(leftPos+7,topPos-21,18,16,Component.literal("<"),b->send(-1)));
        addRenderableWidget(new Button(leftPos+151,topPos-21,18,16,Component.literal(">"),b->send(1)));
    }
    @Override protected void renderBg(PoseStack pose,float partial,int mouseX,int mouseY){
        super.renderBg(pose,partial,mouseX,mouseY);
        int y=topPos-HEADER;
        fill(pose,leftPos,y,leftPos+176,topPos-1,panelColor(0xff373737));
        fill(pose,leftPos+1,y+1,leftPos+175,topPos-2,panelColor(0xffc6c6c6));
        var cat=cat();var coat=cat==null?AxolotlCoat.LUCY:cat.getCoat();
        String label=coat.label;
        font.draw(pose,label,leftPos+(176-font.width(label))/2F,topPos-25,0xff333333);
        String count=(coat.ordinal()+1)+" / "+AxolotlCoat.values().length;
        font.draw(pose,count,leftPos+(176-font.width(count))/2F,topPos-13,0xff333333);
    }
    @Override protected boolean hasClickedOutside(double x,double y,int left,int top,int button){
        if(x>=left&&x<left+imageWidth&&y>=top-HEADER&&y<top)return false;
        return super.hasClickedOutside(x,y,left,top,button);
    }
}
