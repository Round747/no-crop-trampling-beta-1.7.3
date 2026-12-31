package com.round.notrample;

import com.round.notrample.listeners.EntityInteractListener;
import com.round.notrample.listeners.PlayerInteractListener;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.plugin.java.JavaPlugin;

public class NoCropTrampling extends JavaPlugin {

    public NoCropTrampling() {}

    public void onEnable() {
        Bukkit.getLogger().info("NoCropTrampling plugin enabled.");
        this.getServer().getPluginManager().registerEvent(Event.Type.PLAYER_INTERACT, new PlayerInteractListener(), Event.Priority.Normal, this);
        this.getServer().getPluginManager().registerEvent(Event.Type.ENTITY_INTERACT, new EntityInteractListener(), Event.Priority.Normal, this);
    }

    public void onDisable() {
        Bukkit.getLogger().info("NoCropTrampling plugin disabled.");
    }
}
