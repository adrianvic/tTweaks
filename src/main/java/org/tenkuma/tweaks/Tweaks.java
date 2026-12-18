package org.tenkuma.tweaks;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.apache.logging.log4j.Logger;
import org.tenkuma.tweaks.brewing.ExtendedPotionRecipe;
import org.tenkuma.tweaks.command.ConfigCommand;
import org.tenkuma.tweaks.realtime.RealTimeHandler;
import org.tenkuma.tweaks.safezone.ScreenOffsetHandler;
import org.tenkuma.tweaks.sleepheal.SleepHealHandler;

@Mod(modid = Tweaks.modId, name = Tweaks.name, version = "@MODVERSION@", acceptedMinecraftVersions = "@GAMEVERSION@", dependencies = "required-after:mixinbooter")
public class Tweaks {
    public static final String modId = "tweaks";
    public static final String name = "Tweaks";

    public static Logger logger;

    @Mod.Instance(modId)
    public static Tweaks instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        logger.info("{} is loading...", name);
        Config.load(event.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (Config.enableUnlimitedBrewing) {
            BrewingRecipeRegistry.addRecipe(new ExtendedPotionRecipe());
        }
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ScreenOffsetHandler());
        MinecraftForge.EVENT_BUS.register(new SleepHealHandler());
        MinecraftForge.EVENT_BUS.register(new RealTimeHandler());
    }

    @Mod.EventHandler
    public void serverStart(FMLServerStartingEvent event) {
        event.registerServerCommand(new ConfigCommand());
    }
}
