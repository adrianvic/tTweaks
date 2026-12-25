package org.tenkuma.tweaks;

import net.minecraftforge.fml.relauncher.CoreModManager;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import zone.rong.mixinbooter.IEarlyMixinLoader;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * This had to exist so I wouldn't die.
 * The game won't start without it, saying tTweaks is a duplicate of itself.
 * It has something to do with MixinBooter I guess.
 * AAAAAGHHH.
 * - tenkuma
 */
public class TweaksCore implements IFMLLoadingPlugin, IEarlyMixinLoader {

    @Override
    public List<String> getMixinConfigs() {
        return Arrays.asList("mixins.tweaks.json", "@MIXINFILE@");
    }

    @Override
    public String[] getASMTransformerClass() {
        return null;
    }

    @Override
    public String getModContainerClass() {
        return null;
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
        Object location = data.get("coremodLocation");
        if (location instanceof File) {
            CoreModManager.getIgnoredMods().remove(((File) location).getName());
        }
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}