
package com.cawfee83.stowcraft;
import com.cawfee83.stowcraft.husbandry.bee.BeeChestBlock;
import com.cawfee83.stowcraft.husbandry.bee.BeeChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.bee.BeeChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.horse.HorseChestBlock;
import com.cawfee83.stowcraft.husbandry.horse.HorseChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.horse.HorseChestItemRenderer;
import com.cawfee83.stowcraft.hostility.warden.WardenChestBlock;
import com.cawfee83.stowcraft.hostility.warden.WardenChestBlockEntity;
import com.cawfee83.stowcraft.hostility.warden.WardenChestItemRenderer;
import com.cawfee83.stowcraft.hostility.wither_skeleton.WitherSkeletonChestBlock;
import com.cawfee83.stowcraft.hostility.wither_skeleton.WitherSkeletonChestBlockEntity;
import com.cawfee83.stowcraft.hostility.wither_skeleton.WitherSkeletonChestItemRenderer;
import com.cawfee83.stowcraft.hostility.witch.WitchChestBlock;
import com.cawfee83.stowcraft.hostility.witch.WitchChestBlockEntity;
import com.cawfee83.stowcraft.hostility.witch.WitchChestItemRenderer;
import com.cawfee83.stowcraft.hostility.magma_cube.MagmaCubeChestBlock;
import com.cawfee83.stowcraft.hostility.magma_cube.MagmaCubeChestBlockEntity;
import com.cawfee83.stowcraft.hostility.magma_cube.MagmaCubeChestItemRenderer;
import com.cawfee83.stowcraft.hostility.slime.SlimeChestBlock;
import com.cawfee83.stowcraft.hostility.slime.SlimeChestBlockEntity;
import com.cawfee83.stowcraft.hostility.slime.SlimeChestItemRenderer;
import com.cawfee83.stowcraft.hostility.ghast.GhastChestBlock;
import com.cawfee83.stowcraft.hostility.ghast.GhastChestBlockEntity;
import com.cawfee83.stowcraft.hostility.ghast.GhastChestItemRenderer;
import com.cawfee83.stowcraft.hostility.blaze.BlazeChestBlock;
import com.cawfee83.stowcraft.hostility.blaze.BlazeChestBlockEntity;
import com.cawfee83.stowcraft.hostility.blaze.BlazeChestItemRenderer;
import com.cawfee83.stowcraft.hostility.zombified_piglin.ZombifiedPiglinChestBlock;
import com.cawfee83.stowcraft.hostility.zombified_piglin.ZombifiedPiglinChestBlockEntity;
import com.cawfee83.stowcraft.hostility.zombified_piglin.ZombifiedPiglinChestItemRenderer;
import com.cawfee83.stowcraft.hostility.enderman.EndermanChestBlock;
import com.cawfee83.stowcraft.hostility.ender_dragon.EnderDragonChestBlock;
import com.cawfee83.stowcraft.hostility.wither.WitherChestBlock;
import com.cawfee83.stowcraft.hostility.enderman.EndermanChestBlockEntity;
import com.cawfee83.stowcraft.hostility.ender_dragon.EnderDragonChestBlockEntity;
import com.cawfee83.stowcraft.hostility.wither.WitherChestBlockEntity;
import com.cawfee83.stowcraft.hostility.enderman.EndermanChestItemRenderer;
import com.cawfee83.stowcraft.hostility.ender_dragon.EnderDragonChestItemRenderer;
import com.cawfee83.stowcraft.hostility.wither.WitherChestItemRenderer;
import com.cawfee83.stowcraft.industrial.toolbox.ToolboxChestBlock;
import com.cawfee83.stowcraft.industrial.toolbox.ToolboxChestBlockEntity;
import com.cawfee83.stowcraft.industrial.toolbox.ToolboxChestItemRenderer;
import com.cawfee83.stowcraft.industrial.piston_vault.PistonVaultChestBlock;
import com.cawfee83.stowcraft.industrial.security_vault.SecurityVaultChestBlock;
import com.cawfee83.stowcraft.industrial.compressor.CompressorChestBlock;
import com.cawfee83.stowcraft.industrial.battery.BatteryChestBlock;
import com.cawfee83.stowcraft.industrial.piston_vault.PistonVaultChestBlockEntity;
import com.cawfee83.stowcraft.industrial.security_vault.SecurityVaultChestBlockEntity;
import com.cawfee83.stowcraft.industrial.compressor.CompressorChestBlockEntity;
import com.cawfee83.stowcraft.industrial.battery.BatteryChestBlockEntity;
import com.cawfee83.stowcraft.industrial.piston_vault.PistonVaultChestItemRenderer;
import com.cawfee83.stowcraft.industrial.security_vault.SecurityVaultChestItemRenderer;
import com.cawfee83.stowcraft.industrial.compressor.CompressorChestItemRenderer;
import com.cawfee83.stowcraft.industrial.battery.BatteryChestItemRenderer;
import com.cawfee83.stowcraft.industrial.gearbox.GearboxChestBlock;
import com.cawfee83.stowcraft.industrial.gearbox.GearboxChestBlockEntity;
import com.cawfee83.stowcraft.industrial.gearbox.GearboxChestItemRenderer;
import com.cawfee83.stowcraft.industrial.hazard_locker.HazardLockerChestBlock;
import com.cawfee83.stowcraft.industrial.hazard_locker.HazardLockerChestBlockEntity;
import com.cawfee83.stowcraft.industrial.hazard_locker.HazardLockerChestItemRenderer;
import com.cawfee83.stowcraft.industrial.steel_crate.SteelCrateChestBlock;
import com.cawfee83.stowcraft.industrial.steel_crate.SteelCrateChestBlockEntity;
import com.cawfee83.stowcraft.industrial.steel_crate.SteelCrateChestItemRenderer;
import com.cawfee83.stowcraft.apiary.beehive.BeehiveChestBlock;
import com.cawfee83.stowcraft.apiary.beehive.BeehiveChestBlockEntity;
import com.cawfee83.stowcraft.apiary.beehive.BeehiveChestItemRenderer;
import com.cawfee83.stowcraft.apiary.honeycomb.HoneycombChestBlock;
import com.cawfee83.stowcraft.apiary.honeycomb.HoneycombChestBlockEntity;
import com.cawfee83.stowcraft.apiary.honeycomb.HoneycombChestItemRenderer;
import com.cawfee83.stowcraft.apiary.honey.HoneyChestBlock;
import com.cawfee83.stowcraft.apiary.honey.HoneyChestBlockEntity;
import com.cawfee83.stowcraft.apiary.honey.HoneyChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.strider.StriderChestBlock;
import com.cawfee83.stowcraft.husbandry.strider.StriderChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.strider.StriderChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.villager.VillagerChestBlock;
import com.cawfee83.stowcraft.husbandry.villager.VillagerChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.villager.VillagerChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.bat.BatChestBlock;
import com.cawfee83.stowcraft.husbandry.bat.BatChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.bat.BatChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.parrot.ParrotChestBlock;
import com.cawfee83.stowcraft.husbandry.parrot.ParrotChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.parrot.ParrotChestItemRenderer;
import com.cawfee83.stowcraft.hostility.phantom.PhantomChestBlock;
import com.cawfee83.stowcraft.hostility.phantom.PhantomChestBlockEntity;
import com.cawfee83.stowcraft.hostility.phantom.PhantomChestItemRenderer;
import com.cawfee83.stowcraft.hostility.vex.VexChestBlock;
import com.cawfee83.stowcraft.hostility.vex.VexChestBlockEntity;
import com.cawfee83.stowcraft.hostility.vex.VexChestItemRenderer;
import com.cawfee83.stowcraft.hostility.guardian.GuardianChestBlock;
import com.cawfee83.stowcraft.hostility.guardian.GuardianChestBlockEntity;
import com.cawfee83.stowcraft.hostility.guardian.GuardianChestItemRenderer;
import com.cawfee83.stowcraft.hostility.spider.SpiderChestBlock;
import com.cawfee83.stowcraft.hostility.spider.SpiderChestBlockEntity;
import com.cawfee83.stowcraft.hostility.spider.SpiderChestItemRenderer;
import com.cawfee83.stowcraft.hostility.creeper.CreeperChestBlock;
import com.cawfee83.stowcraft.hostility.creeper.CreeperChestBlockEntity;
import com.cawfee83.stowcraft.hostility.creeper.CreeperChestItemRenderer;
import com.cawfee83.stowcraft.hostility.skeleton.SkeletonChestBlock;
import com.cawfee83.stowcraft.hostility.skeleton.SkeletonChestBlockEntity;
import com.cawfee83.stowcraft.hostility.skeleton.SkeletonChestItemRenderer;
import com.cawfee83.stowcraft.hostility.zombie.ZombieChestBlock;
import com.cawfee83.stowcraft.hostility.zombie.ZombieChestBlockEntity;
import com.cawfee83.stowcraft.hostility.zombie.ZombieChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.camel.CamelChestBlock;
import com.cawfee83.stowcraft.husbandry.camel.CamelChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.camel.CamelChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.mooshroom.MooshroomChestBlock;
import com.cawfee83.stowcraft.husbandry.mooshroom.MooshroomChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.mooshroom.MooshroomChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.llama.LlamaChestBlock;
import com.cawfee83.stowcraft.husbandry.llama.LlamaChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.llama.LlamaChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.turtle.TurtleChestBlock;
import com.cawfee83.stowcraft.husbandry.turtle.TurtleChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.turtle.TurtleChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.goat.GoatChestBlock;
import com.cawfee83.stowcraft.husbandry.goat.GoatChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.goat.GoatChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.donkey.DonkeyChestBlock;
import com.cawfee83.stowcraft.husbandry.donkey.DonkeyChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.donkey.DonkeyChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.polarbear.PolarBearChestBlock;
import com.cawfee83.stowcraft.husbandry.polarbear.PolarBearChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.polarbear.PolarBearChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.panda.PandaChestBlock;
import com.cawfee83.stowcraft.husbandry.panda.PandaChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.panda.PandaChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestBlock;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestMenu;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestNetwork;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestBlock;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestMenu;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestNetwork;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestBlock;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestMenu;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestNetwork;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestBlock;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestMenu;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestNetwork;
import com.cawfee83.stowcraft.husbandry.cat.CatChestBlock;
import com.cawfee83.stowcraft.husbandry.cat.CatChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.cat.CatChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.cat.CatChestMenu;
import com.cawfee83.stowcraft.husbandry.cat.CatChestNetwork;
import com.cawfee83.stowcraft.husbandry.wolf.WolfChestBlock;
import com.cawfee83.stowcraft.husbandry.wolf.WolfChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.wolf.WolfChestItemRenderer;
import com.cawfee83.stowcraft.aquatic.prismarine.PrismarineChestBlock;
import com.cawfee83.stowcraft.aquatic.prismarine.PrismarineChestBlockEntity;
import com.cawfee83.stowcraft.aquatic.prismarine.PrismarineChestItemRenderer;
import com.cawfee83.stowcraft.aquatic.coral.CoralChestBlock;
import com.cawfee83.stowcraft.aquatic.coral.CoralChestBlockEntity;
import com.cawfee83.stowcraft.aquatic.coral.CoralChestItemRenderer;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamBlock;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamBlockEntity;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamProxy;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamItemRenderer;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamMenu;

