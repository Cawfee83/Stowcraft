
package com.cawfee83.stowcraft;
import com.cawfee83.stowcraft.aquatic.prismarine.PrismarineChestModel;
import com.cawfee83.stowcraft.aquatic.prismarine.PrismarineBricksChestModel;
import com.cawfee83.stowcraft.aquatic.prismarine.DarkPrismarineChestModel;
import com.cawfee83.stowcraft.aquatic.prismarine.SeaLanternChestModel;
import com.cawfee83.stowcraft.aquatic.prismarine.TidalChestModel;
import com.cawfee83.stowcraft.aquatic.prismarine.PrismarineChestRenderer;
import com.cawfee83.stowcraft.aquatic.coral.TubeCoralChestModel;
import com.cawfee83.stowcraft.aquatic.coral.BrainCoralChestModel;
import com.cawfee83.stowcraft.aquatic.coral.BubbleCoralChestModel;
import com.cawfee83.stowcraft.aquatic.coral.FireCoralChestModel;
import com.cawfee83.stowcraft.aquatic.coral.HornCoralChestModel;
import com.cawfee83.stowcraft.aquatic.coral.DeadCoralChestModel;
import com.cawfee83.stowcraft.aquatic.coral.CoralChestRenderer;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamModel;
import com.cawfee83.stowcraft.aquatic.nautilus.NautilusClamRenderer;

import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestModel;
import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestRenderer;

import com.cawfee83.stowcraft.cryo.snowbound.SnowboundChestModel;
import com.cawfee83.stowcraft.cryo.snowbound.SnowboundChestRenderer;

import com.cawfee83.stowcraft.cryo.glacial.GlacialChestModel;
import com.cawfee83.stowcraft.cryo.glacial.GlacialChestRenderer;

