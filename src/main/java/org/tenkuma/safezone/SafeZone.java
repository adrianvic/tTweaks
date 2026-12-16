package org.tenkuma.safezone;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(modid = SafeZone.modId, name = SafeZone.name, version = "@MODVERSION@", acceptedMinecraftVersions = "@GAMEVERSION@", dependencies = "required-after:mixinbooter")
public class SafeZone {
    public static final String modId = "safezone";
    public static final String name = "Let Me See It!";

    public static Logger logger;

    @Mod.Instance(modId)
    public static SafeZone instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        logger.info("{} is loading...", name);
        Config.load(event.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {}

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new OffsetHandler());
    }
}
