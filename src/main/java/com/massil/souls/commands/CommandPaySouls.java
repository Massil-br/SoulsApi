package com.massil.souls.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.entity.Player;

import com.massil.souls.SoulsApi;

public class CommandPaySouls extends BukkitCommand {
    private final SoulsApi main;

    public CommandPaySouls(String name, SoulsApi main){
        super(name);
        this.main = main;
        setPermission("SoulsApi.souls");
    }

    @Override
    public boolean execute(CommandSender sender, String CommandLabel, String[] args){
        if(!sender.hasPermission(getPermission())){
            sender.sendMessage("Vous n'avez pas la permission d'utiliser cette commande !");
            return true;
        }
        
        if (args.length <= 1 ){
            sender.sendMessage("Vous devez specifier la cible et le montant a ajouter ! ");
            return true;
        }

        if(!(sender instanceof Player player)){
            sender.sendMessage("Vous devez etre connecte avec un compte pour donner des souls!");
            return true;
        }

        
        if(args.length == 2){
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null){
                sender.sendMessage("Le joueur " + args[0] + " n'est pas en ligne !");
                return true;
            }
            if(!isNumeric(args[1])){
                sender.sendMessage("Vous n'avez pas saisi un montant correct !");
                return true;
            }
            int amount = Integer.parseInt(args[1]);
            String res =main.getSoulsManager().paySouls(player, target, amount);
            if (res != "ok"){
                sender.sendMessage(res);
                return true;
            }
            sender.sendMessage(amount + " Souls ajoutée sur le compte de " + target.getName());
            target.sendMessage("Vous avez recu " + amount + " Souls de " + player.getName());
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
