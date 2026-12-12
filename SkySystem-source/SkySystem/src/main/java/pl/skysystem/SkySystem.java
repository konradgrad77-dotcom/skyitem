package pl.skysystem;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class SkySystem extends JavaPlugin {
    private Menus menus;

    @Override public void onEnable() {
        saveDefaultConfig();
        menus = new Menus(this);
        getServer().getPluginManager().registerEvents(menus, this);
        getLogger().info("SkySystem uruchomiony.");
    }

    @Override public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String name = command.getName().toLowerCase();
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Ta komenda jest tylko dla gracza.");
            return true;
        }
        switch (name) {
            case "apanel" -> {
                if (!player.hasPermission("skysystem.admin")) {
                    player.sendMessage(color("&cNie masz uprawnien."));
                    return true;
                }
                menus.openAdmin(player);
            }
            case "kostium" -> menus.openCostumes(player);
            case "akostium" -> {
                if (!player.hasPermission("skysystem.admin")) player.sendMessage(color("&cNie masz uprawnien."));
                else menus.openCostumeAdmin(player);
            }
            case "szaman" -> menus.openShaman(player);
            default -> { return false; }
        }
        return true;
    }

    static String color(String text) { return ChatColor.translateAlternateColorCodes('&', text); }

    static ItemStack item(Material material, String name, List<String> lore) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(color(name));
        meta.setLore(lore.stream().map(SkySystem::color).toList());
        stack.setItemMeta(meta);
        return stack;
    }
}
