# tTewaks
This mod provides random tweaks for older Minecraft Forge.

This mod came to life after I found myself overwhelmed managing multiple tweak mods I have made (HealerBed, Let Me See It!, TimeKeeper, and one that became the **brewing** module).

## Configuration
The generated `tweaks.cfg` file is self-documented. It can be probed and written to by using the in-game command `/tfg`.

## Modules
### Sleep Heal
This module provides a simple way to heal/feed the player when/after sleeping, with customizability in mind.

### Safe zone
This module allows you to configure vertical and horizontal safe zones to your in-game GUI. It also adds an option to keep your chat distant from the \hotbar.

### Brewing
This module extends vanilla brewing by allowing you to extend potion duration by adding more redstone to the mixture. You can set a time limit and how many steps it takes to get to it, both for level I and >II potions.

### Real Time
This module syncs your world time with real world time. You can set a custom timezone.

## Fixes

- Lingering potions are hardcoded to show 1/4 of the effect actual duration, but custom effects would not reflect that when using the potion. Now the displayed time is consistent with the effect time you get.