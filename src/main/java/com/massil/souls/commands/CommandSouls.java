package com.massil.souls.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.entity.Player;

import com.massil.souls.SoulsApi;

import net.md_5.bungee.api.ChatColor;

public class CommandSouls extends  BukkitCommand {
    
    private final SoulsApi main;
    public CommandSouls(String name, SoulsApi main){
        super(name);
        this.main = main;
        setPermission("SoulsApi.souls");

    }

    @Override
    public boolean execute(CommandSender sender, String commandLabel, String[] args){
        if(!sender.hasPermission(getPermission())){
            sender.sendMessage("Vous n'avez pas la permission d'utiliser cette commande !");
            return true;
        }

        if (args.length == 1){
            if(!(sender.hasPermission("SoulsApi.admin"))){
                sender.sendMessage("Vous n'avez pas le droit de voir les souls d'autres joueurs");
                return true;
            }
            Player target = Bukkit.getPlayer(args[0]);
            if(target == null){
                sender.sendMessage("Le joueur " + args[0] + " n'est pas en ligne!");
                return true;
            } 
            int souls = main.getSoulsManager().getSouls(target);
            sender.sendMessage("Le joueur "+ args[0] + " a : " + ChatColor.DARK_PURPLE + souls + " Souls");
            return true;
        }

        if(sender instanceof Player player){
            if (args.length == 0){
                int souls = main.getSoulsManager().getSouls(player);
                sender.sendMessage("You have : "+ ChatColor.LIGHT_PURPLE + souls + " Souls");
                return true;
            }
            
        }
        
        sender.sendMessage("Vous avez mis trop d'arguments pour cette commande");
        return true;
    }

}
