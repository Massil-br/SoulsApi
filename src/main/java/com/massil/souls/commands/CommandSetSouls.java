package com.massil.souls.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.entity.Player;

import com.massil.souls.SoulsApi;

public class CommandSetSouls  extends BukkitCommand{
     private final SoulsApi main;

    public CommandSetSouls(String name, SoulsApi main){
        super(name);
        this.main = main;
        setPermission("SoulsApi.admin");
    }

    @Override
    public boolean execute(CommandSender sender, String CommandLabel, String[] args){
        if(!sender.hasPermission(getPermission())){
            sender.sendMessage("Vous n'avez pas la permission d'utiliser cette commande !");
            return true;
        }
        
        if (args.length == 0){
            sender.sendMessage("Vous devez specifier le montant a ajouter ! ");
            return true;
        }

        if(sender instanceof Player player && args.length == 1){
           if(isNumeric(args[0])){
            int amount = Integer.parseInt(args[0]);
            main.getSoulsManager().setSouls(player, amount);
            sender.sendMessage("Votre nombre de souls a ete fixe a : " + amount);  
            return true;
           }
        }
        if(args.length == 2){
            Player player = Bukkit.getPlayer(args[0]);
            if (player == null){
                sender.sendMessage("Le joueur " + args[0] + " n'est pas en ligne !");
                return true;
            }
            if(!isNumeric(args[1])){
                sender.sendMessage("Vous n'avez pas saisi un montant correct !");
                return true;
            }
            int amount = Integer.parseInt(args[1]);
            main.getSoulsManager().setSouls(player, amount);
            sender.sendMessage("Les souls de " + args[0] + " ont ete fixe a : " + amount);
            return true;
        }
        sender.sendMessage("Vous avez mis trop d'arguments sur la commande"); 
        return true;
    }



    private static boolean isNumeric(String str){
        if (str == null)return false;
        try{
            Integer.parseInt(str);
            return true;
        }catch(NumberFormatException e){
            return false;
        }
    }
}
