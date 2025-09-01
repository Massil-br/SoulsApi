package com.massil.souls.managers;

import java.util.HashMap;
import java.util.UUID;

import org.bukkit.entity.Player;

import com.massil.souls.models.Souls;

import net.md_5.bungee.api.ChatColor;


public class SoulsManager {
    private HashMap<UUID, Souls> playerSouls = new HashMap<>();

    public void createAccount(Player player){
        final UUID uuid  = player.getUniqueId();
        if (!hasAccount(player)){
            getPlayerSouls().put(uuid, new Souls(0));
            player.sendMessage(ChatColor.DARK_PURPLE + "[SoulsApi]" + ChatColor.RED + "Compte Souls api créé. Bienvenue !");
        }
    }

    public int getSouls(Player player){
        if(!hasAccount(player)){
            return 0;
        }

        return getPlayerSouls().get(player.getUniqueId()).getSouls();
    }

    public void setSouls(Player player, int amount){
        if (!hasAccount(player)){
            return;
        }
        getPlayerSouls().get(player.getUniqueId()).setSouls(amount);
        
    }

    public void addSouls(Player player , int amount){
        if (!hasAccount(player)){
            return;
        }
        getPlayerSouls().get(player.getUniqueId()).addSouls(amount);   
    }

    public void removeSouls(Player player, int amount){
        if(!hasAccount(player)){
            return;
        }
        getPlayerSouls().get(player.getUniqueId()).removeSouls(amount);
    }

    public String paySouls(Player player, Player target, int amount){
        if(!hasAccount(player) || !hasAccount(target)){
            return "Vous ou votre cible n'a pas de compte souls!";
        }
        if(getSouls(player) < amount){
            return "Vous n'avez pas assez de souls pour transferer ce montant ! " + getSouls(player) + " Souls";
        }
        removeSouls(player, amount);
        addSouls(target, amount);
        return "ok";
    }

    public boolean hasAccount(Player player){
        final UUID uuid = player.getUniqueId();
        return getPlayerSouls().containsKey(uuid);
    }

    public HashMap<UUID, Souls> getPlayerSouls(){
        return playerSouls;
    }
}
