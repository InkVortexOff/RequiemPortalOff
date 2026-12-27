package com.requiem.portaloff.listeners;

import com.requiem.portaloff.RequiemPortalOff;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPortalEnterEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class PortalListener implements Listener {

    private final RequiemPortalOff plugin;

    public PortalListener(RequiemPortalOff plugin) {
        this.plugin = plugin;
    }

    private boolean shouldBlockNether(Location loc) {
        if (!plugin.isNetherDisabled()) return false;
        if (loc == null || loc.getWorld() == null) return false;
        return loc.getWorld().getEnvironment() == World.Environment.NETHER;
    }

    private boolean shouldBlockEnd(Location loc) {
        if (!plugin.isEndDisabled()) return false;
        if (loc == null || loc.getWorld() == null) return false;
        return loc.getWorld().getEnvironment() == World.Environment.THE_END;
    }

    private boolean shouldBlockNetherEnv(World world) {
        if (!plugin.isNetherDisabled()) return false;
        if (world == null) return false;
        return world.getEnvironment() == World.Environment.NETHER;
    }

    private boolean shouldBlockEndEnv(World world) {
        if (!plugin.isEndDisabled()) return false;
        if (world == null) return false;
        return world.getEnvironment() == World.Environment.THE_END;
    }

    private void sendBlocked(Player player, String portal) {
        player.sendMessage(plugin.msg("portal-blocked", portal));
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPortal(PlayerPortalEvent event) {
        PlayerTeleportEvent.TeleportCause cause = event.getCause();

        if (cause == PlayerTeleportEvent.TeleportCause.NETHER_PORTAL && plugin.isNetherDisabled()) {
            event.setCancelled(true);
            sendBlocked(event.getPlayer(), "nether");
        }

        if (cause == PlayerTeleportEvent.TeleportCause.END_PORTAL && plugin.isEndDisabled()) {
            event.setCancelled(true);
            sendBlocked(event.getPlayer(), "end");
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onTeleport(PlayerTeleportEvent event) {
        if (event instanceof PlayerPortalEvent) return;

        Location to = event.getTo();
        if (to == null || to.getWorld() == null) return;

        if (event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
            if (shouldBlockNether(to)) {
                event.setCancelled(true);
                sendBlocked(event.getPlayer(), "nether");
            }
            if (shouldBlockEnd(to)) {
                event.setCancelled(true);
                sendBlocked(event.getPlayer(), "end");
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onEntityPortal(EntityPortalEnterEvent event) {
        Entity entity = event.getEntity();
        Location loc = event.getLocation();
        if (loc == null || loc.getWorld() == null) return;

        if (shouldBlockNetherEnv(loc.getWorld())) {
            event.setCancelled(true);
            if (entity instanceof Player player) {
                sendBlocked(player, "nether");
            }
        }
        if (shouldBlockEndEnv(loc.getWorld())) {
            event.setCancelled(true);
            if (entity instanceof Player player) {
                sendBlocked(player, "end");
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        String msg = event.getMessage().toLowerCase();

        if (msg.contains("the_nether") || msg.contains("minecraft:the_nether")) {
            if (plugin.isNetherDisabled()) {
                event.setCancelled(true);
                sendBlocked(event.getPlayer(), "nether");
                return;
            }
        }
        if (msg.contains("the_end") || msg.contains("minecraft:the_end")) {
            if (plugin.isEndDisabled()) {
                event.setCancelled(true);
                sendBlocked(event.getPlayer(), "end");
                return;
            }
        }
    }
}
