package zvezdo4et.runes.ui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import zvezdo4et.runes.managers.LanguageManager;
import zvezdo4et.runes.managers.RuneManager;

import java.util.ArrayList;
import java.util.List;

public class RecipeGui {

    private final RuneManager runeManager;

    public RecipeGui(RuneManager runeManager) {
        this.runeManager = runeManager;
    }

    public void openInventory(Player player, String currentRuneId) {
        RecipeInventoryHolder holder = new RecipeInventoryHolder();
        Inventory inv = Bukkit.createInventory(holder, 54,
                ChatColor.DARK_BLUE + LanguageManager.get("gui.title", "id", currentRuneId));
        holder.setInventory(inv);

        // Заполнение фона
        ItemStack filler = createNamedItem(Material.GRAY_STAINED_GLASS_PANE, " ");
        for (int i = 0; i < 54; i++) inv.setItem(i, filler);

        // Сетка крафта
        int[] craftGrid = {10, 11, 12, 19, 20, 21, 28, 29, 30};
        for (int slot : craftGrid) inv.setItem(slot, null);
        inv.setItem(24, null); // Слот результата

        // Логика страниц
        List<String> allIds = new ArrayList<>(runeManager.getRecipeCache().keySet());
        int currentIndex = allIds.indexOf(currentRuneId);


        // Кнопка "Назад"
        if (currentIndex > 0) {
            inv.setItem(48, createNamedItem(Material.ARROW, LanguageManager.get("gui.back")));
        } else {
            inv.setItem(48, createNamedItem(Material.GRAY_STAINED_GLASS_PANE, " "));
        }

        // Кнопка "Закрыть"
        inv.setItem(49, createNamedItem(Material.BARRIER, LanguageManager.get("gui.close")));

        // Кнопка "Вперед"
        if (currentIndex < allIds.size() - 1) {
            inv.setItem(50, createNamedItem(Material.ARROW, LanguageManager.get("gui.forward")));
        } else {
            inv.setItem(50, createNamedItem(Material.GRAY_STAINED_GLASS_PANE, " "));
        }

        // Отрисовка рецепта
        ConfigurationSection recipeSec = runeManager.getRecipeCache().get(currentRuneId);
        if (recipeSec != null) {
            inv.setItem(24, runeManager.getRuneById(currentRuneId));

            List<String> shape = recipeSec.getStringList("shape");
            ConfigurationSection ingredients = recipeSec.getConfigurationSection("ingredients");

            for (int row = 0; row < shape.size(); row++) {
                String line = shape.get(row);
                for (int col = 0; col < line.length(); col++) {
                    char symbol = line.charAt(col);
                    if (symbol == ' ') continue;

                    String matName = ingredients.getString(String.valueOf(symbol));
                    ItemStack ingredientItem;

                    if ("BASE_ITEM".equals(matName)) {
                        ingredientItem = runeManager.getElementalBlock();
                    } else {
                        Material mat = Material.matchMaterial(matName != null ? matName : "AIR");
                        ingredientItem = new ItemStack(mat != null ? mat : Material.BARRIER);
                    }

                    inv.setItem(craftGrid[row * 3 + col], ingredientItem);
                }
            }
        }

        player.openInventory(inv);
    }

    private ItemStack createNamedItem(Material mat, String name) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
            item.setItemMeta(meta);
        }
        return item;
    }
}