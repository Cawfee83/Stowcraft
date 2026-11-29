package com.cawfee83.stowcraft.husbandry.cat;
import com.cawfee83.stowcraft.common.StowcraftContainerMenu;
import com.cawfee83.stowcraft.common.StowcraftContainerScreen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.DyeColor;
public final class CatChestScreen extends StowcraftContainerScreen {
    private static final int HEADER=32;
    public CatChestScreen(StowcraftContainerMenu menu,Inventory inv,Component title){super(menu,inv,title);}
    @Override protected int topExtension(){return HEADER;}
    private CatChestBlockEntity cat(){
        if(minecraft.level!=null&&minecraft.level.getBlockEntity(menu.pos) instanceof CatChestBlockEntity cat)return cat;
        return null;
    }
    private void send(int direction){CatChestNetwork.CHANNEL.sendToServer(new CatChestNetwork.Select(menu.containerId,direction));}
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
        var cat=cat();var coat=cat==null?CatCoat.TABBY:cat.getCoat();
        String label="Coat: "+coat.label;
        font.draw(pose,label,leftPos+(176-font.width(label))/2F,topPos-25,0xff333333);
        String count=(coat.ordinal()+1)+" / "+CatCoat.values().length;
        font.draw(pose,count,leftPos+(176-font.width(count))/2F,topPos-13,0xff333333);
    }
    @Override protected boolean hasClickedOutside(double x,double y,int left,int top,int button){
        if(x>=left&&x<left+imageWidth&&y>=top-HEADER&&y<top)return false;
        return super.hasClickedOutside(x,y,left,top,button);
    }
}
