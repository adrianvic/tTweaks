package org.tenkuma.tweaks;

import net.minecraftforge.common.config.Configuration;
import scala.Int;

import java.io.File;
import java.time.ZoneId;

public class Config {
    public static Configuration CFG;

    // Brewing
    public static boolean enableUnlimitedBrewing;
    public static int maxPotionDuration;
    public static int potionDurationIncreasePerRedstone;
    public static int strongPotionDurationIncreasePerRedstone;

    // Let Me See It!
    public static float horizontalOffset;
    public static float verticalOffset;
    public static float chatOffset;
    public static boolean bossBarCorrection;

    // HealerBed
    public static int healAmount;
    public static int feedAmount;
    public static int saturationAmount;
    public static boolean requireSleepUntilMorning;

    // Realtime
    public static boolean enableRealtime;
    public static String timezone;

    public static void load(File file) {
        CFG = new Configuration(file);
        CFG.load();
        sync();
    }

    public static void sync() {
        try {
            CFG.load();

            // Brewing
            enableUnlimitedBrewing = CFG.getBoolean(
                    "enableUnlimitedBrewing",
                    "brewing",
                    true,
                    "Whether unlimited potion duration extension with redstone should be enabled or not.");

            maxPotionDuration = CFG.getInt(
                    "maxPotionDuration", "brewing", 1800, 0, Int.MaxValue(),
                    "Duration cap for potions extended with redstone. Does not affect vanilla first-time redstone recipe. Set to 0 to disable."
            );

            potionDurationIncreasePerRedstone = CFG.getInt(
                    "potionDurationIncreasePerRedstone", "brewing", 120, 0, Int.MaxValue(),
                    "How many seconds will brewing redstone on top of a potion increase it's duration. Set 0 to disable."
            );

            strongPotionDurationIncreasePerRedstone = CFG.getInt(
                    "potionDurationIncreasePerRedstone", "brewing", 30, 0, Int.MaxValue(),
                    "How many seconds will brewing redstone on top of a potion of level II or more increase it's duration. Set 0 to disable."
            );

            // LetMeSeeIt!
            horizontalOffset = CFG.getFloat(
                    "horizontalOffset", "safezone", 20, 0, Float.MAX_VALUE,
                    "Horizontal offset"
            );

            verticalOffset = CFG.getFloat(
                    "verticalOffset", "safezone", 20, 0, Float.MAX_VALUE,
                    "Vertical offset"
            );

            chatOffset = CFG.getFloat(
                    "chatOffset", "safezone", 20, 0, Float.MAX_VALUE,
                    "Chat offset. Chat spacing from hotbar is small, change this to separate the two."
            );

            bossBarCorrection = CFG.getBoolean(
                    "bossBarCorrection", "safezone", true,
                    "Disable this if not using safe zone (eg. setting everything to 0). By default, boss bar has a vertical offset of 12, this will remove that so it's not applied over your offset."
            );

            // HealerBed
            healAmount = CFG.getInt(
                    "healAmount", "sleepheal", 4, 0, 20,
                    "Amount of health to restore per night; 2 is one heart.");

            saturationAmount = CFG.getInt(
                    "saturationAmount", "sleepheal", 0, 0, 20,
                    "Invisible hunger acumulated when eating multiple times, will be consumed before visible hunger.");

            feedAmount = CFG.getInt(
                    "feedAmount", "sleepheal", 0, 0, 20,
                    "Amount of hunger to restore per night; 2 is one slot.");

            requireSleepUntilMorning = CFG.getBoolean(
                    "requireSleepUntilMorning", "sleepheal", true,
                    "Only heal when player leaves the bed at daytime, otherwise the player can get out the bed early and still heal.");

            // Realtime
            enableRealtime = CFG.getBoolean(
                    "enableRealtime", "realtime", false,
                    "Enable syncing your game world time with real world time.");

            timezone = CFG.getString(
                    "timezone", "realtime", ZoneId.systemDefault().toString(),
                    "Timezone that will be synced to your world time.");
        } finally {
            if (CFG.hasChanged()) {
                CFG.save();
            }
        }
    }
}
