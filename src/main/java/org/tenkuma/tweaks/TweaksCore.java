package org.tenkuma.tweaks;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

import java.util.Map;

/**
 * This had to exist so I wouldn't die.
 * The game won't start without it, saying tTweaks is a duplicate of itself.
 * It has something to do with MixinBooter I guess.
 * AAAAAGHHH.
 * - tenkuma
 */
public class TweaksCore implements IFMLLoadingPlugin {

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
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}