package org.tenkuma.safezone;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.tenkuma.safezone.override.OffsetGuiAchievement;
import org.tenkuma.safezone.override.OffsetGuiIngame;

@Mod(modid = SafeZone.modId, name = SafeZone.name, version = SafeZone.version, acceptedMinecraftVersions = "[1.10.2]")
public class SafeZone {
    public static final String modId = "safezone";
    public static final String version = "1.0.0";
    public static final String name = "Let Me See It";

    @Mod.Instance(modId)
    public static SafeZone instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        System.out.println(name + " is loading...");
        Config.load(event.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {

    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new OffsetHandler());
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent event) {
        Minecraft mc = Minecraft.getMinecraft();

        if (!(mc.ingameGUI instanceof OffsetGuiIngame)) {
            mc.ingameGUI = new OffsetGuiIngame(mc);
        }

        if (!(mc.guiAchievement instanceof OffsetGuiAchievement)) {
            mc.guiAchievement = new OffsetGuiAchievement(mc);
        }
    }
}
