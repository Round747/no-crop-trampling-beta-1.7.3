package com.round.notrample.listeners;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerListener;

public class PlayerInteractListener extends PlayerListener {

    public PlayerInteractListener() {}

    public void onPlayerInteract(PlayerInteractEvent event) {

        if(event.getAction() == Action.PHYSICAL) {
            Block block = event.getClickedBlock();
            if(block != null && block.getType() == Material.SOIL) {
                event.setCancelled(true);
            }
        }
    }

}
