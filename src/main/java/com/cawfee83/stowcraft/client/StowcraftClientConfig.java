package com.cawfee83.stowcraft.client;

import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;

public final class StowcraftClientConfig {
    private StowcraftClientConfig(){}
    public static void register(){
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
            ()->new ConfigScreenHandler.ConfigScreenFactory((minecraft,parent)->new StowcraftLayoutScreen(parent)));
    }
}