import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestBlock;
import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestBlockEntity;
import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestItemRenderer;

import com.cawfee83.stowcraft.cryo.snowbound.SnowboundChestBlock;
import com.cawfee83.stowcraft.cryo.snowbound.SnowboundChestBlockEntity;
import com.cawfee83.stowcraft.cryo.snowbound.SnowboundChestItemRenderer;

import com.cawfee83.stowcraft.cryo.glacial.GlacialChestBlock;
import com.cawfee83.stowcraft.cryo.glacial.GlacialChestBlockEntity;
import com.cawfee83.stowcraft.cryo.glacial.GlacialChestItemRenderer;

import com.cawfee83.stowcraft.husbandry.chicken.ChickenChestBlock;
import com.cawfee83.stowcraft.husbandry.chicken.ChickenChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.chicken.ChickenChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.pig.PigChestBlock;
import com.cawfee83.stowcraft.husbandry.pig.PigChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.pig.PigChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.cow.CowChestBlock;
import com.cawfee83.stowcraft.husbandry.cow.CowChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.cow.CowChestItemRenderer;
import com.cawfee83.stowcraft.husbandry.sheep.SheepChestBlock;
import com.cawfee83.stowcraft.husbandry.sheep.SheepChestBlockEntity;
import com.cawfee83.stowcraft.husbandry.sheep.SheepChestItemRenderer;
import com.cawfee83.stowcraft.displaycase.DisplayCaseBlock;
import com.cawfee83.stowcraft.displaycase.DisplayCaseBlockEntity;
import com.cawfee83.stowcraft.displaycase.DisplayCaseItemRenderer;
import com.cawfee83.stowcraft.displaycase.DisplayCaseMenu;
import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestMenu;
import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestNetwork;
import com.cawfee83.stowcraft.displaycase.DisplayCaseNetwork;
import com.cawfee83.stowcraft.fortress.FortressChestBlock;
import com.cawfee83.stowcraft.fortress.FortressChestBlockEntity;
import com.cawfee83.stowcraft.fortress.FortressChestItemRenderer;
import com.cawfee83.stowcraft.log.LogChestBlock;
import com.cawfee83.stowcraft.log.LogChestBlockEntity;
import com.cawfee83.stowcraft.log.LogChestItemRenderer;
import com.cawfee83.stowcraft.metal.MetalChestBlock;
import com.cawfee83.stowcraft.metal.MetalChestBlockEntity;
import com.cawfee83.stowcraft.metal.MetalChestItemRenderer;
import com.cawfee83.stowcraft.mineral.MineralChestBlock;
import com.cawfee83.stowcraft.mineral.MineralChestBlockEntity;
import com.cawfee83.stowcraft.mineral.MineralChestItemRenderer;
import com.cawfee83.stowcraft.coffer.StoneBrickCofferBlock;
import com.cawfee83.stowcraft.coffer.StoneBrickCofferBlockEntity;
import com.cawfee83.stowcraft.coffer.StoneBrickCofferItemRenderer;
import com.cawfee83.stowcraft.reliquary.VoidReliquaryBlock;
import com.cawfee83.stowcraft.reliquary.VoidReliquaryBlockEntity;
import com.cawfee83.stowcraft.reliquary.VoidReliquaryItemRenderer;
import com.cawfee83.stowcraft.common.StowcraftContainerMenu;
import com.cawfee83.stowcraft.common.StowcraftContainerNetwork;


import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Stowcraft.MODID)
public class Stowcraft {

