package com.round.notrample.listeners;


import org.bukkit.Material;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.entity.EntityListener;

public class EntityInteractListener extends EntityListener {

    public EntityInteractListener() {}

    public void onEntityInteract(EntityInteractEvent event) {
        if(event.getBlock().getType() == Material.SOIL) event.setCancelled(true);
    }
}
