package zvezdo4et.runes.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import zvezdo4et.runes.managers.DatabaseManager;
import zvezdo4et.runes.managers.LanguageManager;
import zvezdo4et.runes.managers.RuneManager;
import zvezdo4et.runes.managers.ScoreboardManager;
import zvezdo4et.runes.ui.RecipeGui;

public class RunesCommand implements CommandExecutor {
    private final ScoreboardManager sbManager;
    private final DatabaseManager dbManager;
    private final RuneManager runeManager;

    public RunesCommand(ScoreboardManager sb, DatabaseManager db, RuneManager rm) {
        this.sbManager = sb;
        this.dbManager = db;
        this.runeManager = rm;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) return true;

        if (args.length > 0 && args[0].equalsIgnoreCase("toggle")) {
            boolean currentlyEnabled = sbManager.hasBoard(player);
            boolean newState = !currentlyEnabled;

            dbManager.setEnabled(player.getName(), newState);

            if (newState) {
                sbManager.createBoard(player);
                player.sendMessage(LanguageManager.get("command.board-enabled"));
            } else {
                sbManager.removeBoard(player);
                player.sendMessage(LanguageManager.get("command.board-disabled"));
            }
            return true;
        }

        String firstRuneId = runeManager.getRecipeCache().keySet().stream().findFirst().orElse(null);

        if (firstRuneId != null) {
            RecipeGui gui = new RecipeGui(runeManager);
            gui.openInventory(player, firstRuneId);
        } else {
            player.sendMessage(LanguageManager.get("command.no-recipes"));
        }

        return true;
    }
}