package pl.skysystem;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

import java.util.List;

public final class Menus implements Listener {
    private final SkySystem plugin;
    private static final String ADMIN = SkySystem.color("&8SkySystem &7| &dPanel");
    private static final String COSTUMES = SkySystem.color("&8SkySystem &7| &dKostiumy");
    private static final String EVENTS = SkySystem.color("&8SkySystem &7| &cItemy eventowe");
    private static final String SETS = SkySystem.color("&8SkySystem &7| &bSety");
    private static final String SHAMAN = SkySystem.color("&8SkySystem &7| &5Szaman");
    private static final String COSTUME_ADMIN = SkySystem.color("&8SkySystem &7| &dZarzadzanie kostiumami");

    Menus(SkySystem plugin) { this.plugin = plugin; }

    public void openAdmin(Player p) {
        Inventory inv = Bukkit.createInventory(null, 45, ADMIN);
        fill(inv);
        inv.setItem(20, SkySystem.item(Material.LEATHER_CHESTPLATE, "&dKostiumy", List.of("&7Szafa i administracja kostiumami")));
        inv.setItem(22, SkySystem.item(Material.NETHER_STAR, "&cItemy eventowe", List.of("&7Lista kategorii itemow eventowych")));
        inv.setItem(24, SkySystem.item(Material.DIAMOND_CHESTPLATE, "&bSety", List.of("&7Przeglad setow i poziomow")));
        inv.setItem(31, SkySystem.item(Material.AMETHYST_SHARD, "&5Szaman", List.of("&7Kamienie i perki szamana")));
        p.openInventory(inv);
    }

    public void openCostumes(Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, COSTUMES);
        fill(inv);
        inv.setItem(13, SkySystem.item(Material.LEATHER_CHESTPLATE, "&dKostiumy", List.of("&7To jest bazowy ekran garderoby.", "&eKolejny etap: zapis posiadanych kostiumow.")));
        p.openInventory(inv);
    }

    public void openCostumeAdmin(Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, COSTUME_ADMIN);
        fill(inv);
        inv.setItem(11, SkySystem.item(Material.LIME_DYE, "&aUtworz kostium", List.of("&7Kreator zostanie dodany w kolejnej wersji.")));
        inv.setItem(13, SkySystem.item(Material.BOOK, "&eLista kostiumow", List.of("&7Konfiguracja: plugins/SkySystem/config.yml")));
        inv.setItem(15, SkySystem.item(Material.BARRIER, "&cUsun kostium", List.of("&7Usuwanie przez GUI bedzie rozbudowane.")));
        p.openInventory(inv);
    }

    public void openEvents(Player p) {
        Inventory inv = Bukkit.createInventory(null, 54, EVENTS);
        fill(inv);
        Material[] icons = {Material.ICE, Material.SAND, Material.LANTERN, Material.SLIME_BLOCK,
                Material.COCOA_BEANS, Material.DIAMOND, Material.SNOWBALL, Material.BELL, Material.TNT};
        String[] names = {"Lod", "Zamek z piasku", "Lampion", "Pole", "Kokos",
                "Kostka wyroku", "Pilka", "Dzwonek szkolny", "Bomba"};
        for (int i=0;i<icons.length;i++) inv.setItem(10+i, SkySystem.item(icons[i], "&c"+names[i], List.of("&7Podglad kategorii z oryginalnego configu.", "&8Funkcje przedmiotow wymagaja odtworzenia.")));
        p.openInventory(inv);
    }

    public void openSets(Player p) {
        Inventory inv = Bukkit.createInventory(null, 45, SETS);
        fill(inv);
        for (int i=0;i<10;i++) inv.setItem(10+i, SkySystem.item(Material.PLAYER_HEAD, "&bSet poziomu "+(11+i), List.of("&7Poziom: "+(11+i), "&8Podglad - edytor setow do wykonania.")));
        p.openInventory(inv);
    }

    public void openShaman(Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, SHAMAN);
        fill(inv);
        inv.setItem(11, SkySystem.item(Material.AMETHYST_SHARD, "&5Smocze odlamki", List.of("&7Waluta systemu szamana.")));
        inv.setItem(13, SkySystem.item(Material.AMETHYST_CLUSTER, "&dLosuj kamien", List.of("&7Koszt: "+plugin.getConfig().getInt("szaman.koszt-kamienia",10)+" odlamkow.")));
        inv.setItem(15, SkySystem.item(Material.ENCHANTED_BOOK, "&bTwoje perki", List.of("&7Podglad perkow gracza.")));
        p.openInventory(inv);
    }

    private void fill(Inventory inv) {
        for (int i=0;i<inv.getSize();i++) inv.setItem(i, SkySystem.item(Material.GRAY_STAINED_GLASS_PANE, " ", List.of()));
    }

    @EventHandler public void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player p)) return;
        String title = e.getView().getTitle();
        if (!title.equals(ADMIN) && !title.equals(COSTUMES) && !title.equals(EVENTS) &&
                !title.equals(SETS) && !title.equals(SHAMAN) && !title.equals(COSTUME_ADMIN)) return;
        e.setCancelled(true);
        if (e.getCurrentItem()==null) return;
        if (title.equals(ADMIN)) {
            switch (e.getRawSlot()) {
                case 20 -> openCostumeAdmin(p);
                case 22 -> openEvents(p);
                case 24 -> openSets(p);
                case 31 -> openShaman(p);
            }
        }
    }
}
