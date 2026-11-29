package com.cawfee83.stowcraft.client;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.loading.FMLPaths;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/** Local preferences only: no packets, server config or per-container state. */
public final class StowcraftClientSettings {
    private StowcraftClientSettings(){}
    public record Layout(int horizontal,int vertical,int opacity,boolean dimWorld){
        public Layout {
            horizontal=clamp(horizontal,0,100); vertical=clamp(vertical,0,100); opacity=clamp(opacity,20,100);
        }
    }
    public static final Layout DEFAULT=new Layout(5,50,85,false);
    public static final Layout VANILLA=new Layout(50,50,100,true);
    private static Layout current;
    private static int clamp(int n,int lo,int hi){return Math.max(lo,Math.min(hi,n));}
    private static Path path(){return FMLPaths.CONFIGDIR.get().resolve("stowcraft-client-ui.properties");}
    private static int number(Properties p,String key,int fallback){
        try{return Integer.parseInt(p.getProperty(key,Integer.toString(fallback)));}
        catch(NumberFormatException ex){return fallback;}
    }
    public static Layout get(){
        if(current==null){
            Properties p=new Properties();
            try{if(Files.exists(path()))try(var in=Files.newInputStream(path())){p.load(in);}}
            catch(Exception ex){LogUtils.getLogger().warn("Could not read Stowcraft UI preferences",ex);}
            current=new Layout(number(p,"horizontal",DEFAULT.horizontal()),number(p,"vertical",DEFAULT.vertical()),
                    number(p,"opacity",DEFAULT.opacity()),Boolean.parseBoolean(p.getProperty("dimWorld",Boolean.toString(DEFAULT.dimWorld()))));
        }
        return current;
    }
    public static boolean save(Layout layout){
        Properties p=new Properties();
        p.setProperty("horizontal",Integer.toString(layout.horizontal()));p.setProperty("vertical",Integer.toString(layout.vertical()));
        p.setProperty("opacity",Integer.toString(layout.opacity()));p.setProperty("dimWorld",Boolean.toString(layout.dimWorld()));
        try{
            Path file=path();Files.createDirectories(file.getParent());Path tmp=file.resolveSibling(file.getFileName()+".tmp");
            try(var out=Files.newOutputStream(tmp)){p.store(out,"Stowcraft client inventory layout");}
            Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);
            current=layout;return true;
        }catch(Exception ex){LogUtils.getLogger().warn("Could not save Stowcraft UI preferences",ex);return false;}
    }
    /** Percentage of available travel, not percentage of absolute screen coordinates. */
    public static int position(int screen,int panel,int percent){
        int travel=screen-panel;
        if(travel<=8)return travel/2;
        return 4+Math.round((travel-8)*percent/100F);
    }
    public static int horizontal(int screen,int panel,Layout layout){
        // On small scaled screens, keep vanilla centering rather than crowding the edge.
        return position(screen,panel,screen<panel*2+16?50:layout.horizontal());
    }
    public static int alpha(int argb,int opacity){
        return (argb&0x00ffffff)|((((argb>>>24)*opacity+50)/100)<<24);
    }
}
