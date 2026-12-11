package zvezdo4et.runes.managers;

import zvezdo4et.runes.Runes;

import java.io.File;
import java.sql.*;
import java.util.concurrent.CompletableFuture;

public class DatabaseManager {
    private Connection connection;

    public void connect() {
        try {
            File dataFolder = Runes.getInstance().getDataFolder();
            if (!dataFolder.exists()) dataFolder.mkdirs();

            connection = DriverManager.getConnection("jdbc:sqlite:" + dataFolder + "/database.db");
            try (Statement statement = connection.createStatement()) {
                statement.execute("CREATE TABLE IF NOT EXISTS scoreboard_settings (nickname TEXT PRIMARY KEY, enabled BOOLEAN)");
            }
        } catch (SQLException e) {
            Runes.getInstance().getLogger().warning("Failed to connect to database: " + e.getMessage());
        }
    }

    public CompletableFuture<Boolean> isEnabled(String name) {
        return CompletableFuture.supplyAsync(() -> {
            if (connection == null) return true;
            try (PreparedStatement ps = connection.prepareStatement("SELECT enabled FROM scoreboard_settings WHERE nickname = ?")) {
                ps.setString(1, name.toLowerCase());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) return rs.getBoolean("enabled");
            } catch (SQLException e) {
                Runes.getInstance().getLogger().warning("Failed to read scoreboard setting for " + name + ": " + e.getMessage());
            }
            return true;
        });
    }

    public void setEnabled(String name, boolean enabled) {
        if (connection == null) return;
        CompletableFuture.runAsync(() -> {
            try (PreparedStatement ps = connection.prepareStatement(
                    "INSERT OR REPLACE INTO scoreboard_settings (nickname, enabled) VALUES (?, ?)")) {
                ps.setString(1, name.toLowerCase());
                ps.setBoolean(2, enabled);
                ps.executeUpdate();
            } catch (SQLException e) {
                Runes.getInstance().getLogger().warning("Failed to save scoreboard setting for " + name + ": " + e.getMessage());
            }
        });
    }

    public void close() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            Runes.getInstance().getLogger().warning("Failed to close database connection: " + e.getMessage());
        }
    }
}