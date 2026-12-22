package org.tenkuma.tweaks;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Logger;
import org.tenkuma.tweaks.experience.ExperienceEventHandler;
import org.tenkuma.tweaks.realtime.RealTimeHandler;
import org.tenkuma.tweaks.safezone.ScreenOffsetHandler;

@Mod(modid = Tweaks.modId, name = Tweaks.name, version = "@MODVERSION@", acceptedMinecraftVersions = "@GAMEVERSION@", dependencies = "required-after:mixinbooter")
public class Tweaks {
    public static final String modId = "tenkumatweaks";
    public static final String name = "tTweaks";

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
        VersionHandler.registerRecipes(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new RealTimeHandler());
        MinecraftForge.EVENT_BUS.register(new ExperienceEventHandler());
        VersionHandler.registerEvents(event);
    }

    @SideOnly(Side.CLIENT)
    @Mod.EventHandler
    public void postInitClient(FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ScreenOffsetHandler());
    }

    @Mod.EventHandler
    public void serverStart(FMLServerStartingEvent event) {
        VersionHandler.registerCommands(event);
    }
}