import com.cawfee83.stowcraft.husbandry.chicken.ChickenChestModel;
import com.cawfee83.stowcraft.husbandry.chicken.ChickenChestRenderer;
import com.cawfee83.stowcraft.husbandry.pig.PigChestModel;
import com.cawfee83.stowcraft.husbandry.panda.PandaChestModel;
import com.cawfee83.stowcraft.husbandry.polarbear.PolarBearChestModel;
import com.cawfee83.stowcraft.husbandry.bee.BeeChestModel;
import com.cawfee83.stowcraft.husbandry.horse.HorseChestModel;
import com.cawfee83.stowcraft.hostility.warden.WardenChestModel;
import com.cawfee83.stowcraft.hostility.wither_skeleton.WitherSkeletonChestModel;
import com.cawfee83.stowcraft.hostility.witch.WitchChestModel;
import com.cawfee83.stowcraft.hostility.magma_cube.MagmaCubeChestModel;
import com.cawfee83.stowcraft.hostility.slime.SlimeChestModel;
import com.cawfee83.stowcraft.hostility.ghast.GhastChestModel;
import com.cawfee83.stowcraft.hostility.blaze.BlazeChestModel;
import com.cawfee83.stowcraft.hostility.zombified_piglin.ZombifiedPiglinChestModel;
import com.cawfee83.stowcraft.hostility.enderman.EndermanChestModel;
import com.cawfee83.stowcraft.hostility.ender_dragon.EnderDragonChestModel;
import com.cawfee83.stowcraft.hostility.wither.WitherChestModel;
import com.cawfee83.stowcraft.industrial.toolbox.ToolboxChestModel;
import com.cawfee83.stowcraft.industrial.piston_vault.PistonVaultChestModel;
import com.cawfee83.stowcraft.industrial.security_vault.SecurityVaultChestModel;
import com.cawfee83.stowcraft.industrial.compressor.CompressorChestModel;
import com.cawfee83.stowcraft.industrial.battery.BatteryChestModel;
import com.cawfee83.stowcraft.industrial.gearbox.GearboxChestModel;
import com.cawfee83.stowcraft.industrial.hazard_locker.HazardLockerChestModel;
import com.cawfee83.stowcraft.industrial.steel_crate.SteelCrateChestModel;
import com.cawfee83.stowcraft.apiary.beehive.BeehiveChestModel;
import com.cawfee83.stowcraft.apiary.honeycomb.HoneycombChestModel;
import com.cawfee83.stowcraft.apiary.honey.HoneyChestModel;
import com.cawfee83.stowcraft.husbandry.strider.StriderChestModel;
import com.cawfee83.stowcraft.husbandry.villager.VillagerChestModel;
import com.cawfee83.stowcraft.husbandry.bat.BatChestModel;
import com.cawfee83.stowcraft.husbandry.parrot.ParrotChestModel;
import com.cawfee83.stowcraft.hostility.phantom.PhantomChestModel;
import com.cawfee83.stowcraft.hostility.vex.VexChestModel;
import com.cawfee83.stowcraft.hostility.guardian.GuardianChestModel;
import com.cawfee83.stowcraft.hostility.spider.SpiderChestModel;
import com.cawfee83.stowcraft.hostility.creeper.CreeperChestModel;
import com.cawfee83.stowcraft.hostility.skeleton.SkeletonChestModel;
import com.cawfee83.stowcraft.hostility.zombie.ZombieChestModel;
import com.cawfee83.stowcraft.husbandry.camel.CamelChestModel;
import com.cawfee83.stowcraft.husbandry.mooshroom.MooshroomChestModel;
import com.cawfee83.stowcraft.husbandry.llama.LlamaChestModel;
import com.cawfee83.stowcraft.husbandry.turtle.TurtleChestModel;
import com.cawfee83.stowcraft.husbandry.goat.GoatChestModel;
import com.cawfee83.stowcraft.husbandry.donkey.DonkeyChestModel;
import com.cawfee83.stowcraft.husbandry.bee.BeeChestRenderer;
import com.cawfee83.stowcraft.husbandry.horse.HorseChestRenderer;
import com.cawfee83.stowcraft.hostility.warden.WardenChestRenderer;
import com.cawfee83.stowcraft.hostility.wither_skeleton.WitherSkeletonChestRenderer;
import com.cawfee83.stowcraft.hostility.witch.WitchChestRenderer;
import com.cawfee83.stowcraft.hostility.magma_cube.MagmaCubeChestRenderer;
import com.cawfee83.stowcraft.hostility.slime.SlimeChestRenderer;
import com.cawfee83.stowcraft.hostility.ghast.GhastChestRenderer;
import com.cawfee83.stowcraft.hostility.blaze.BlazeChestRenderer;
import com.cawfee83.stowcraft.hostility.zombified_piglin.ZombifiedPiglinChestRenderer;
import com.cawfee83.stowcraft.hostility.enderman.EndermanChestRenderer;
import com.cawfee83.stowcraft.hostility.ender_dragon.EnderDragonChestRenderer;
import com.cawfee83.stowcraft.hostility.wither.WitherChestRenderer;
import com.cawfee83.stowcraft.industrial.toolbox.ToolboxChestRenderer;
import com.cawfee83.stowcraft.industrial.piston_vault.PistonVaultChestRenderer;
import com.cawfee83.stowcraft.industrial.security_vault.SecurityVaultChestRenderer;
import com.cawfee83.stowcraft.industrial.compressor.CompressorChestRenderer;
import com.cawfee83.stowcraft.industrial.battery.BatteryChestRenderer;
import com.cawfee83.stowcraft.industrial.gearbox.GearboxChestRenderer;
import com.cawfee83.stowcraft.industrial.hazard_locker.HazardLockerChestRenderer;
import com.cawfee83.stowcraft.industrial.steel_crate.SteelCrateChestRenderer;
import com.cawfee83.stowcraft.apiary.beehive.BeehiveChestRenderer;
import com.cawfee83.stowcraft.apiary.honeycomb.HoneycombChestRenderer;
import com.cawfee83.stowcraft.apiary.honey.HoneyChestRenderer;
import com.cawfee83.stowcraft.husbandry.strider.StriderChestRenderer;
import com.cawfee83.stowcraft.husbandry.villager.VillagerChestRenderer;
import com.cawfee83.stowcraft.husbandry.bat.BatChestRenderer;
import com.cawfee83.stowcraft.husbandry.parrot.ParrotChestRenderer;
import com.cawfee83.stowcraft.hostility.phantom.PhantomChestRenderer;
import com.cawfee83.stowcraft.hostility.vex.VexChestRenderer;
import com.cawfee83.stowcraft.hostility.guardian.GuardianChestRenderer;
import com.cawfee83.stowcraft.hostility.spider.SpiderChestRenderer;
import com.cawfee83.stowcraft.hostility.creeper.CreeperChestRenderer;
import com.cawfee83.stowcraft.hostility.skeleton.SkeletonChestRenderer;
import com.cawfee83.stowcraft.hostility.zombie.ZombieChestRenderer;
import com.cawfee83.stowcraft.husbandry.camel.CamelChestRenderer;
import com.cawfee83.stowcraft.husbandry.mooshroom.MooshroomChestRenderer;
import com.cawfee83.stowcraft.husbandry.llama.LlamaChestRenderer;
import com.cawfee83.stowcraft.husbandry.turtle.TurtleChestRenderer;
import com.cawfee83.stowcraft.husbandry.goat.GoatChestRenderer;
import com.cawfee83.stowcraft.husbandry.donkey.DonkeyChestRenderer;
import com.cawfee83.stowcraft.husbandry.polarbear.PolarBearChestRenderer;
import com.cawfee83.stowcraft.husbandry.panda.PandaChestRenderer;
import com.cawfee83.stowcraft.husbandry.pig.PigChestRenderer;
import com.cawfee83.stowcraft.husbandry.cow.CowChestModel;
import com.cawfee83.stowcraft.husbandry.cow.CowChestRenderer;
import com.cawfee83.stowcraft.husbandry.sheep.SheepChestModel;
import com.cawfee83.stowcraft.husbandry.wolf.WolfChestModel;
import com.cawfee83.stowcraft.husbandry.cat.CatChestModel;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestModel;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestModel;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestModel;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestModel;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestRenderer;
import com.cawfee83.stowcraft.husbandry.axolotl.AxolotlChestScreen;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestRenderer;
import com.cawfee83.stowcraft.husbandry.frog.FrogChestScreen;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestRenderer;
import com.cawfee83.stowcraft.husbandry.rabbit.RabbitChestScreen;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestRenderer;
import com.cawfee83.stowcraft.husbandry.fox.FoxChestScreen;
import com.cawfee83.stowcraft.husbandry.cat.CatChestRenderer;
import com.cawfee83.stowcraft.husbandry.cat.CatChestScreen;
import com.cawfee83.stowcraft.husbandry.wolf.WolfChestRenderer;
import com.cawfee83.stowcraft.husbandry.sheep.SheepChestRenderer;
import com.cawfee83.stowcraft.displaycase.DisplayCaseModel;
import com.cawfee83.stowcraft.displaycase.DisplayCaseRenderer;
import com.cawfee83.stowcraft.displaycase.DisplayCaseScreen;
import com.cawfee83.stowcraft.aquatic.aquarium.AquariumChestScreen;
import com.cawfee83.stowcraft.fortress.FortressChestModel;
import com.cawfee83.stowcraft.fortress.FortressChestRenderer;
import com.cawfee83.stowcraft.log.LogChestModel;
import com.cawfee83.stowcraft.log.LogChestRenderer;
import com.cawfee83.stowcraft.metal.MetalChestModel;
import com.cawfee83.stowcraft.metal.MetalChestRenderer;
import com.cawfee83.stowcraft.mineral.MineralChestModel;
import com.cawfee83.stowcraft.mineral.MineralChestRenderer;
import com.cawfee83.stowcraft.coffer.StoneBrickCofferModel;
import com.cawfee83.stowcraft.coffer.StoneBrickCofferRenderer;
import com.cawfee83.stowcraft.reliquary.VoidReliquaryModel;
import com.cawfee83.stowcraft.reliquary.VoidReliquaryRenderer;
import com.cawfee83.stowcraft.common.StowcraftContainerScreen;


