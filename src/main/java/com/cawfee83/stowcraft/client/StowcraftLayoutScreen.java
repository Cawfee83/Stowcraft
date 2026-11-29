package com.cawfee83.stowcraft.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.function.IntConsumer;

public final class StowcraftLayoutScreen extends Screen {
    private final Screen parent;
    private int xPercent,yPercent,opacity;
    private boolean dim;
    private int previewX,previewY,previewW,previewH;
    private boolean error;
    public StowcraftLayoutScreen(Screen parent){
        super(Component.literal("Stowcraft Settings"));this.parent=parent;apply(StowcraftClientSettings.get());
    }
    private void apply(StowcraftClientSettings.Layout l){xPercent=l.horizontal();yPercent=l.vertical();opacity=l.opacity();dim=l.dimWorld();}
    private StowcraftClientSettings.Layout draft(){return new StowcraftClientSettings.Layout(xPercent,yPercent,opacity,dim);}
    private Component dimText(){return Component.literal("Darken world background: "+(dim?"ON":"OFF"));}
    @Override protected void init(){
        int w=Math.min(300,width-16),x=(width-w)/2;
        int gap=2,step=21;
        // Keep every control accessible at small GUI scales by reducing the preview first.
        int y0=22;
        previewX=x;previewY=y0;previewW=w;previewH=Math.max(0,Math.min(112,height-157));
        int y=y0+previewH+gap;
        addRenderableWidget(new SettingSlider(x,y,w,"Horizontal position",0,100,xPercent,v->xPercent=v));y+=step;
        addRenderableWidget(new SettingSlider(x,y,w,"Vertical position",0,100,yPercent,v->yPercent=v));y+=step;
        addRenderableWidget(new SettingSlider(x,y,w,"Window opacity",20,100,opacity,v->opacity=v));y+=step;
        addRenderableWidget(new Button(x,y,w,20,dimText(),b->{dim=!dim;b.setMessage(dimText());}));y+=step;
        int half=(w-4)/2;
        addRenderableWidget(new Button(x,y,half,20,Component.literal("Stowcraft defaults"),b->{apply(StowcraftClientSettings.DEFAULT);rebuild();}));
        addRenderableWidget(new Button(x+half+4,y,w-half-4,20,Component.literal("Vanilla defaults"),b->{apply(StowcraftClientSettings.VANILLA);rebuild();}));y+=step;
        addRenderableWidget(new Button(x,y,half,20,Component.literal("Save"),b->{if(StowcraftClientSettings.save(draft()))onClose();else error=true;}));
        addRenderableWidget(new Button(x+half+4,y,w-half-4,20,Component.literal("Cancel"),b->onClose()));
    }
    private void rebuild(){clearWidgets();init();}
    @Override public void onClose(){minecraft.setScreen(parent);}
    @Override public void render(PoseStack pose,int mouseX,int mouseY,float partial){
        renderBackground(pose);drawCenteredString(pose,font,title,width/2,7,0xffffff);
        if(previewH>=24)renderPreview(pose);
        super.render(pose,mouseX,mouseY,partial);
        if(error)drawCenteredString(pose,font,"Could not save settings. Check the game log.",width/2,height-10,0xff7777);
    }
    private void renderPreview(PoseStack pose){
        int x=previewX,y=previewY,w=previewW,h=previewH;
        fill(pose,x,y,x+w,y+h,0xff87b7d5);
        fill(pose,x,y+h*3/5,x+w,y+h,0xff627d4d);
        int cx=x+w/2,cy=y+h*3/5,sz=Math.max(8,h/4);
        fill(pose,cx-sz,cy-sz,cx+sz,cy+sz/2,0xff315d55);
        fill(pose,cx-sz+3,cy-sz+3,cx+sz-3,cy+sz/2-4,0xff72bcc8);
        fill(pose,cx-4,cy-4,cx+5,cy,0xffffa33b);
        if(dim)fill(pose,x,y,x+w,y+h,0x88000000);
        // Preview the scaled-screen layout with a miniature 27-slot panel.
        int ph=Math.max(12,h*4/5),pw=Math.max(12,ph*176/195);
        int px=x+Math.round((w-pw)*xPercent/100F),py=y+Math.round((h-ph)*yPercent/100F);
        fill(pose,px,py,px+pw,py+ph,StowcraftClientSettings.alpha(0xffc6c6c6,opacity));
        int slot=Math.max(1,(pw-6)/9),left=px+(pw-9*slot)/2,top=py+Math.max(2,ph/10);
        for(int row=0;row<7;row++)for(int col=0;col<9;col++){
            int sy=top+row*slot+(row>=3?2:0),sx=left+col*slot;
            if(sy+slot<py+ph-1)fill(pose,sx,sy,sx+Math.max(1,slot-1),sy+Math.max(1,slot-1),StowcraftClientSettings.alpha(0xff858585,opacity));
        }
    }
    private static final class SettingSlider extends AbstractSliderButton {
        private final String label;private final int min,max;private final IntConsumer change;
        SettingSlider(int x,int y,int width,String label,int min,int max,int initial,IntConsumer change){
            super(x,y,width,20,Component.empty(),(initial-min)/(double)(max-min));
            this.label=label;this.min=min;this.max=max;this.change=change;updateMessage();
        }
        private int number(){return min+(int)Math.round(value*(max-min));}
        @Override protected void updateMessage(){setMessage(Component.literal(label+": "+number()+"%"));}
        @Override protected void applyValue(){change.accept(number());}
    }
}
