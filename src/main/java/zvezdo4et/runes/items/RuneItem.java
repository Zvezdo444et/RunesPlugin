package zvezdo4et.runes.items;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import zvezdo4et.runes.Runes;

import java.util.UUID;

public class RuneItem {
    public ItemStack create(String id, String name, String base64, Attribute attribute, double amount) {
        ItemStack item = new ItemStack(Material.PLAYER_HEAD);
        ItemMeta meta = item.getItemMeta();

        if (meta instanceof SkullMeta skullMeta) {
            skullMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));

            if (attribute != null) {
                AttributeModifier modifier = new AttributeModifier(
                        UUID.randomUUID(),
                        "rune_modifier",
                        amount,
                        AttributeModifier.Operation.ADD_NUMBER,
                        EquipmentSlot.OFF_HAND
                );
                skullMeta.addAttributeModifier(attribute, modifier);
            }

            skullMeta.getPersistentDataContainer().set(
                    new NamespacedKey(Runes.getInstance(), "rune_id"),
                    PersistentDataType.STRING,
                    id
            );

            item.setItemMeta(skullMeta);
        }
        return item;
    }
}
