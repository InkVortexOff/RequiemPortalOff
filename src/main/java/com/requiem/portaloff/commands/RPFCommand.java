package com.requiem.portaloff.commands;

import com.requiem.portaloff.RequiemPortalOff;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public class RPFCommand implements CommandExecutor {

    private final RequiemPortalOff plugin;

    public RPFCommand(RequiemPortalOff plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(plugin.msg("player-only", ""));
            return true;
        }

        if (args.length < 2) {
            player.sendMessage(plugin.msg("usage", ""));
            return true;
        }

        String portalType = args[0].toLowerCase();
        String action = args[1].toLowerCase();

        if (!portalType.equals("end") && !portalType.equals("nether")) {
            player.sendMessage(plugin.msg("invalid-portal", portalType));
            return true;
        }

        switch (action) {
            case "on" -> {
                if (!player.hasPermission("rpf.onoff")) {
                    player.sendMessage(plugin.msg("no-permission", ""));
                    return true;
                }
                if (portalType.equals("nether")) {
                    plugin.setNetherDisabled(false);
                    plugin.loadWorld(World.Environment.NETHER);
                } else {
                    plugin.setEndDisabled(false);
                    plugin.loadWorld(World.Environment.THE_END);
                }
                player.sendMessage(plugin.msg("portal-enabled", portalType));
            }
            case "off" -> {
                if (!player.hasPermission("rpf.onoff")) {
                    player.sendMessage(plugin.msg("no-permission", ""));
                    return true;
                }
                if (portalType.equals("nether")) {
                    plugin.setNetherDisabled(true);
                    World world = plugin.getWorld(World.Environment.NETHER);
                    if (world != null) {
                        for (Player p : new ArrayList<>(world.getPlayers())) {
                            p.teleport(plugin.getServer().getWorlds().get(0).getSpawnLocation());
                        }
                    }
                    plugin.unloadWorld(World.Environment.NETHER);
                } else {
                    plugin.setEndDisabled(true);
                    World world = plugin.getWorld(World.Environment.THE_END);
                    if (world != null) {
                        for (Player p : new ArrayList<>(world.getPlayers())) {
                            p.teleport(plugin.getServer().getWorlds().get(0).getSpawnLocation());
                        }
                    }
                    plugin.unloadWorld(World.Environment.THE_END);
                }
                player.sendMessage(plugin.msg("portal-disabled", portalType));
            }
            case "status" -> {
                player.sendMessage(plugin.msg("portal-status", portalType));
            }
            default -> player.sendMessage(plugin.msg("invalid-action", ""));
        }

        return true;
    }
}
