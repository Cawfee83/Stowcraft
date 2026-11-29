package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import java.util.Optional;
import java.util.function.Supplier;

public final class AquariumChestNetwork {
    private AquariumChestNetwork() {}
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(
            new ResourceLocation(Stowcraft.MODID,"aquarium_chest"),()->VERSION,VERSION::equals,VERSION::equals);
    public record Select(int menuId,int selector,int direction) {}
    public static void init() {
        CHANNEL.registerMessage(0,Select.class,
                (m,b)->{b.writeVarInt(m.menuId());b.writeVarInt(m.selector());b.writeVarInt(m.direction());},
                b->new Select(b.readVarInt(),b.readVarInt(),b.readVarInt()),
                AquariumChestNetwork::handle,Optional.of(NetworkDirection.PLAY_TO_SERVER));
    }
    private static void handle(Select m,Supplier<NetworkEvent.Context> supplier) {
        var ctx=supplier.get();
        ctx.enqueueWork(()->{
            var player=ctx.getSender();
            if (player==null || !(player.containerMenu instanceof AquariumChestMenu menu)
                    || menu.containerId!=m.menuId() || !menu.stillValid(player)
                    || !(menu.getContainer() instanceof AquariumChestBlockEntity aquarium)
                    || m.selector()<0 || m.selector()>2 || (m.direction()!=-1 && m.direction()!=1)) return;
            aquarium.cycleFish(m.selector(),m.direction());
        });
        ctx.setPacketHandled(true);
    }
}