import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = Stowcraft.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void setup(net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.SATCHEL_MENU.get(), StowcraftContainerScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.DISPLAY_CASE_MENU.get(), DisplayCaseScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.AQUARIUM_CHEST_MENU.get(), AquariumChestScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.CAT_CHEST_MENU.get(), CatChestScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.FOX_CHEST_MENU.get(), FoxChestScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.RABBIT_CHEST_MENU.get(), RabbitChestScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.FROG_CHEST_MENU.get(), FrogChestScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.AXOLOTL_CHEST_MENU.get(), AxolotlChestScreen::new);
            net.minecraft.client.gui.screens.MenuScreens.register(Stowcraft.NAUTILUS_CLAM_MENU.get(), StowcraftContainerScreen::new);
        });
    }

    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event) {

        event.registerBlockEntityRenderer(Stowcraft.WOOL_CHEST_ENTITY.get(), SheepChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.WOLF_CHEST_ENTITY.get(), WolfChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.CAT_CHEST_ENTITY.get(), CatChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.FOX_CHEST_ENTITY.get(), FoxChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.RABBIT_CHEST_ENTITY.get(), RabbitChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.FROG_CHEST_ENTITY.get(), FrogChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.AXOLOTL_CHEST_ENTITY.get(), AxolotlChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.PIG_CHEST_ENTITY.get(), PigChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.PANDA_CHEST_ENTITY.get(), PandaChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.POLAR_BEAR_CHEST_ENTITY.get(), PolarBearChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.BEE_CHEST_ENTITY.get(), BeeChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.HORSE_CHEST_ENTITY.get(), HorseChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.WARDEN_CHEST_ENTITY.get(), WardenChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.WITHER_SKELETON_CHEST_ENTITY.get(), WitherSkeletonChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.WITCH_CHEST_ENTITY.get(), WitchChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.MAGMA_CUBE_CHEST_ENTITY.get(), MagmaCubeChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.SLIME_CHEST_ENTITY.get(), SlimeChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.GHAST_CHEST_ENTITY.get(), GhastChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.BLAZE_CHEST_ENTITY.get(), BlazeChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.ZOMBIFIED_PIGLIN_CHEST_ENTITY.get(), ZombifiedPiglinChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.ENDERMAN_CHEST_ENTITY.get(), EndermanChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.ENDER_DRAGON_CHEST_ENTITY.get(), EnderDragonChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.WITHER_CHEST_ENTITY.get(), WitherChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.TOOLBOX_CHEST_ENTITY.get(), ToolboxChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.PISTON_VAULT_CHEST_ENTITY.get(), PistonVaultChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.SECURITY_VAULT_CHEST_ENTITY.get(), SecurityVaultChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.COMPRESSOR_CHEST_ENTITY.get(), CompressorChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.BATTERY_CHEST_ENTITY.get(), BatteryChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.GEARBOX_CHEST_ENTITY.get(), GearboxChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.HAZARD_LOCKER_CHEST_ENTITY.get(), HazardLockerChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.STEEL_CRATE_CHEST_ENTITY.get(), SteelCrateChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.BEEHIVE_CHEST_ENTITY.get(), BeehiveChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.HONEYCOMB_CHEST_ENTITY.get(), HoneycombChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.HONEY_CHEST_ENTITY.get(), HoneyChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.STRIDER_CHEST_ENTITY.get(), StriderChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.VILLAGER_CHEST_ENTITY.get(), VillagerChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.BAT_CHEST_ENTITY.get(), BatChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.PARROT_CHEST_ENTITY.get(), ParrotChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.PHANTOM_CHEST_ENTITY.get(), PhantomChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.VEX_CHEST_ENTITY.get(), VexChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.GUARDIAN_CHEST_ENTITY.get(), GuardianChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.SPIDER_CHEST_ENTITY.get(), SpiderChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.CREEPER_CHEST_ENTITY.get(), CreeperChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.SKELETON_CHEST_ENTITY.get(), SkeletonChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.ZOMBIE_CHEST_ENTITY.get(), ZombieChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.CAMEL_CHEST_ENTITY.get(), CamelChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.MOOSHROOM_CHEST_ENTITY.get(), MooshroomChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.LLAMA_CHEST_ENTITY.get(), LlamaChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.TURTLE_CHEST_ENTITY.get(), TurtleChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.GOAT_CHEST_ENTITY.get(), GoatChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.DONKEY_CHEST_ENTITY.get(), DonkeyChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.CHICKEN_CHEST_ENTITY.get(), ChickenChestRenderer::new);
        event.registerBlockEntityRenderer(
                Stowcraft.LEATHER_SATCHEL_ENTITY.get(),
                CowChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.STONE_BRICK_COFFER_ENTITY.get(), StoneBrickCofferRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.LOG_CHEST_ENTITY.get(), LogChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.METAL_CHEST_ENTITY.get(), MetalChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.MINERAL_CHEST_ENTITY.get(), MineralChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.GLACIAL_CHEST_ENTITY.get(), GlacialChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.AQUARIUM_CHEST_ENTITY.get(), AquariumChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.NAUTILUS_CLAM_ENTITY.get(), NautilusClamRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.SNOWBOUND_CHEST_ENTITY.get(), SnowboundChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.PRISMARINE_CHEST_ENTITY.get(), PrismarineChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.CORAL_CHEST_ENTITY.get(), CoralChestRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.DISPLAY_CASE_ENTITY.get(), DisplayCaseRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.VOID_RELIQUARY_ENTITY.get(), VoidReliquaryRenderer::new);
        event.registerBlockEntityRenderer(Stowcraft.FORTRESS_CHEST_ENTITY.get(), FortressChestRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(
            EntityRenderersEvent.RegisterLayerDefinitions event) {

        event.registerLayerDefinition(SheepChestModel.LAYER_LOCATION, SheepChestModel::createBodyLayer);
        event.registerLayerDefinition(WolfChestModel.LAYER_LOCATION, WolfChestModel::createBodyLayer);
        event.registerLayerDefinition(CatChestModel.LAYER_LOCATION, CatChestModel::createBodyLayer);
        event.registerLayerDefinition(FoxChestModel.LAYER_LOCATION, FoxChestModel::createBodyLayer);
        event.registerLayerDefinition(RabbitChestModel.LAYER_LOCATION, RabbitChestModel::createBodyLayer);
        event.registerLayerDefinition(FrogChestModel.LAYER_LOCATION, FrogChestModel::createBodyLayer);
        event.registerLayerDefinition(AxolotlChestModel.LAYER_LOCATION, AxolotlChestModel::createBodyLayer);
        event.registerLayerDefinition(PigChestModel.LAYER_LOCATION, PigChestModel::createBodyLayer);
        event.registerLayerDefinition(PandaChestModel.LAYER_LOCATION, PandaChestModel::createBodyLayer);
        event.registerLayerDefinition(PolarBearChestModel.LAYER_LOCATION, PolarBearChestModel::createBodyLayer);
        event.registerLayerDefinition(BeeChestModel.LAYER_LOCATION, BeeChestModel::createBodyLayer);
        event.registerLayerDefinition(HorseChestModel.LAYER_LOCATION, HorseChestModel::createBodyLayer);
        event.registerLayerDefinition(WardenChestModel.LAYER_LOCATION, WardenChestModel::createBodyLayer);
        event.registerLayerDefinition(WitherSkeletonChestModel.LAYER_LOCATION, WitherSkeletonChestModel::createBodyLayer);
        event.registerLayerDefinition(WitchChestModel.LAYER_LOCATION, WitchChestModel::createBodyLayer);
        event.registerLayerDefinition(MagmaCubeChestModel.LAYER_LOCATION, MagmaCubeChestModel::createBodyLayer);
        event.registerLayerDefinition(SlimeChestModel.LAYER_LOCATION, SlimeChestModel::createBodyLayer);
        event.registerLayerDefinition(GhastChestModel.LAYER_LOCATION, GhastChestModel::createBodyLayer);
        event.registerLayerDefinition(BlazeChestModel.LAYER_LOCATION, BlazeChestModel::createBodyLayer);
        event.registerLayerDefinition(ZombifiedPiglinChestModel.LAYER_LOCATION, ZombifiedPiglinChestModel::createBodyLayer);
        event.registerLayerDefinition(EndermanChestModel.LAYER_LOCATION, EndermanChestModel::createBodyLayer);
        event.registerLayerDefinition(EnderDragonChestModel.LAYER_LOCATION, EnderDragonChestModel::createBodyLayer);
        event.registerLayerDefinition(WitherChestModel.LAYER_LOCATION, WitherChestModel::createBodyLayer);
        event.registerLayerDefinition(ToolboxChestModel.LAYER_LOCATION, ToolboxChestModel::createBodyLayer);
        event.registerLayerDefinition(PistonVaultChestModel.LAYER_LOCATION, PistonVaultChestModel::createBodyLayer);
        event.registerLayerDefinition(SecurityVaultChestModel.LAYER_LOCATION, SecurityVaultChestModel::createBodyLayer);
        event.registerLayerDefinition(CompressorChestModel.LAYER_LOCATION, CompressorChestModel::createBodyLayer);
        event.registerLayerDefinition(BatteryChestModel.LAYER_LOCATION, BatteryChestModel::createBodyLayer);
        event.registerLayerDefinition(GearboxChestModel.LAYER_LOCATION, GearboxChestModel::createBodyLayer);
        event.registerLayerDefinition(HazardLockerChestModel.LAYER_LOCATION, HazardLockerChestModel::createBodyLayer);
        event.registerLayerDefinition(SteelCrateChestModel.LAYER_LOCATION, SteelCrateChestModel::createBodyLayer);
        event.registerLayerDefinition(BeehiveChestModel.LAYER_LOCATION, BeehiveChestModel::createBodyLayer);
        event.registerLayerDefinition(HoneycombChestModel.LAYER_LOCATION, HoneycombChestModel::createBodyLayer);
        event.registerLayerDefinition(HoneyChestModel.LAYER_LOCATION, HoneyChestModel::createBodyLayer);
        event.registerLayerDefinition(StriderChestModel.LAYER_LOCATION, StriderChestModel::createBodyLayer);
        event.registerLayerDefinition(VillagerChestModel.LAYER_LOCATION, VillagerChestModel::createBodyLayer);
        event.registerLayerDefinition(BatChestModel.LAYER_LOCATION, BatChestModel::createBodyLayer);
        event.registerLayerDefinition(ParrotChestModel.LAYER_LOCATION, ParrotChestModel::createBodyLayer);
        event.registerLayerDefinition(PhantomChestModel.LAYER_LOCATION, PhantomChestModel::createBodyLayer);
        event.registerLayerDefinition(VexChestModel.LAYER_LOCATION, VexChestModel::createBodyLayer);
        event.registerLayerDefinition(GuardianChestModel.LAYER_LOCATION, GuardianChestModel::createBodyLayer);
        event.registerLayerDefinition(SpiderChestModel.LAYER_LOCATION, SpiderChestModel::createBodyLayer);
        event.registerLayerDefinition(CreeperChestModel.LAYER_LOCATION, CreeperChestModel::createBodyLayer);
        event.registerLayerDefinition(SkeletonChestModel.LAYER_LOCATION, SkeletonChestModel::createBodyLayer);
        event.registerLayerDefinition(ZombieChestModel.LAYER_LOCATION, ZombieChestModel::createBodyLayer);
        event.registerLayerDefinition(CamelChestModel.LAYER_LOCATION, CamelChestModel::createBodyLayer);
        event.registerLayerDefinition(MooshroomChestModel.LAYER_LOCATION, MooshroomChestModel::createBodyLayer);
        event.registerLayerDefinition(LlamaChestModel.LAYER_LOCATION, LlamaChestModel::createBodyLayer);
        event.registerLayerDefinition(TurtleChestModel.LAYER_LOCATION, TurtleChestModel::createBodyLayer);
        event.registerLayerDefinition(GoatChestModel.LAYER_LOCATION, GoatChestModel::createBodyLayer);
        event.registerLayerDefinition(DonkeyChestModel.LAYER_LOCATION, DonkeyChestModel::createBodyLayer);
        event.registerLayerDefinition(ChickenChestModel.LAYER_LOCATION, ChickenChestModel::createBodyLayer);
        event.registerLayerDefinition(
                CowChestModel.LAYER_LOCATION,
                CowChestModel::createBodyLayer);
        event.registerLayerDefinition(StoneBrickCofferModel.LAYER_LOCATION, StoneBrickCofferModel::createBodyLayer);
        event.registerLayerDefinition(LogChestModel.LAYER_LOCATION, LogChestModel::createBodyLayer);
        event.registerLayerDefinition(MetalChestModel.LAYER_LOCATION, MetalChestModel::createBodyLayer);
        event.registerLayerDefinition(MineralChestModel.LAYER_LOCATION, MineralChestModel::createBodyLayer);
        event.registerLayerDefinition(GlacialChestModel.LAYER_LOCATION, GlacialChestModel::createBodyLayer);
        event.registerLayerDefinition(AquariumChestModel.LAYER_LOCATION, AquariumChestModel::createBodyLayer);
        event.registerLayerDefinition(NautilusClamModel.LAYER_LOCATION, NautilusClamModel::createBodyLayer);
        event.registerLayerDefinition(SnowboundChestModel.LAYER_LOCATION, SnowboundChestModel::createBodyLayer);
        event.registerLayerDefinition(PrismarineChestModel.LAYER_LOCATION, PrismarineChestModel::createBodyLayer);
        event.registerLayerDefinition(PrismarineBricksChestModel.LAYER_LOCATION, PrismarineBricksChestModel::createBodyLayer);
        event.registerLayerDefinition(DarkPrismarineChestModel.LAYER_LOCATION, DarkPrismarineChestModel::createBodyLayer);
        event.registerLayerDefinition(SeaLanternChestModel.LAYER_LOCATION, SeaLanternChestModel::createBodyLayer);
        event.registerLayerDefinition(TidalChestModel.LAYER_LOCATION, TidalChestModel::createBodyLayer);
        event.registerLayerDefinition(TubeCoralChestModel.LAYER_LOCATION, TubeCoralChestModel::createBodyLayer);
        event.registerLayerDefinition(BrainCoralChestModel.LAYER_LOCATION, BrainCoralChestModel::createBodyLayer);
        event.registerLayerDefinition(BubbleCoralChestModel.LAYER_LOCATION, BubbleCoralChestModel::createBodyLayer);
        event.registerLayerDefinition(FireCoralChestModel.LAYER_LOCATION, FireCoralChestModel::createBodyLayer);
        event.registerLayerDefinition(HornCoralChestModel.LAYER_LOCATION, HornCoralChestModel::createBodyLayer);
        event.registerLayerDefinition(DeadCoralChestModel.LAYER_LOCATION, DeadCoralChestModel::createBodyLayer);
        event.registerLayerDefinition(DisplayCaseModel.LAYER_LOCATION, DisplayCaseModel::createBodyLayer);
        event.registerLayerDefinition(VoidReliquaryModel.LAYER_LOCATION, VoidReliquaryModel::createBodyLayer);
        event.registerLayerDefinition(FortressChestModel.LAYER_LOCATION, FortressChestModel::createBodyLayer);
    }
}