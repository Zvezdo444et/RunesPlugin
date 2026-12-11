package zvezdo4et.runes.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import zvezdo4et.runes.Runes;

public class RuneListener implements Listener {

    private static final NamespacedKey RUNE_KEY = new NamespacedKey(Runes.getInstance(), "rune_id");

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        if (meta.getPersistentDataContainer().has(RUNE_KEY)) {
            event.setCancelled(true);
        }
    }
}
