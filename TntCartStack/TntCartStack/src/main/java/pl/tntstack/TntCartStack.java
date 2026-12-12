package pl.tntstack;

import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Ustawia maksymalny rozmiar stacka TNT minecartow na 16.
 * Dziala przez komponent przedmiotu (max_stack_size), ktory jest nadawany
 * kazdemu TNT minecartowi, ktory pojawia sie w ekwipunku, skrzyni, na ziemi itp.
 */
public class TntCartStack extends JavaPlugin implements Listener {

    private static final int MAX = 16;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        for (Player p : getServer().getOnlinePlayers()) {
            fixInventory(p.getInventory());
        }
        getLogger().info("TNT minecarty stackuja sie do " + MAX);
    }

    /** Zwraca true, jesli zmieniono przedmiot. */
    private boolean fix(ItemStack item) {
        if (item == null || item.getType() != Material.TNT_MINECART) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        if (meta.hasMaxStackSize() && meta.getMaxStackSize() == MAX) return false;
        meta.setMaxStackSize(MAX);
        item.setItemMeta(meta);
        return true;
    }

    private void fixInventory(Inventory inv) {
        if (inv == null) return;
        for (int i = 0; i < inv.getSize(); i++) {
            ItemStack it = inv.getItem(i);
            if (fix(it)) inv.setItem(i, it);
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        fixInventory(e.getPlayer().getInventory());
    }

    @EventHandler
    public void onOpen(InventoryOpenEvent e) {
        fixInventory(e.getInventory());
        fixInventory(e.getPlayer().getInventory());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onClick(InventoryClickEvent e) {
        ItemStack cursor = e.getCursor();
        if (fix(cursor)) e.getView().setCursor(cursor);
        ItemStack current = e.getCurrentItem();
        if (fix(current)) e.setCurrentItem(current);
        fixInventory(e.getView().getTopInventory());
        fixInventory(e.getView().getBottomInventory());
    }

    @EventHandler
    public void onPickup(EntityPickupItemEvent e) {
        Item item = e.getItem();
        ItemStack s = item.getItemStack();
        if (fix(s)) item.setItemStack(s);
    }

    @EventHandler
    public void onItemSpawn(ItemSpawnEvent e) {
        Item item = e.getEntity();
        ItemStack s = item.getItemStack();
        if (fix(s)) item.setItemStack(s);
    }

    @EventHandler
    public void onCraft(PrepareItemCraftEvent e) {
        ItemStack r = e.getInventory().getResult();
        if (fix(r)) e.getInventory().setResult(r);
    }

    @EventHandler
    public void onHopper(InventoryMoveItemEvent e) {
        ItemStack it = e.getItem();
        if (fix(it)) e.setItem(it);
    }
}
