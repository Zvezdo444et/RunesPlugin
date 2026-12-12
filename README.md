# RunesPlugin

**English** | [Русский](README.ru.md)

![Paper](https://img.shields.io/badge/Paper-1.20.1-blue?style=flat-square)
![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Maven](https://img.shields.io/badge/Build-Maven-red?style=flat-square)

A plugin for Minecraft servers (Paper, JDK 17) with a system of magical runes (cores). A rune held in the off-hand gives permanent bonuses to the player's stats, and runes are crafted through a special "Elemental Block".

## Features

- Runes use the Minecraft attribute system (speed, damage, armor, health).
- Built-in GUI for viewing the recipes of all available runes.
- Runes are protected from accidental installation as blocks and are correctly identified by the plugin.
- SQLite storage for the player scoreboard settings.
- Textures (Base64), names, recipes and effect strengths of every rune are editable in the config.
- Interface texts in English or Russian, switched with `language: en|ru` in `config.yml` (files in `lang/`).

## Rune list (basic set)

All runes are created from an Elemental Block — the basic crafting component for every rune.

| Rune | Effect |
| :--- | :--- |
| Elemental Block | Base crafting component for all runes |
| Speed Core | Increases player movement speed |
| Damage Core | Increases melee attack power |
| Armor Core | Provides additional protection from incoming damage |
| Life Core | Increases maximum health |

You can add your own runes by adding them to `config.yml`.

## Commands

| Command | Description |
| :--- | :--- |
| `/runes` | Opens an interactive menu with crafting recipes. |
| `/runes toggle` | Toggles the scoreboard on/off. |

## Installation

1. Download the compiled plugin `.jar` file.
2. Put it in your server's `/plugins/` folder.
3. Restart the server.
4. Configure `config.yml` if you want to change recipes or bonuses.
5. Use `/runes` in the game to view recipes.

## Building from source

```bash
git clone https://github.com/Zvezdo444et/RunesPlugin.git
cd RunesPlugin
mvn package
```

The finished plugin jar will be in the `target/` folder.
