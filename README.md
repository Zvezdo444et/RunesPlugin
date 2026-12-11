# ✨ Runes Plugin 1.20.1

🌍 **English** | [Русский](README.ru.md)

[![Paper](https://img.shields.io/badge/Paper-1.20.1-blue)](https://papermc.io)
[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Build-Maven-red)](https://maven.apache.org/)

A plugin for Minecraft servers (Paper, JDK 17) that introduces a system of magical runes (cores). These cores provide permanent bonuses to player stats when held in the off-hand and have a unique crafting system via a special "Elemental Block."

---

## 🚀 Features

- **Custom attributes:** runes use the Minecraft attribute system (speed, damage, armor, health).
- **Dynamic UI:** built-in GUI for viewing recipes for all available runes.
- **Persistent data:** runes are protected from accidental installation as blocks and are correctly identified by the plugin.
- **Database support:** SQLite storage for the player scoreboard settings.
- **Flexible configuration:** full customization of textures (Base64), names, recipes, and effect strengths for each rune.
- **Languages:** interface texts in English or Russian — switch with `language: en|ru` in `config.yml` (files in `lang/`).

---

## 📜 Rune list (basic set)

All runes are created using an Elemental Block — the basic crafting component for every rune.

| Rune | Effect |
| :--- | :--- |
| 💎 Elemental Block | Base crafting component for all runes |
| 🔮 Speed Core | Increases player movement speed |
| 🔮 Damage Core | Increases melee attack power |
| 🔮 Armor Core | Provides additional protection from incoming damage |
| 🔮 Life Core | Increases maximum health |

> You can add your own runes by adding them to `config.yml`.

---

## 🎮 Commands

| Command | Description |
| :--- | :--- |
| `/runes` | Opens an interactive menu with crafting recipes. |
| `/runes toggle` | Toggles the scoreboard on/off. |

---

## ⚙️ Installation

1. Download the compiled plugin `.jar` file.
2. Place it in the `/plugins/` folder of your server.
3. Restart the server.
4. Configure `config.yml` if you want to change recipes or bonuses.
5. Done! Use `/runes` to view recipes in the game.

## 🔨 Building from source

```bash
git clone https://github.com/Zvezdo444et/RunesPlugin.git
cd Runes
mvn package
```

The finished plugin jar will be in the `target/` folder.
