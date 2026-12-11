package zvezdo4et.runes.managers;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

import java.util.HashMap;
import java.util.Map;

public class ScoreboardManager {
    private final Map<String, Scoreboard> boards = new HashMap<>();

    public void createBoard(Player player) {
        Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
        Objective obj = board.registerNewObjective("runes", Criteria.DUMMY, ChatColor.GOLD + "" + ChatColor.BOLD + LanguageManager.get("scoreboard.title"));
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);

        obj.getScore("§a" + ChatColor.WHITE + LanguageManager.get("scoreboard.player") + ChatColor.YELLOW + player.getName()).setScore(0);

        Team online = board.registerNewTeam("online");
        String entry = "§b" + ChatColor.BLACK + "" + ChatColor.WHITE;
        online.addEntry(entry);
        online.setPrefix(ChatColor.WHITE + LanguageManager.get("scoreboard.online") + ChatColor.GREEN);
        online.setSuffix(String.valueOf(Bukkit.getOnlinePlayers().size()));
        obj.getScore(entry).setScore(0);

        obj.getScore("§c§1").setScore(0);
        obj.getScore("§d" + ChatColor.WHITE + LanguageManager.get("scoreboard.hint-craft")).setScore(0);
        obj.getScore("§e" + ChatColor.GRAY + LanguageManager.get("scoreboard.hint-craft-command") + ChatColor.AQUA + "/runes").setScore(0);
        obj.getScore("§f§2").setScore(0);
        obj.getScore("§g" + ChatColor.WHITE + LanguageManager.get("scoreboard.hint-toggle")).setScore(0);
        obj.getScore("§h" + ChatColor.GRAY + LanguageManager.get("scoreboard.hint-toggle-command") + ChatColor.AQUA + "/runes toggle").setScore(0);

        player.setScoreboard(board);
        boards.put(player.getName(), board);
    }

    public void updateBoard(Player player) {
        Scoreboard b = boards.get(player.getName());
        if (b != null && b.getTeam("online") != null) {
            b.getTeam("online").setSuffix(String.valueOf(Bukkit.getOnlinePlayers().size()));
        }
    }

    public void removeBoard(Player player) {
        boards.remove(player.getName());
        player.setScoreboard(Bukkit.getScoreboardManager().getMainScoreboard());
    }

    public boolean hasBoard(Player player) {
        return boards.containsKey(player.getName());
    }
}