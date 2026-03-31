package zvezdo4et.runes.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import zvezdo4et.runes.managers.DatabaseManager;
import zvezdo4et.runes.managers.ScoreboardManager;

public class JoinListener implements Listener {
    private final ScoreboardManager sbManager;
    private final DatabaseManager dbManager;

    public JoinListener(ScoreboardManager sb, DatabaseManager db) {
        this.sbManager = sb;
        this.dbManager = db;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        dbManager.isEnabled(player.getName()).thenAccept(enabled -> {
            if (enabled) {
                org.bukkit.Bukkit.getScheduler().runTask(zvezdo4et.runes.Runes.getInstance(), () -> {
                    sbManager.createBoard(player);
                });
            }
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        sbManager.removeBoard(event.getPlayer());
    }
}
