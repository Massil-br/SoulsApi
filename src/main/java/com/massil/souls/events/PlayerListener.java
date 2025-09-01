package com.massil.souls.events;



import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;

import com.massil.souls.SoulsApi;

public class PlayerListener  implements  org.bukkit.event.Listener{
    private SoulsApi main;
    
    public PlayerListener(SoulsApi main){
        this.main = main;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e){
        final Player player = e.getPlayer();
        main.getSoulsManager().createAccount(player);
    }

}
