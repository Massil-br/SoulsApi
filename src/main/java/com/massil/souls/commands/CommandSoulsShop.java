package com.massil.souls.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.jetbrains.annotations.NotNull;

import com.massil.souls.SoulsApi;

public class CommandSoulsShop extends BukkitCommand {
    
    final private SoulsApi main;
    public  CommandSoulsShop(String name, SoulsApi main) {
        super(name);
        this.main = main;
        setPermission("SoulsApi.shop");
    }

    public boolean execute(CommandSender sender, String commandLabel, String[] args){
        if(!sender.hasPermission(getPermission())){
            sender.sendMessage("Vous n'avez pas la permission d'utiliser cette commande !");
            return true;
        }

        if(args.length >0){
            sender.sendMessage("this command has no args, too args given");
            return true;
        }

        


        return true;
    }

    

    

}
