package com.loreremover;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public final class LoreRemover extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getLogger().info("LoreRemover has been enabled!");
        Bukkit.getPluginManager().registerEvents(this, this);
        getCommand("removelore").setExecutor(this);
    }

    @Override
    public void onDisable() {
        getLogger().info("LoreRemover has been disabled!");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        getLogger().info("Player " + player.getName() + " joined. Checking inventory for lore...");
        removeLoreFromPlayerInventory(player);
        player.sendMessage("§aYour inventory has been checked for lore and removed if found.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("removelore")) {
            if (!sender.hasPermission("loreremover.use")) {
                sender.sendMessage("§cYou do not have permission to use this command.");
                return true;
            }

            sender.sendMessage("§aAttempting to remove lore from all online players' inventories...");

            for (Player player : Bukkit.getOnlinePlayers()) {
                removeLoreFromPlayerInventory(player);
            }
            sender.sendMessage("§aLore removal process completed for all online players.");
            return true;
        }
        return false;
    }

    private void removeLoreFromPlayerInventory(Player player) {
        for (ItemStack item : player.getInventory().getContents()) {
            if (item != null && item.hasItemMeta()) {
                ItemMeta meta = item.getItemMeta();
                if (meta.hasLore()) {
                    meta.setLore(new ArrayList<>());
                    item.setItemMeta(meta);
                }
            }
        }
        player.updateInventory();
    }
}