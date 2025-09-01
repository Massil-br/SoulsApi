package com.massil.souls;

import java.util.Random;

import org.bukkit.plugin.java.JavaPlugin;

import com.massil.souls.commands.CommandAddSouls;
import com.massil.souls.commands.CommandPaySouls;
import com.massil.souls.commands.CommandRemoveSouls;
import com.massil.souls.commands.CommandSetSouls;
import com.massil.souls.commands.CommandSouls;
import com.massil.souls.events.MobKillListener;
import com.massil.souls.events.PlayerListener;
import com.massil.souls.managers.SoulsManager;

public class SoulsApi extends JavaPlugin{

    private SoulsManager soulsManager;
    private Random random;

    @Override
    public void onEnable(){
        soulsManager = new SoulsManager();
        random = new Random();
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getServer().getPluginManager().registerEvents(new MobKillListener(this),this);
        this.getServer().getCommandMap().register("souls", new CommandSouls("souls", this));
        this.getServer().getCommandMap().register("souls", new CommandSetSouls("setsouls", this));
        this.getServer().getCommandMap().register("souls", new CommandAddSouls("addsouls", this));
        this.getServer().getCommandMap().register("souls", new CommandRemoveSouls("removesouls", this));
        this.getServer().getCommandMap().register("souls", new CommandPaySouls("paysouls", this));
        


    }

    @Override
    public void onDisable(){

    }


    public SoulsManager getSoulsManager(){
        return soulsManager;
    }

    public Random getRandom(){
        return random;
    }


    public int getRandomSouls(){
        int souls = random.nextInt(100);
        if (souls <= 60){
            return 1;
        }else if (souls <= 70){
            return 2;
        }else if (souls <= 80){
            return 3;
        }else if (souls <= 90){
            return 5;
        }else if (souls <= 95){
            return 10;
        }else if (souls <= 99){
            return 20;
        }else{
            return 1;
        }


    }
}