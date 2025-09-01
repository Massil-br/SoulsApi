package com.massil.souls.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDeathEvent;

import com.massil.souls.SoulsApi;

import net.md_5.bungee.api.ChatColor;

public class MobKillListener implements org.bukkit.event.Listener {
    private SoulsApi main;

    public MobKillListener(SoulsApi main){
        this.main = main;
    }

    @EventHandler
    public void onMobKill(EntityDeathEvent event){
        if(event.getEntity().getKiller() != null){
            Player player = event.getEntity().getKiller();
            int dropSoul = main.getRandom().nextInt(100);
            if (dropSoul <2){
                int souls = main.getRandomSouls();
                main.getSoulsManager().addSouls(player, souls);
                player.sendMessage("You recieved : " + ChatColor.DARK_PURPLE  + souls + " Souls" );
            }
        }
    }
    
}
