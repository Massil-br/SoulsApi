package com.massil.souls.models;

public class Souls {
    private int souls;

    public Souls(int souls){
        this.souls = souls;
    }

    public int getSouls(){
        return souls;
    }

    public void setSouls(int amount){
        this.souls = amount;
    }

    public void addSouls(int amount){
        amount = getSouls() + amount;
        setSouls(amount);
    }
    public void removeSouls(int amount){
        if (getSouls() - amount < 0){
            return;
        }
        amount = getSouls() - amount;
        setSouls(amount);
    }

}
