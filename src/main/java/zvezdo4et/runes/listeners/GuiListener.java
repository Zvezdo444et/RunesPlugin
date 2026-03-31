package zvezdo4et.runes.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import zvezdo4et.runes.Runes;
import zvezdo4et.runes.ui.RecipeGui;
import zvezdo4et.runes.ui.RecipeInventoryHolder;

import java.util.ArrayList;
import java.util.List;

public class GuiListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof RecipeInventoryHolder)) return;

        event.setCancelled(true);

        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        String title = event.getView().getTitle();
        if (!title.contains("(") || !title.contains(")")) return;

        String currentId = title.substring(title.indexOf("(") + 1, title.indexOf(")"));
        List<String> allIds = new ArrayList<>(Runes.getInstance().getRuneManager().getRecipeCache().keySet());
        int currentIndex = allIds.indexOf(currentId);

        // Логика кнопок
        if (slot == 50 && currentIndex < allIds.size() - 1) { // Вперед
            new RecipeGui(Runes.getInstance().getRuneManager()).openInventory(player, allIds.get(currentIndex + 1));
        }
        else if (slot == 48 && currentIndex > 0) { // Назад
            new RecipeGui(Runes.getInstance().getRuneManager()).openInventory(player, allIds.get(currentIndex - 1));
        }
        else if (slot == 49) { // Закрыть
            player.closeInventory();
        }
    }
}