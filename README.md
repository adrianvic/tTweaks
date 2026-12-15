# Let Me See It!

<img width="auto" height="100px" align="left" alt="Let Me See It logo" src="https://github.com/user-attachments/assets/d42342ed-471b-443e-95bf-c3da1e20f311" />

This mod allows you to configure vertical and horizontal safe zones to your in-game GUI. It also adds an option to keep your chat distant from the hotbar.

For me, it's purely for the aesthetics, but it may also be useful for people playing in environments where the screen borders are cut off (that happened once to me in a TV).

## Configuration
The configuration lies inside `.minecraft/config/safezone.cfg` and is self-documented.

## How it works
Forge fires events when rendering most of the GUI, this mod listens and moves these. For ones not exposed, it extends the element class and replaces the drawing function.

## Compatibility
I made this plugin for 1.10.2, but you can contribute with code for other versions, issues asking for other versions or reporting more already working versions. This can be done in the **project issue tracker** or by emailing **modrinth@tenkuma.org**.