    public static final String MODID = "stowcraft";

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);

    public static final DeferredRegister<net.minecraft.sounds.SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MODID);


    public static final RegistryObject<net.minecraft.sounds.SoundEvent> COFFER_OPEN =
            SOUNDS.register("coffer_open", () -> new net.minecraft.sounds.SoundEvent(new net.minecraft.resources.ResourceLocation(MODID, "coffer_open")));
    public static final RegistryObject<net.minecraft.sounds.SoundEvent> COFFER_CLOSE =
            SOUNDS.register("coffer_close", () -> new net.minecraft.sounds.SoundEvent(new net.minecraft.resources.ResourceLocation(MODID, "coffer_close")));

    public static final RegistryObject<Block> LEATHER_SATCHEL =
            BLOCKS.register("leather_satchel",
                    () -> new CowChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOD)
                                    .strength(2.0F)
                                    .noOcclusion()));

    public static final RegistryObject<Item> LEATHER_SATCHEL_ITEM =
            ITEMS.register("leather_satchel",
                    () -> new BlockItem(
                            LEATHER_SATCHEL.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new CowChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<CowChestBlockEntity>>
            LEATHER_SATCHEL_ENTITY =
            BLOCK_ENTITIES.register("leather_satchel",
                    () -> BlockEntityType.Builder.of(
                            CowChestBlockEntity::new,
                            LEATHER_SATCHEL.get()
                    ).build(null));

    public static final RegistryObject<Block> WOOL_CHEST =
            BLOCKS.register("wool_chest",
                    () -> new SheepChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> WOOL_CHEST_ITEM =
            ITEMS.register("wool_chest",
                    () -> new BlockItem(
                            WOOL_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new SheepChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<SheepChestBlockEntity>>
            WOOL_CHEST_ENTITY =
            BLOCK_ENTITIES.register("wool_chest",
                    () -> BlockEntityType.Builder.of(
                            SheepChestBlockEntity::new,
                            WOOL_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> WOLF_CHEST =
            BLOCKS.register("wolf_chest",
                    () -> new WolfChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> WOLF_CHEST_ITEM =
            ITEMS.register("wolf_chest",
                    () -> new BlockItem(
                            WOLF_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new WolfChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<WolfChestBlockEntity>>
            WOLF_CHEST_ENTITY =
            BLOCK_ENTITIES.register("wolf_chest",
                    () -> BlockEntityType.Builder.of(
                            WolfChestBlockEntity::new,
                            WOLF_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> CAT_CHEST =
            BLOCKS.register("cat_chest",
                    () -> new CatChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> CAT_CHEST_ITEM =
            ITEMS.register("cat_chest",
                    () -> new BlockItem(
                            CAT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new CatChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<CatChestBlockEntity>>
            CAT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("cat_chest",
                    () -> BlockEntityType.Builder.of(
                            CatChestBlockEntity::new,
                            CAT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> FOX_CHEST =
            BLOCKS.register("fox_chest",
                    () -> new FoxChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> FOX_CHEST_ITEM =
            ITEMS.register("fox_chest",
                    () -> new BlockItem(
                            FOX_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new FoxChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<FoxChestBlockEntity>>
            FOX_CHEST_ENTITY =
            BLOCK_ENTITIES.register("fox_chest",
                    () -> BlockEntityType.Builder.of(
                            FoxChestBlockEntity::new,
                            FOX_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> RABBIT_CHEST =
            BLOCKS.register("rabbit_chest",
                    () -> new RabbitChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> RABBIT_CHEST_ITEM =
            ITEMS.register("rabbit_chest",
                    () -> new BlockItem(
                            RABBIT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new RabbitChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<RabbitChestBlockEntity>>
            RABBIT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("rabbit_chest",
                    () -> BlockEntityType.Builder.of(
                            RabbitChestBlockEntity::new,
                            RABBIT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> FROG_CHEST =
            BLOCKS.register("frog_chest",
                    () -> new FrogChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> FROG_CHEST_ITEM =
            ITEMS.register("frog_chest",
                    () -> new BlockItem(
                            FROG_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new FrogChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<FrogChestBlockEntity>>
            FROG_CHEST_ENTITY =
            BLOCK_ENTITIES.register("frog_chest",
                    () -> BlockEntityType.Builder.of(
                            FrogChestBlockEntity::new,
                            FROG_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> AXOLOTL_CHEST =
            BLOCKS.register("axolotl_chest",
                    () -> new AxolotlChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> AXOLOTL_CHEST_ITEM =
            ITEMS.register("axolotl_chest",
                    () -> new BlockItem(
                            AXOLOTL_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new AxolotlChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<AxolotlChestBlockEntity>>
            AXOLOTL_CHEST_ENTITY =
            BLOCK_ENTITIES.register("axolotl_chest",
                    () -> BlockEntityType.Builder.of(
                            AxolotlChestBlockEntity::new,
                            AXOLOTL_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> PIG_CHEST =
            BLOCKS.register("pig_chest",
                    () -> new PigChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> PIG_CHEST_ITEM =
            ITEMS.register("pig_chest",
                    () -> new BlockItem(
                            PIG_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new PigChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<PigChestBlockEntity>>
            PIG_CHEST_ENTITY =
            BLOCK_ENTITIES.register("pig_chest",
                    () -> BlockEntityType.Builder.of(
                            PigChestBlockEntity::new,
                            PIG_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> PANDA_CHEST =
            BLOCKS.register("panda_chest",
                    () -> new PandaChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> PANDA_CHEST_ITEM =
            ITEMS.register("panda_chest",
                    () -> new BlockItem(
                            PANDA_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new PandaChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<PandaChestBlockEntity>>
            PANDA_CHEST_ENTITY =
            BLOCK_ENTITIES.register("panda_chest",
                    () -> BlockEntityType.Builder.of(
                            PandaChestBlockEntity::new,
                            PANDA_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> POLAR_BEAR_CHEST =
            BLOCKS.register("polar_bear_chest",
                    () -> new PolarBearChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> POLAR_BEAR_CHEST_ITEM =
            ITEMS.register("polar_bear_chest",
                    () -> new BlockItem(
                            POLAR_BEAR_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new PolarBearChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<PolarBearChestBlockEntity>>
            POLAR_BEAR_CHEST_ENTITY =
            BLOCK_ENTITIES.register("polar_bear_chest",
                    () -> BlockEntityType.Builder.of(
                            PolarBearChestBlockEntity::new,
                            POLAR_BEAR_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> BEE_CHEST =
            BLOCKS.register("bee_chest",
                    () -> new BeeChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> BEE_CHEST_ITEM =
            ITEMS.register("bee_chest",
                    () -> new BlockItem(
                            BEE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new BeeChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<BeeChestBlockEntity>>
            BEE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("bee_chest",
                    () -> BlockEntityType.Builder.of(
                            BeeChestBlockEntity::new,
                            BEE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> HORSE_CHEST =
            BLOCKS.register("horse_chest",
                    () -> new HorseChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> HORSE_CHEST_ITEM =
            ITEMS.register("horse_chest",
                    () -> new BlockItem(
                            HORSE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new HorseChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<HorseChestBlockEntity>>
            HORSE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("horse_chest",
                    () -> BlockEntityType.Builder.of(
                            HorseChestBlockEntity::new,
                            HORSE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> WARDEN_CHEST =
            BLOCKS.register("warden_chest",
                    () -> new WardenChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> WARDEN_CHEST_ITEM =
            ITEMS.register("warden_chest",
                    () -> new BlockItem(
                            WARDEN_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new WardenChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<WardenChestBlockEntity>>
            WARDEN_CHEST_ENTITY =
            BLOCK_ENTITIES.register("warden_chest",
                    () -> BlockEntityType.Builder.of(
                            WardenChestBlockEntity::new,
                            WARDEN_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> WITHER_SKELETON_CHEST =
            BLOCKS.register("wither_skeleton_chest",
                    () -> new WitherSkeletonChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> WITHER_SKELETON_CHEST_ITEM =
            ITEMS.register("wither_skeleton_chest",
                    () -> new BlockItem(
                            WITHER_SKELETON_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new WitherSkeletonChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<WitherSkeletonChestBlockEntity>>
            WITHER_SKELETON_CHEST_ENTITY =
            BLOCK_ENTITIES.register("wither_skeleton_chest",
                    () -> BlockEntityType.Builder.of(
                            WitherSkeletonChestBlockEntity::new,
                            WITHER_SKELETON_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> WITCH_CHEST =
            BLOCKS.register("witch_chest",
                    () -> new WitchChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> WITCH_CHEST_ITEM =
            ITEMS.register("witch_chest",
                    () -> new BlockItem(
                            WITCH_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new WitchChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<WitchChestBlockEntity>>
            WITCH_CHEST_ENTITY =
            BLOCK_ENTITIES.register("witch_chest",
                    () -> BlockEntityType.Builder.of(
                            WitchChestBlockEntity::new,
                            WITCH_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> MAGMA_CUBE_CHEST =
            BLOCKS.register("magma_cube_chest",
                    () -> new MagmaCubeChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> MAGMA_CUBE_CHEST_ITEM =
            ITEMS.register("magma_cube_chest",
                    () -> new BlockItem(
                            MAGMA_CUBE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new MagmaCubeChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<MagmaCubeChestBlockEntity>>
            MAGMA_CUBE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("magma_cube_chest",
                    () -> BlockEntityType.Builder.of(
                            MagmaCubeChestBlockEntity::new,
                            MAGMA_CUBE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> SLIME_CHEST =
            BLOCKS.register("slime_chest",
                    () -> new SlimeChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> SLIME_CHEST_ITEM =
            ITEMS.register("slime_chest",
                    () -> new BlockItem(
                            SLIME_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new SlimeChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<SlimeChestBlockEntity>>
            SLIME_CHEST_ENTITY =
            BLOCK_ENTITIES.register("slime_chest",
                    () -> BlockEntityType.Builder.of(
                            SlimeChestBlockEntity::new,
                            SLIME_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> GHAST_CHEST =
            BLOCKS.register("ghast_chest",
                    () -> new GhastChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> GHAST_CHEST_ITEM =
            ITEMS.register("ghast_chest",
                    () -> new BlockItem(
                            GHAST_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new GhastChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<GhastChestBlockEntity>>
            GHAST_CHEST_ENTITY =
            BLOCK_ENTITIES.register("ghast_chest",
                    () -> BlockEntityType.Builder.of(
                            GhastChestBlockEntity::new,
                            GHAST_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> BLAZE_CHEST =
            BLOCKS.register("blaze_chest",
                    () -> new BlazeChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> BLAZE_CHEST_ITEM =
            ITEMS.register("blaze_chest",
                    () -> new BlockItem(
                            BLAZE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new BlazeChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<BlazeChestBlockEntity>>
            BLAZE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("blaze_chest",
                    () -> BlockEntityType.Builder.of(
                            BlazeChestBlockEntity::new,
                            BLAZE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> ZOMBIFIED_PIGLIN_CHEST =
            BLOCKS.register("zombified_piglin_chest",
                    () -> new ZombifiedPiglinChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> ZOMBIFIED_PIGLIN_CHEST_ITEM =
            ITEMS.register("zombified_piglin_chest",
                    () -> new BlockItem(
                            ZOMBIFIED_PIGLIN_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new ZombifiedPiglinChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<ZombifiedPiglinChestBlockEntity>>
            ZOMBIFIED_PIGLIN_CHEST_ENTITY =
            BLOCK_ENTITIES.register("zombified_piglin_chest",
                    () -> BlockEntityType.Builder.of(
                            ZombifiedPiglinChestBlockEntity::new,
                            ZOMBIFIED_PIGLIN_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> ENDERMAN_CHEST =
            BLOCKS.register("enderman_chest",
                    () -> new EndermanChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> ENDERMAN_CHEST_ITEM =
            ITEMS.register("enderman_chest",
                    () -> new BlockItem(
                            ENDERMAN_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new EndermanChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<EndermanChestBlockEntity>>
            ENDERMAN_CHEST_ENTITY =
            BLOCK_ENTITIES.register("enderman_chest",
                    () -> BlockEntityType.Builder.of(
                            EndermanChestBlockEntity::new,
                            ENDERMAN_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> ENDER_DRAGON_CHEST =
            BLOCKS.register("ender_dragon_chest",
                    () -> new EnderDragonChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> ENDER_DRAGON_CHEST_ITEM =
            ITEMS.register("ender_dragon_chest",
                    () -> new BlockItem(
                            ENDER_DRAGON_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new EnderDragonChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<EnderDragonChestBlockEntity>>
            ENDER_DRAGON_CHEST_ENTITY =
            BLOCK_ENTITIES.register("ender_dragon_chest",
                    () -> BlockEntityType.Builder.of(
                            EnderDragonChestBlockEntity::new,
                            ENDER_DRAGON_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> WITHER_CHEST =
            BLOCKS.register("wither_chest",
                    () -> new WitherChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> WITHER_CHEST_ITEM =
            ITEMS.register("wither_chest",
                    () -> new BlockItem(
                            WITHER_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new WitherChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<WitherChestBlockEntity>>
            WITHER_CHEST_ENTITY =
            BLOCK_ENTITIES.register("wither_chest",
                    () -> BlockEntityType.Builder.of(
                            WitherChestBlockEntity::new,
                            WITHER_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> TOOLBOX_CHEST =
            BLOCKS.register("toolbox_chest",
                    () -> new ToolboxChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> TOOLBOX_CHEST_ITEM =
            ITEMS.register("toolbox_chest",
                    () -> new BlockItem(
                            TOOLBOX_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new ToolboxChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<ToolboxChestBlockEntity>>
            TOOLBOX_CHEST_ENTITY =
            BLOCK_ENTITIES.register("toolbox_chest",
                    () -> BlockEntityType.Builder.of(
                            ToolboxChestBlockEntity::new,
                            TOOLBOX_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> PISTON_VAULT_CHEST =
            BLOCKS.register("piston_vault_chest",
                    () -> new PistonVaultChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> PISTON_VAULT_CHEST_ITEM =
            ITEMS.register("piston_vault_chest",
                    () -> new BlockItem(
                            PISTON_VAULT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new PistonVaultChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<PistonVaultChestBlockEntity>>
            PISTON_VAULT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("piston_vault_chest",
                    () -> BlockEntityType.Builder.of(
                            PistonVaultChestBlockEntity::new,
                            PISTON_VAULT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> SECURITY_VAULT_CHEST =
            BLOCKS.register("security_vault_chest",
                    () -> new SecurityVaultChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> SECURITY_VAULT_CHEST_ITEM =
            ITEMS.register("security_vault_chest",
                    () -> new BlockItem(
                            SECURITY_VAULT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new SecurityVaultChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<SecurityVaultChestBlockEntity>>
            SECURITY_VAULT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("security_vault_chest",
                    () -> BlockEntityType.Builder.of(
                            SecurityVaultChestBlockEntity::new,
                            SECURITY_VAULT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> COMPRESSOR_CHEST =
            BLOCKS.register("compressor_chest",
                    () -> new CompressorChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> COMPRESSOR_CHEST_ITEM =
            ITEMS.register("compressor_chest",
                    () -> new BlockItem(
                            COMPRESSOR_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new CompressorChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<CompressorChestBlockEntity>>
            COMPRESSOR_CHEST_ENTITY =
            BLOCK_ENTITIES.register("compressor_chest",
                    () -> BlockEntityType.Builder.of(
                            CompressorChestBlockEntity::new,
                            COMPRESSOR_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> BATTERY_CHEST =
            BLOCKS.register("battery_chest",
                    () -> new BatteryChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> BATTERY_CHEST_ITEM =
            ITEMS.register("battery_chest",
                    () -> new BlockItem(
                            BATTERY_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new BatteryChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<BatteryChestBlockEntity>>
            BATTERY_CHEST_ENTITY =
            BLOCK_ENTITIES.register("battery_chest",
                    () -> BlockEntityType.Builder.of(
                            BatteryChestBlockEntity::new,
                            BATTERY_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> GEARBOX_CHEST =
            BLOCKS.register("gearbox_chest",
                    () -> new GearboxChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> GEARBOX_CHEST_ITEM =
            ITEMS.register("gearbox_chest",
                    () -> new BlockItem(
                            GEARBOX_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new GearboxChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<GearboxChestBlockEntity>>
            GEARBOX_CHEST_ENTITY =
            BLOCK_ENTITIES.register("gearbox_chest",
                    () -> BlockEntityType.Builder.of(
                            GearboxChestBlockEntity::new,
                            GEARBOX_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> HAZARD_LOCKER_CHEST =
            BLOCKS.register("hazard_locker_chest",
                    () -> new HazardLockerChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> HAZARD_LOCKER_CHEST_ITEM =
            ITEMS.register("hazard_locker_chest",
                    () -> new BlockItem(
                            HAZARD_LOCKER_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new HazardLockerChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<HazardLockerChestBlockEntity>>
            HAZARD_LOCKER_CHEST_ENTITY =
            BLOCK_ENTITIES.register("hazard_locker_chest",
                    () -> BlockEntityType.Builder.of(
                            HazardLockerChestBlockEntity::new,
                            HAZARD_LOCKER_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> STEEL_CRATE_CHEST =
            BLOCKS.register("steel_crate_chest",
                    () -> new SteelCrateChestBlock(
                            BlockBehaviour.Properties.of(Material.METAL)
                                    .strength(3.0F).sound(net.minecraft.world.level.block.SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> STEEL_CRATE_CHEST_ITEM =
            ITEMS.register("steel_crate_chest",
                    () -> new BlockItem(
                            STEEL_CRATE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new SteelCrateChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<SteelCrateChestBlockEntity>>
            STEEL_CRATE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("steel_crate_chest",
                    () -> BlockEntityType.Builder.of(
                            SteelCrateChestBlockEntity::new,
                            STEEL_CRATE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> BEEHIVE_CHEST =
            BLOCKS.register("beehive_chest",
                    () -> new BeehiveChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> BEEHIVE_CHEST_ITEM =
            ITEMS.register("beehive_chest",
                    () -> new BlockItem(
                            BEEHIVE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new BeehiveChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<BeehiveChestBlockEntity>>
            BEEHIVE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("beehive_chest",
                    () -> BlockEntityType.Builder.of(
                            BeehiveChestBlockEntity::new,
                            BEEHIVE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> HONEYCOMB_CHEST =
            BLOCKS.register("honeycomb_chest",
                    () -> new HoneycombChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> HONEYCOMB_CHEST_ITEM =
            ITEMS.register("honeycomb_chest",
                    () -> new BlockItem(
                            HONEYCOMB_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new HoneycombChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<HoneycombChestBlockEntity>>
            HONEYCOMB_CHEST_ENTITY =
            BLOCK_ENTITIES.register("honeycomb_chest",
                    () -> BlockEntityType.Builder.of(
                            HoneycombChestBlockEntity::new,
                            HONEYCOMB_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> HONEY_CHEST =
            BLOCKS.register("honey_chest",
                    () -> new HoneyChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> HONEY_CHEST_ITEM =
            ITEMS.register("honey_chest",
                    () -> new BlockItem(
                            HONEY_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new HoneyChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<HoneyChestBlockEntity>>
            HONEY_CHEST_ENTITY =
            BLOCK_ENTITIES.register("honey_chest",
                    () -> BlockEntityType.Builder.of(
                            HoneyChestBlockEntity::new,
                            HONEY_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> STRIDER_CHEST =
            BLOCKS.register("strider_chest",
                    () -> new StriderChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> STRIDER_CHEST_ITEM =
            ITEMS.register("strider_chest",
                    () -> new BlockItem(
                            STRIDER_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new StriderChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<StriderChestBlockEntity>>
            STRIDER_CHEST_ENTITY =
            BLOCK_ENTITIES.register("strider_chest",
                    () -> BlockEntityType.Builder.of(
                            StriderChestBlockEntity::new,
                            STRIDER_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> VILLAGER_CHEST =
            BLOCKS.register("villager_chest",
                    () -> new VillagerChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> VILLAGER_CHEST_ITEM =
            ITEMS.register("villager_chest",
                    () -> new BlockItem(
                            VILLAGER_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new VillagerChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<VillagerChestBlockEntity>>
            VILLAGER_CHEST_ENTITY =
            BLOCK_ENTITIES.register("villager_chest",
                    () -> BlockEntityType.Builder.of(
                            VillagerChestBlockEntity::new,
                            VILLAGER_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> BAT_CHEST =
            BLOCKS.register("bat_chest",
                    () -> new BatChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> BAT_CHEST_ITEM =
            ITEMS.register("bat_chest",
                    () -> new BlockItem(
                            BAT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new BatChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<BatChestBlockEntity>>
            BAT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("bat_chest",
                    () -> BlockEntityType.Builder.of(
                            BatChestBlockEntity::new,
                            BAT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> PARROT_CHEST =
            BLOCKS.register("parrot_chest",
                    () -> new ParrotChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> PARROT_CHEST_ITEM =
            ITEMS.register("parrot_chest",
                    () -> new BlockItem(
                            PARROT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new ParrotChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<ParrotChestBlockEntity>>
            PARROT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("parrot_chest",
                    () -> BlockEntityType.Builder.of(
                            ParrotChestBlockEntity::new,
                            PARROT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> PHANTOM_CHEST =
            BLOCKS.register("phantom_chest",
                    () -> new PhantomChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> PHANTOM_CHEST_ITEM =
            ITEMS.register("phantom_chest",
                    () -> new BlockItem(
                            PHANTOM_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new PhantomChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<PhantomChestBlockEntity>>
            PHANTOM_CHEST_ENTITY =
            BLOCK_ENTITIES.register("phantom_chest",
                    () -> BlockEntityType.Builder.of(
                            PhantomChestBlockEntity::new,
                            PHANTOM_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> VEX_CHEST =
            BLOCKS.register("vex_chest",
                    () -> new VexChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> VEX_CHEST_ITEM =
            ITEMS.register("vex_chest",
                    () -> new BlockItem(
                            VEX_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new VexChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<VexChestBlockEntity>>
            VEX_CHEST_ENTITY =
            BLOCK_ENTITIES.register("vex_chest",
                    () -> BlockEntityType.Builder.of(
                            VexChestBlockEntity::new,
                            VEX_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> GUARDIAN_CHEST =
            BLOCKS.register("guardian_chest",
                    () -> new GuardianChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> GUARDIAN_CHEST_ITEM =
            ITEMS.register("guardian_chest",
                    () -> new BlockItem(
                            GUARDIAN_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new GuardianChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<GuardianChestBlockEntity>>
            GUARDIAN_CHEST_ENTITY =
            BLOCK_ENTITIES.register("guardian_chest",
                    () -> BlockEntityType.Builder.of(
                            GuardianChestBlockEntity::new,
                            GUARDIAN_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> SPIDER_CHEST =
            BLOCKS.register("spider_chest",
                    () -> new SpiderChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> SPIDER_CHEST_ITEM =
            ITEMS.register("spider_chest",
                    () -> new BlockItem(
                            SPIDER_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new SpiderChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<SpiderChestBlockEntity>>
            SPIDER_CHEST_ENTITY =
            BLOCK_ENTITIES.register("spider_chest",
                    () -> BlockEntityType.Builder.of(
                            SpiderChestBlockEntity::new,
                            SPIDER_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> CREEPER_CHEST =
            BLOCKS.register("creeper_chest",
                    () -> new CreeperChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> CREEPER_CHEST_ITEM =
            ITEMS.register("creeper_chest",
                    () -> new BlockItem(
                            CREEPER_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new CreeperChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<CreeperChestBlockEntity>>
            CREEPER_CHEST_ENTITY =
            BLOCK_ENTITIES.register("creeper_chest",
                    () -> BlockEntityType.Builder.of(
                            CreeperChestBlockEntity::new,
                            CREEPER_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> SKELETON_CHEST =
            BLOCKS.register("skeleton_chest",
                    () -> new SkeletonChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> SKELETON_CHEST_ITEM =
            ITEMS.register("skeleton_chest",
                    () -> new BlockItem(
                            SKELETON_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new SkeletonChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<SkeletonChestBlockEntity>>
            SKELETON_CHEST_ENTITY =
            BLOCK_ENTITIES.register("skeleton_chest",
                    () -> BlockEntityType.Builder.of(
                            SkeletonChestBlockEntity::new,
                            SKELETON_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> ZOMBIE_CHEST =
            BLOCKS.register("zombie_chest",
                    () -> new ZombieChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> ZOMBIE_CHEST_ITEM =
            ITEMS.register("zombie_chest",
                    () -> new BlockItem(
                            ZOMBIE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new ZombieChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<ZombieChestBlockEntity>>
            ZOMBIE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("zombie_chest",
                    () -> BlockEntityType.Builder.of(
                            ZombieChestBlockEntity::new,
                            ZOMBIE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> CAMEL_CHEST =
            BLOCKS.register("camel_chest",
                    () -> new CamelChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> CAMEL_CHEST_ITEM =
            ITEMS.register("camel_chest",
                    () -> new BlockItem(
                            CAMEL_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new CamelChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<CamelChestBlockEntity>>
            CAMEL_CHEST_ENTITY =
            BLOCK_ENTITIES.register("camel_chest",
                    () -> BlockEntityType.Builder.of(
                            CamelChestBlockEntity::new,
                            CAMEL_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> MOOSHROOM_CHEST =
            BLOCKS.register("mooshroom_chest",
                    () -> new MooshroomChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> MOOSHROOM_CHEST_ITEM =
            ITEMS.register("mooshroom_chest",
                    () -> new BlockItem(
                            MOOSHROOM_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new MooshroomChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<MooshroomChestBlockEntity>>
            MOOSHROOM_CHEST_ENTITY =
            BLOCK_ENTITIES.register("mooshroom_chest",
                    () -> BlockEntityType.Builder.of(
                            MooshroomChestBlockEntity::new,
                            MOOSHROOM_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> LLAMA_CHEST =
            BLOCKS.register("llama_chest",
                    () -> new LlamaChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> LLAMA_CHEST_ITEM =
            ITEMS.register("llama_chest",
                    () -> new BlockItem(
                            LLAMA_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new LlamaChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<LlamaChestBlockEntity>>
            LLAMA_CHEST_ENTITY =
            BLOCK_ENTITIES.register("llama_chest",
                    () -> BlockEntityType.Builder.of(
                            LlamaChestBlockEntity::new,
                            LLAMA_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> TURTLE_CHEST =
            BLOCKS.register("turtle_chest",
                    () -> new TurtleChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> TURTLE_CHEST_ITEM =
            ITEMS.register("turtle_chest",
                    () -> new BlockItem(
                            TURTLE_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new TurtleChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<TurtleChestBlockEntity>>
            TURTLE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("turtle_chest",
                    () -> BlockEntityType.Builder.of(
                            TurtleChestBlockEntity::new,
                            TURTLE_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> GOAT_CHEST =
            BLOCKS.register("goat_chest",
                    () -> new GoatChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> GOAT_CHEST_ITEM =
            ITEMS.register("goat_chest",
                    () -> new BlockItem(
                            GOAT_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new GoatChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<GoatChestBlockEntity>>
            GOAT_CHEST_ENTITY =
            BLOCK_ENTITIES.register("goat_chest",
                    () -> BlockEntityType.Builder.of(
                            GoatChestBlockEntity::new,
                            GOAT_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> DONKEY_CHEST =
            BLOCKS.register("donkey_chest",
                    () -> new DonkeyChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> DONKEY_CHEST_ITEM =
            ITEMS.register("donkey_chest",
                    () -> new BlockItem(
                            DONKEY_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new DonkeyChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<DonkeyChestBlockEntity>>
            DONKEY_CHEST_ENTITY =
            BLOCK_ENTITIES.register("donkey_chest",
                    () -> BlockEntityType.Builder.of(
                            DonkeyChestBlockEntity::new,
                            DONKEY_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> CHICKEN_CHEST =
            BLOCKS.register("chicken_chest",
                    () -> new ChickenChestBlock(
                            BlockBehaviour.Properties.of(Material.WOOL)
                                    .strength(1.0F).sound(net.minecraft.world.level.block.SoundType.WOOL)
                                    .noOcclusion()));

    public static final RegistryObject<Item> CHICKEN_CHEST_ITEM =
            ITEMS.register("chicken_chest",
                    () -> new BlockItem(
                            CHICKEN_CHEST.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new ChickenChestItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final RegistryObject<BlockEntityType<ChickenChestBlockEntity>>
            CHICKEN_CHEST_ENTITY =
            BLOCK_ENTITIES.register("chicken_chest",
                    () -> BlockEntityType.Builder.of(
                            ChickenChestBlockEntity::new,
                            CHICKEN_CHEST.get()
                    ).build(null));

    public static final RegistryObject<Block> STONE_BRICK_COFFER =
            BLOCKS.register("stone_brick_coffer",
                    () -> new StoneBrickCofferBlock(
                            BlockBehaviour.Properties.of(Material.STONE)
                                    .strength(2.0F, 6.0F).requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.STONE)
                                    .noOcclusion()));

    public static final RegistryObject<Item> STONE_BRICK_COFFER_ITEM =
            ITEMS.register("stone_brick_coffer",
                    () -> new BlockItem(
                            STONE_BRICK_COFFER.get(),
                            new Item.Properties()
                                    .tab(CreativeModeTab.TAB_DECORATIONS)) {
                        @Override
                        public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                            consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                                private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                                @Override
                                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                                    if (renderer == null) renderer = new StoneBrickCofferItemRenderer();
                                    return renderer;
                                }
                            });
                        }
                    });

    public static final java.util.List<RegistryObject<Block>> STONE_COFFERS = new java.util.ArrayList<>();
    static {
        STONE_COFFERS.add(STONE_BRICK_COFFER);
        for (String material : new String[]{"deepslate","blackstone","quartz","sandstone"}) {
            String name = material + "_coffer";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new StoneBrickCofferBlock(
                BlockBehaviour.Properties.of(Material.STONE).strength(2.0F, 6.0F).requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.STONE).noOcclusion()));
            STONE_COFFERS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new StoneBrickCofferItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }

    public static final RegistryObject<BlockEntityType<StoneBrickCofferBlockEntity>>
            STONE_BRICK_COFFER_ENTITY =
            BLOCK_ENTITIES.register("stone_brick_coffer",
                    () -> BlockEntityType.Builder.of(
                            StoneBrickCofferBlockEntity::new,
                            STONE_COFFERS.stream().map(RegistryObject::get).toArray(Block[]::new)
                    ).build(null));

    public static final java.util.List<RegistryObject<Block>> LOG_CHESTS = new java.util.ArrayList<>();
    static {
        for (String wood : new String[]{"oak","spruce","birch","jungle","acacia","dark_oak"}) {
            String name = wood + "_log_chest";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new LogChestBlock(
                BlockBehaviour.Properties.of(Material.WOOD).strength(2.5F).sound(net.minecraft.world.level.block.SoundType.WOOD).noOcclusion()));
            LOG_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new LogChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<LogChestBlockEntity>> LOG_CHEST_ENTITY =
        BLOCK_ENTITIES.register("log_chest", () -> BlockEntityType.Builder.of(LogChestBlockEntity::new,
            LOG_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));

    public static final java.util.List<RegistryObject<Block>> METAL_CHESTS = new java.util.ArrayList<>();
    static {
        for (String wood : new String[]{"iron","copper","gold"}) {
            String name = wood + "_chest";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new MetalChestBlock(
                BlockBehaviour.Properties.of(Material.METAL).strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.METAL).noOcclusion()));
            METAL_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new MetalChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<MetalChestBlockEntity>> METAL_CHEST_ENTITY =
        BLOCK_ENTITIES.register("metal_chest", () -> BlockEntityType.Builder.of(MetalChestBlockEntity::new,
            METAL_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final java.util.List<RegistryObject<Block>> MINERAL_CHESTS = new java.util.ArrayList<>();
    static {
        for (String mineral : new String[]{"redstone", "lapis"}) {
            String name = mineral + "_chest";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new MineralChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE).strength(3.5F, 6.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.STONE)
                            .noOcclusion()));
            MINERAL_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new MineralChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<MineralChestBlockEntity>> MINERAL_CHEST_ENTITY =
            BLOCK_ENTITIES.register("mineral_chest", () -> BlockEntityType.Builder.of(
                    MineralChestBlockEntity::new,
                    MINERAL_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final java.util.List<RegistryObject<Block>> GLACIAL_CHESTS = new java.util.ArrayList<>();
    static {
        for (String mineral : new String[]{"ice", "packed_ice", "blue_ice"}) {
            String name = mineral + "_glacial_chest";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new GlacialChestBlock(
                    BlockBehaviour.Properties.of(Material.ICE).strength(2.0F, 6.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.GLASS)
                            .noOcclusion()));
            GLACIAL_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new GlacialChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<GlacialChestBlockEntity>> GLACIAL_CHEST_ENTITY =
            BLOCK_ENTITIES.register("glacial_chest", () -> BlockEntityType.Builder.of(
                    GlacialChestBlockEntity::new,
                    GLACIAL_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final java.util.List<RegistryObject<Block>> AQUARIUM_CHESTS = new java.util.ArrayList<>();
    static {
        for (String name : new String[]{"aquarium_chest"}) {
            RegistryObject<Block> block = BLOCKS.register(name, () -> new AquariumChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE).strength(2.5F, 6.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.GLASS)
                            .noOcclusion()));
            AQUARIUM_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new AquariumChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<AquariumChestBlockEntity>> AQUARIUM_CHEST_ENTITY =
            BLOCK_ENTITIES.register("aquarium_chest", () -> BlockEntityType.Builder.of(
                    AquariumChestBlockEntity::new,
                    AQUARIUM_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final java.util.List<RegistryObject<Block>> NAUTILUS_CLAMS = new java.util.ArrayList<>();
    static {
        for (String name : new String[]{"nautilus_clam"}) {
            RegistryObject<Block> block = BLOCKS.register(name, () -> new NautilusClamBlock(
                    BlockBehaviour.Properties.of(Material.STONE).strength(2.5F, 6.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.STONE)
                            .noOcclusion()));
            NAUTILUS_CLAMS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new NautilusClamItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<NautilusClamBlockEntity>> NAUTILUS_CLAM_ENTITY =
            BLOCK_ENTITIES.register("nautilus_clam", () -> BlockEntityType.Builder.of(
                    NautilusClamBlockEntity::new,
                    NAUTILUS_CLAMS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));
    public static final RegistryObject<BlockEntityType<NautilusClamProxy>> NAUTILUS_CLAM_PROXY =
            BLOCK_ENTITIES.register("nautilus_clam_proxy", () -> BlockEntityType.Builder.of(
                    NautilusClamProxy::new, NAUTILUS_CLAMS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));

    public static final java.util.List<RegistryObject<Block>> SNOWBOUND_CHESTS = new java.util.ArrayList<>();
    static {
        for (String name : new String[]{"snowbound_chest"}) {
            RegistryObject<Block> block = BLOCKS.register(name, () -> new SnowboundChestBlock(
                    BlockBehaviour.Properties.of(Material.WOOD).strength(2.0F, 3.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.SNOW)
                            .noOcclusion()));
            SNOWBOUND_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new SnowboundChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<SnowboundChestBlockEntity>> SNOWBOUND_CHEST_ENTITY =
            BLOCK_ENTITIES.register("snowbound_chest", () -> BlockEntityType.Builder.of(
                    SnowboundChestBlockEntity::new,
                    SNOWBOUND_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));

    public static final java.util.List<RegistryObject<Block>> PRISMARINE_CHESTS = new java.util.ArrayList<>();
    static {
        for (String name : new String[]{"prismarine_chest", "prismarine_bricks_chest", "dark_prismarine_chest", "sea_lantern_chest", "tidal_chest"}) {
            RegistryObject<Block> block = BLOCKS.register(name, () -> new PrismarineChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE).strength(2.0F, 3.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.STONE)
                            .lightLevel(state -> name.equals("sea_lantern_chest") ? 15 : 0)
                            .noOcclusion()));
            PRISMARINE_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new PrismarineChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<PrismarineChestBlockEntity>> PRISMARINE_CHEST_ENTITY =
            BLOCK_ENTITIES.register("prismarine_chest", () -> BlockEntityType.Builder.of(
                    PrismarineChestBlockEntity::new,
                    PRISMARINE_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));

    public static final java.util.List<RegistryObject<Block>> CORAL_CHESTS = new java.util.ArrayList<>();
    static {
        for (String name : new String[]{"tube_coral_chest", "brain_coral_chest", "bubble_coral_chest", "fire_coral_chest", "horn_coral_chest", "dead_coral_chest"}) {
            RegistryObject<Block> block = BLOCKS.register(name, () -> new CoralChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE).strength(2.0F, 3.0F)
                            .requiresCorrectToolForDrops().sound(name.equals("dead_coral_chest") ? net.minecraft.world.level.block.SoundType.STONE : net.minecraft.world.level.block.SoundType.CORAL_BLOCK)
                            .noOcclusion()));
            CORAL_CHESTS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new CoralChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<CoralChestBlockEntity>> CORAL_CHEST_ENTITY =
            BLOCK_ENTITIES.register("coral_chest", () -> BlockEntityType.Builder.of(
                    CoralChestBlockEntity::new,
                    CORAL_CHESTS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final java.util.List<RegistryObject<Block>> DISPLAY_CASES = new java.util.ArrayList<>();
    static {
        for (String material : new String[]{"iron","gold","copper","blackstone","diamond","quartz"}) {
            String name = material + "_display_case";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new DisplayCaseBlock(
                    BlockBehaviour.Properties.of(Material.METAL).strength(4.5F,6.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.GLASS)
                            .noOcclusion()));
            DISPLAY_CASES.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new DisplayCaseItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<DisplayCaseBlockEntity>> DISPLAY_CASE_ENTITY =
            BLOCK_ENTITIES.register("display_case", () -> BlockEntityType.Builder.of(
                    DisplayCaseBlockEntity::new,
                    DISPLAY_CASES.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final RegistryObject<Block> FORTRESS_NETHER_BRICK =
            BLOCKS.register("fortress_nether_brick", () -> new FortressChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE)
                            .strength(3.5F, 6.0F).requiresCorrectToolForDrops()
                            .sound(net.minecraft.world.level.block.SoundType.NETHER_BRICKS)
                            .noOcclusion()));

    public static final RegistryObject<Item> FORTRESS_NETHER_BRICK_ITEM =
            ITEMS.register("fortress_nether_brick", () -> new BlockItem(
                    FORTRESS_NETHER_BRICK.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(
                        java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new FortressChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });

    public static final RegistryObject<Block> FORTRESS_RED_NETHER_BRICK =
            BLOCKS.register("fortress_red_nether_brick", () -> new FortressChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE)
                            .strength(3.5F, 6.0F).requiresCorrectToolForDrops()
                            .sound(net.minecraft.world.level.block.SoundType.STONE)
                            .noOcclusion()));

    public static final RegistryObject<Item> FORTRESS_RED_NETHER_BRICK_ITEM =
            ITEMS.register("fortress_red_nether_brick", () -> new BlockItem(
                    FORTRESS_RED_NETHER_BRICK.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(
                        java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new FortressChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });

    public static final RegistryObject<Block> FORTRESS_POLISHED_BLACKSTONE_BRICK =
            BLOCKS.register("fortress_polished_blackstone_brick", () -> new FortressChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE)
                            .strength(3.5F, 6.0F).requiresCorrectToolForDrops()
                            .sound(net.minecraft.world.level.block.SoundType.STONE)
                            .noOcclusion()));

    public static final RegistryObject<Item> FORTRESS_POLISHED_BLACKSTONE_BRICK_ITEM =
            ITEMS.register("fortress_polished_blackstone_brick", () -> new BlockItem(
                    FORTRESS_POLISHED_BLACKSTONE_BRICK.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(
                        java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new FortressChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });

    public static final RegistryObject<Block> FORTRESS_GILDED_BLACKSTONE =
            BLOCKS.register("fortress_gilded_blackstone", () -> new FortressChestBlock(
                    BlockBehaviour.Properties.of(Material.STONE)
                            .strength(3.5F, 6.0F).requiresCorrectToolForDrops()
                            .sound(net.minecraft.world.level.block.SoundType.STONE)
                            .noOcclusion()));

    public static final RegistryObject<Item> FORTRESS_GILDED_BLACKSTONE_ITEM =
            ITEMS.register("fortress_gilded_blackstone", () -> new BlockItem(
                    FORTRESS_GILDED_BLACKSTONE.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override public void initializeClient(
                        java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new FortressChestItemRenderer();
                            return renderer;
                        }
                    });
                }
            });

    public static final RegistryObject<BlockEntityType<FortressChestBlockEntity>> FORTRESS_CHEST_ENTITY =
            BLOCK_ENTITIES.register("fortress_chest", () -> BlockEntityType.Builder.of(
                    FortressChestBlockEntity::new, FORTRESS_NETHER_BRICK.get(), FORTRESS_RED_NETHER_BRICK.get(), FORTRESS_POLISHED_BLACKSTONE_BRICK.get(), FORTRESS_GILDED_BLACKSTONE.get()).build(null));

    public static final java.util.List<RegistryObject<Block>> VOID_RELIQUARYS = new java.util.ArrayList<>();
    static {
        for (String mineral : new String[]{"end_stone", "purpur", "obsidian", "crying_obsidian"}) {
            String name = mineral + "_reliquary";
            RegistryObject<Block> block = BLOCKS.register(name, () -> new VoidReliquaryBlock(
                    BlockBehaviour.Properties.of(Material.STONE).strength(3.5F, 6.0F)
                            .requiresCorrectToolForDrops().sound(net.minecraft.world.level.block.SoundType.STONE)
                            .noOcclusion()));
            VOID_RELIQUARYS.add(block);
            ITEMS.register(name, () -> new BlockItem(block.get(),
                    new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)) {
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        private net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer renderer;
                        @Override
                        public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            if (renderer == null) renderer = new VoidReliquaryItemRenderer();
                            return renderer;
                        }
                    });
                }
            });
        }
    }
    public static final RegistryObject<BlockEntityType<VoidReliquaryBlockEntity>> VOID_RELIQUARY_ENTITY =
            BLOCK_ENTITIES.register("void_reliquary", () -> BlockEntityType.Builder.of(
                    VoidReliquaryBlockEntity::new,
                    VOID_RELIQUARYS.stream().map(RegistryObject::get).toArray(Block[]::new)).build(null));


    public static final DeferredRegister<net.minecraft.world.inventory.MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, MODID);
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<StowcraftContainerMenu>> SATCHEL_MENU = MENUS.register("satchel", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(StowcraftContainerMenu::new));

    public static final RegistryObject<net.minecraft.world.inventory.MenuType<DisplayCaseMenu>> DISPLAY_CASE_MENU = MENUS.register("display_case", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(DisplayCaseMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<AquariumChestMenu>> AQUARIUM_CHEST_MENU = MENUS.register("aquarium_chest", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(AquariumChestMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<CatChestMenu>> CAT_CHEST_MENU = MENUS.register("cat_chest", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(CatChestMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<FoxChestMenu>> FOX_CHEST_MENU = MENUS.register("fox_chest", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(FoxChestMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<RabbitChestMenu>> RABBIT_CHEST_MENU = MENUS.register("rabbit_chest", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(RabbitChestMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<FrogChestMenu>> FROG_CHEST_MENU = MENUS.register("frog_chest", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(FrogChestMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<AxolotlChestMenu>> AXOLOTL_CHEST_MENU = MENUS.register("axolotl_chest", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(AxolotlChestMenu::new));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<NautilusClamMenu>> NAUTILUS_CLAM_MENU = MENUS.register("nautilus_clam", () -> net.minecraftforge.common.extensions.IForgeMenuType.create(NautilusClamMenu::new));

    public Stowcraft(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
                () -> com.cawfee83.stowcraft.client.StowcraftClientConfig::register);

        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        SOUNDS.register(modEventBus);
        MENUS.register(modEventBus);
        StowcraftContainerNetwork.init();
        DisplayCaseNetwork.init();
        AquariumChestNetwork.init();
        CatChestNetwork.init();
        FoxChestNetwork.init();
        RabbitChestNetwork.init();
        FrogChestNetwork.init();
        AxolotlChestNetwork.init();
    }
}
