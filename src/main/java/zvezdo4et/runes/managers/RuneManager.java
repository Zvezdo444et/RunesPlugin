package zvezdo4et.runes.managers;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.SkullMeta;
import zvezdo4et.runes.Runes;
import zvezdo4et.runes.items.RuneItem;

import java.util.*;

public class RuneManager {
    private final Runes plugin;
    private final RuneItem runeFactory;
    private ItemStack elementalBlock;
    private final Map<String, ConfigurationSection> recipeCache = new LinkedHashMap<>();
    public RuneManager(Runes plugin) {
        this.plugin = plugin;
        this.runeFactory = new RuneItem();
    }

    public void loadRunes() {
        recipeCache.clear();

        // Загружаем "Элементный блок"
        ConfigurationSection baseSection = plugin.getConfig().getConfigurationSection("base_item");
        if (baseSection != null) {
            String id = "base_item";
            String name = baseSection.getString("name");
            String texture = baseSection.getString("texture");

            // Создаем предмет
            this.elementalBlock = runeFactory.create(id, name, texture, null, 0);
            applyTexture(this.elementalBlock, texture);

            // Кэшируем рецепт для GUI
            ConfigurationSection recipeSec = baseSection.getConfigurationSection("recipe");
            if (recipeSec != null) {
                recipeCache.put(id, recipeSec);
                registerRecipe("base_elemental_block", this.elementalBlock, recipeSec);
            }
        }

        // Загружаем все остальные руны
        ConfigurationSection runesSection = plugin.getConfig().getConfigurationSection("runes");
        if (runesSection != null) {
            for (String id : runesSection.getKeys(false)) {
                ConfigurationSection sec = runesSection.getConfigurationSection(id);
                if (sec == null) continue;

                String name = sec.getString("name");
                String texture = sec.getString("texture");
                String attrName = sec.getString("attribute");
                double amount = sec.getDouble("amount");

                Attribute attr = null;
                try {
                    attr = Attribute.valueOf(attrName.toUpperCase());
                } catch (Exception ignored) {}

                // Создаем предмет руны
                ItemStack rune = runeFactory.create(id, name, texture, attr, amount);
                applyTexture(rune, texture);

                // Кэшируем рецепт и регистрируем в Minecraft
                ConfigurationSection recipeSec = sec.getConfigurationSection("recipe");
                if (recipeSec != null) {
                    recipeCache.put(id, recipeSec);
                    registerRecipe(id, rune, recipeSec);
                }
            }
        }
    }

    private void applyTexture(ItemStack item, String base64) {
        if (item.getItemMeta() instanceof SkullMeta meta) {
            PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID());
            profile.setProperty(new ProfileProperty("textures", base64));
            meta.setPlayerProfile(profile);
            item.setItemMeta(meta);
        }
    }

    private void registerRecipe(String id, ItemStack result, ConfigurationSection recipeSection) {
        if (recipeSection == null) return;

        NamespacedKey key = new NamespacedKey(plugin, id);
        ShapedRecipe recipe = new ShapedRecipe(key, result);

        List<String> shapeList = recipeSection.getStringList("shape");
        recipe.shape(shapeList.toArray(new String[0]));

        ConfigurationSection ingredients = recipeSection.getConfigurationSection("ingredients");
        if (ingredients == null) return;

        for (String keyChar : ingredients.getKeys(false)) {
            String matName = ingredients.getString(keyChar);
            char symbol = keyChar.charAt(0);

            if (matName.equalsIgnoreCase("AIR")) {
                continue;
            }

            if (matName.equals("BASE_ITEM") && elementalBlock != null) {
                recipe.setIngredient(symbol, elementalBlock);
            } else {
                Material mat = Material.matchMaterial(matName);
                if (mat != null) {
                    recipe.setIngredient(symbol, mat);
                }
            }
        }
        Bukkit.addRecipe(recipe);
    }

    public Map<String, ConfigurationSection> getRecipeCache() {
        return recipeCache;
    }

    public ItemStack getElementalBlock() {
        return elementalBlock;
    }

    public ItemStack getRuneById(String id) {
        if (id.equals("base_item")) {
            return getElementalBlock();
        }

        ConfigurationSection sec = plugin.getConfig().getConfigurationSection("runes." + id);
        if (sec == null) return new ItemStack(Material.BARRIER);

        String name = sec.getString("name");
        String texture = sec.getString("texture");
        String attrName = sec.getString("attribute");
        double amount = sec.getDouble("amount");

        org.bukkit.attribute.Attribute attr = null;
        try {
            attr = org.bukkit.attribute.Attribute.valueOf(attrName.toUpperCase());
        } catch (Exception ignored) {}

        ItemStack rune = runeFactory.create(id, name, texture, attr, amount);

        applyTexture(rune, texture);

        return rune;
    }
}