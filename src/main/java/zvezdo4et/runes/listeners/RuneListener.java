package zvezdo4et.runes.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import zvezdo4et.runes.Runes;

public class RuneListener implements Listener {

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        if (item.getItemMeta() == null) return;

        NamespacedKey key = new NamespacedKey(Runes.getInstance(), "rune_id");
        if (item.getItemMeta().getPersistentDataContainer().has(key)) {
            event.setCancelled(true);
        }
    }
}