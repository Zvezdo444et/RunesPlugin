package zvezdo4et.runes.managers;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Язык интерфейса из конфига: ключ {@code language} в config.yml,
 * строки в {@code lang/<язык>.yml} (en — запасной вариант).
 * Значения могут содержать &-коды цветов и плейсхолдеры вида {@code {id}}.
 */
public final class LanguageManager {
    private static JavaPlugin plugin;
    private static FileConfiguration messages;

    private LanguageManager() {
    }

    public static void init(JavaPlugin plugin) {
        LanguageManager.plugin = plugin;
        String lang = plugin.getConfig().getString("language", "ru");
        String fileName = "lang/" + lang + ".yml";
        File file = new File(plugin.getDataFolder(), fileName);
        if (!file.exists()) {
            try {
                plugin.saveResource(fileName, false);
            } catch (IllegalArgumentException ex) {
                plugin.getLogger().warning("Language file not found: " + fileName + ", falling back to en");
            }
        }
        File enFile = new File(plugin.getDataFolder(), "lang/en.yml");
        messages = YamlConfiguration.loadConfiguration(file.exists() ? file : enFile);
        FileConfiguration bundledEn = loadBundled("en");
        if (bundledEn != null) {
            messages.setDefaults(bundledEn);
        }
    }

    private static FileConfiguration loadBundled(String lang) {
        if (plugin == null) return null;
        try (InputStream in = plugin.getResource("lang/" + lang + ".yml")) {
            if (in == null) return null;
            return YamlConfiguration.loadConfiguration(new InputStreamReader(in, StandardCharsets.UTF_8));
        } catch (IOException e) {
            return null;
        }
    }

    public static String get(String key) {
        return get(key, (String) null);
    }

    public static String get(String key, String fallback) {
        if (messages != null) {
            String value = messages.getString(key);
            if (value != null) return ChatColor.translateAlternateColorCodes('&', value);
        }
        return fallback != null ? ChatColor.translateAlternateColorCodes('&', fallback) : key;
    }

    public static String get(String key, String... replacements) {
        String text = get(key, (String) null);
        if (replacements != null) {
            for (int i = 0; i + 1 < replacements.length; i += 2) {
                text = text.replace("{" + replacements[i] + "}", replacements[i + 1]);
            }
        }
        return text;
    }
}
