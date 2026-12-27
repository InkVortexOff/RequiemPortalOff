package com.requiem.portaloff;

import com.requiem.portaloff.commands.RPFCommand;
import com.requiem.portaloff.listeners.PortalListener;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RequiemPortalOff extends JavaPlugin {

    private File dataFile;
    private FileConfiguration dataConfig;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getDataFolder().mkdirs();
        dataFile = new File(getDataFolder(), "data.yml");
        if (!dataFile.exists()) {
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                getLogger().log(Level.SEVERE, "Failed to create data.yml", e);
            }
        }
        dataConfig = YamlConfiguration.loadConfiguration(dataFile);

        getCommand("rpf").setExecutor(new RPFCommand(this));
        getServer().getPluginManager().registerEvents(new PortalListener(this), this);

        if (isNetherDisabled()) {
            unloadWorld(World.Environment.NETHER);
        }
        if (isEndDisabled()) {
            unloadWorld(World.Environment.THE_END);
        }

        getServer().getConsoleSender().sendMessage("§a§lRequiemPortalOff §aВключен!");
        getServer().getConsoleSender().sendMessage("§7Разработано командой §eRequiemSMP");
    }

    @Override
    public void onDisable() {
        if (dataConfig != null) {
            saveData();
        }
        getServer().getConsoleSender().sendMessage("§c§lRequiemPortalOff §cВыключен!");
    }

    public void unloadWorld(World.Environment environment) {
        World world = getWorld(environment);
        if (world != null) {
            getLogger().info("Unloading world: " + world.getName());
            Bukkit.unloadWorld(world, false);
        }
    }

    public boolean loadWorld(World.Environment environment) {
        if (getWorld(environment) != null) return true;
        String worldName = environment == World.Environment.NETHER ? "world_nether" : "world_the_end";
        World world = Bukkit.createWorld(new org.bukkit.WorldCreator(worldName).environment(environment));
        if (world != null) {
            getLogger().info("Loaded world: " + world.getName());
            return true;
        }
        return false;
    }

    public World getWorld(World.Environment environment) {
        for (World world : Bukkit.getWorlds()) {
            if (world.getEnvironment() == environment) {
                return world;
            }
        }
        return null;
    }

    public String msg(String key, String portal) {
        String status = "";
        if (key.equals("portal-status")) {
            boolean disabled = portal.equals("nether") ? isNetherDisabled() : isEndDisabled();
            status = disabled ? getConfig().getString("status.off", "&cOFF") : getConfig().getString("status.on", "&aON");
        }
        String message = getConfig().getString("messages." + key, "&cMissing message: " + key);
        message = message.replace("%portal%", capitalize(portal));
        message = message.replace("%status%", status);
        return colorize(message);
    }

    public boolean isNetherDisabled() {
        return dataConfig.getBoolean("nether", false);
    }

    public boolean isEndDisabled() {
        return dataConfig.getBoolean("end", false);
    }

    public void setNetherDisabled(boolean disabled) {
        dataConfig.set("nether", disabled);
        saveData();
    }

    public void setEndDisabled(boolean disabled) {
        dataConfig.set("end", disabled);
        saveData();
    }

    private void saveData() {
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            getLogger().log(Level.SEVERE, "Failed to save data.yml", e);
        }
    }

    public static String colorize(String text) {
        Matcher hexMatcher = Pattern.compile("(&#[0-9a-fA-F]{6})").matcher(text);
        StringBuffer hexBuffer = new StringBuffer();
        while (hexMatcher.find()) {
            String hex = hexMatcher.group().substring(2);
            StringBuilder sb = new StringBuilder("§x");
            for (char c : hex.toCharArray()) {
                sb.append("§").append(c);
            }
            hexMatcher.appendReplacement(hexBuffer, sb.toString());
        }
        hexMatcher.appendTail(hexBuffer);
        text = hexBuffer.toString();
        return text.replace("&0", "§0").replace("&1", "§1").replace("&2", "§2")
                .replace("&3", "§3").replace("&4", "§4").replace("&5", "§5")
                .replace("&6", "§6").replace("&7", "§7").replace("&8", "§8")
                .replace("&9", "§9").replace("&a", "§a").replace("&b", "§b")
                .replace("&c", "§c").replace("&d", "§d").replace("&e", "§e")
                .replace("&f", "§f").replace("&k", "§k").replace("&l", "§l")
                .replace("&m", "§m").replace("&n", "§n").replace("&o", "§o")
                .replace("&r", "§r");
    }

    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }
}
