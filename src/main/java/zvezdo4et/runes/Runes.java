package zvezdo4et.runes;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import zvezdo4et.runes.commands.RunesCommand;
import zvezdo4et.runes.listeners.GuiListener;
import zvezdo4et.runes.listeners.JoinListener;
import zvezdo4et.runes.listeners.RuneListener;
import zvezdo4et.runes.managers.DatabaseManager;
import zvezdo4et.runes.managers.LanguageManager;
import zvezdo4et.runes.managers.RuneManager;
import zvezdo4et.runes.managers.ScoreboardManager;

public final class Runes extends JavaPlugin {
    private static Runes instance;
    private RuneManager runeManager;
    private DatabaseManager dbManager;
    private ScoreboardManager sbManager;

    @Override
    public void onEnable() {
        instance = this;

        // Папка и конфиг
        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }
        saveDefaultConfig();
        LanguageManager.init(this);

        // Инициализация менеджеров
        this.dbManager = new DatabaseManager();
        this.dbManager.connect();

        this.sbManager = new ScoreboardManager();
        this.runeManager = new RuneManager(this);
        this.runeManager.loadRunes();

        // Регистрация команды
        getCommand("runes").setExecutor(new RunesCommand(sbManager, dbManager, runeManager));

        // Регистрация событий
        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(new RuneListener(), this);
        pm.registerEvents(new JoinListener(sbManager, dbManager), this);
        pm.registerEvents(new GuiListener(), this);

        // Таймер обновления табло
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                sbManager.updateBoard(player);
            }
        }, 0L, 20L);


    }

    @Override
    public void onDisable() {
        if (dbManager != null) {
            dbManager.close();
        }
    }

    public static Runes getInstance() {
        return instance;
    }

    public RuneManager getRuneManager() {
        return this.runeManager;
    }

}
