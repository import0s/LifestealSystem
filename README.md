# LifestealSystem

**LifestealSystem** is a Minecraft plugin for Paper/Spigot 1.21 that adds the core mechanics of a Lifesteal server.
Players gain hearts by killing other players and lose hearts whenever they die. If a player runs out of hearts, they are automatically banned for a configurable amount of time.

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

**Permission:** `LifestealSystem.admin` (grants the plugin admin commands).

## Configuration

The plugin can be configured through `config.yml`.

```yaml
Prefix: "&c&l[Lifesteal] "
HeartsLimit: 30
BanDuration: 2
BanMessage: "You have been banned from the Lifesteal for running out of hearts"

DeathMessage: "&cYou died and you lost a heart"
DeathByPlayerMessage: "&cYou have been killed by &b%player% &cand you lost a heart"
KillMessage: "&aYou killed &b%player% &aand you gained a heart!"
