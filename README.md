# LifestealSystem

**LifestealSystem** is a Minecraft plugin for Paper/Spigot that adds the core mechanics of a Lifesteal server.
Players gain hearts by killing other players and lose hearts whenever they die. If a player runs out of hearts, they are automatically banned for a configurable amount of time.

**Supported version: 1.21+**

## Features

- **Heart Stealing:** Killing another player grants you 1 heart, while the victim loses 1 heart.
- **Death Penalty:** Dying from any other cause also results in losing 1 heart.
- **Heart Limit:** Configure the maximum number of hearts a player can have.
- **Automatic Bans:** Players who run out of hearts are automatically banned for a configurable duration, including permanent bans.
- **Admin Commands:** Manage players' hearts directly through commands.
- **Custom Messages:** Customize the plugin's messages and prefix using `config.yml`.

## Commands

| Command | Description |
|---|---|
| `/lifesteal set <player> <value>` | Sets a player's hearts. |
| `/lifesteal add <player> <value>` | Adds hearts to a player. |
| `/lifesteal remove <player> <value>` | Removes hearts from a player. |
| `/lifesteal show <player>` | Displays a player's current hearts. |
| `/lifesteal reload` | Reloads the plugin configuration. |
| `/lifesteal help` | Displays the available commands. |

**Permission:** `LifestealSystem.admin` (grants access to plugin admin commands).

## Configuration

The plugin can be configured through `config.yml`.

```yaml
Prefix: "&c&l[Lifesteal] "
HeartsLimit: 30
BanDuration: 2 # The duration is in hours. Type "Forever" to make it permanent
BanMessage: "You have been banned from the Lifesteal for running out of hearts"

DeathMessage: "&cYou died and you lost a heart"
DeathByPlayerMessage: "&cYou have been killed by &b%player% &cand you lost a heart"
KillMessage: "&aYou killed &b%player% &aand you gained a heart!"
```

## Download

You can download the latest version of LifestealSystem from the GitHub Releases page. But you can also download it on [Spigot](https://www.spigotmc.org/resources/lifestealsystem.141809/)!

1. Open the [Releases page](https://github.com/import0s/LifestealSystem/releases).
2. Select the latest release.
3. Download the .jar file from the Assets section.

Once downloaded, install it on your Server

1. Place it inside your Minecraft server's plugins folder.
2. Restart your server.
3. Edit plugins/LifestealSystem/config.yml to customize the plugin settings.

## Bugs

If you encounter any bugs please **[open an Issue](https://github.com/import0s/LifestealSystem/issues)**
