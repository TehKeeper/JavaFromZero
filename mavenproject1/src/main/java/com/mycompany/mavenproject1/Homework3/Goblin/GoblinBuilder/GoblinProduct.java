/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder;

/**
 *
 * @author lexme
 */
public class GoblinProduct {
    private int hp = 3;
    private String name = "Гоблин";
    private String[] loot = new String[0];

    public GoblinProduct(GoblinProduct origin) {
        this.hp = origin.hp;
        this.name = origin.name;
        this.loot = origin.loot;
    }
    
    public GoblinProduct() {
        
    }
    

    public int getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }

    public String[] getLoot() {
        return loot;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLoot(String[] loot) {
        this.loot = loot;
    }
    
    public GoblinProduct copy(){
        return new GoblinProduct(this);
    }
    
    
}
