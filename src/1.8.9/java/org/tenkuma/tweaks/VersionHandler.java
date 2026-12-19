package org.tenkuma.tweaks;

import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.tenkuma.tweaks.brewing.ExtendedPotionRecipe;

public class VersionHandler {
    public static void registerCommands(FMLServerStartingEvent ev) {
    }

    public static void registerEvents(FMLPostInitializationEvent ev) {
    }

    public static void registerRecipes(FMLInitializationEvent ev) {
        if (Config.enableUnlimitedBrewing) {
            BrewingRecipeRegistry.addRecipe(new ExtendedPotionRecipe());
        }
    }
}
