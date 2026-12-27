
# Grapple Hook
This is my first mod, and since I'm new to Java, this took longer than I expected.
# How it works
So basically, how it works is that anytime the player right clicks, it runs `UseItemCallback.EVENT`, which checks if the player is holding a fishing rod and the bobber is set. It next checks if the name is Grapple Hook. If it is, and it is not in the water and is hitting something, then it subtracts vectors to get a vector toward the hook, then normalizes it. It then launches the player.  
After launching, there is a 1.5 seconds cooldown, and the rod takes 2 points of damage. It also cleans up by deleting the bobber and passing `InteractionResult.SUCCESS` to hide the default fishing rod animation. Currently, there are no sounds.
# How to install it
## Requirements
* Fabric Loader
* Fabric API
* Minecraft 1.21+
  
Install the JAR file from the release, and drag it into the mods folder in Minecraft.
# How to use it
Simply rename a fishing rod to `Grapple Hook` and right click once on the block you want to be launched to, then right click it again.
# Video
[Screen recording 2026-12-26 8.19.22 PM.webm](https://github.com/user-attachments/assets/acfe6334-bdda-41bd-a686-a1555975a91b)

