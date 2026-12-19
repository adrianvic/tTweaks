package org.tenkuma.tweaks;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.tenkuma.tweaks.brewing.ExtendedPotionRecipe;
import org.tenkuma.tweaks.mixin.command.ConfigCommand;
import org.tenkuma.tweaks.sleepheal.SleepHealEventHandler;

public class VersionHandler {
    public static void registerCommands(FMLServerStartingEvent ev) {
        ev.registerServerCommand(new ConfigCommand());
    }

    public static void registerEvents(FMLPostInitializationEvent ev) {
        MinecraftForge.EVENT_BUS.register(new SleepHealEventHandler());
    }

    public static void registerRecipes(FMLInitializationEvent ev) {
        if (Config.enableUnlimitedBrewing) {
            BrewingRecipeRegistry.addRecipe(new ExtendedPotionRecipe());
        }
    }
}
