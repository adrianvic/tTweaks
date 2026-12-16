package org.tenkuma.safezone;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class Config {
    public static float horizontalOffset;
    public static float verticalOffset;
    public static float chatOffset;
    public static boolean bossBarCorrection;

    public static void load(File file) {
        Configuration config = new Configuration(file);

        try {
            config.load();

            horizontalOffset = config.getFloat(
                    "horizontalOffset",
                    Configuration.CATEGORY_GENERAL,
                    20,
                    0,
                    Float.MAX_VALUE,
                    "Horizontal offset"
            );

            verticalOffset = config.getFloat(
                    "verticalOffset",
                    Configuration.CATEGORY_GENERAL,
                    20,
                    0,
                    Float.MAX_VALUE,
                    "Vertical offset"
            );

            chatOffset = config.getFloat(
                    "chatOffset",
                    Configuration.CATEGORY_GENERAL,
                    20,
                    0,
                    Float.MAX_VALUE,
                    "Chat offset. Chat spacing from hotbar is small, change this to separate the two."
            );

            bossBarCorrection = config.getBoolean(
                    "bossBarCorrection",
                    Configuration.CATEGORY_GENERAL,
                    true,
                    "By default, boss bar has a vertical offset of 12, this will remove that so it's not applied over your offset."
            );
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
}
