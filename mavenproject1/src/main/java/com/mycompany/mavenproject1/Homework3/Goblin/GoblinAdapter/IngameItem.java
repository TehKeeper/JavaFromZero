/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinAdapter;

/**
 *
 * @author lexme
 */
public class IngameItem implements ILootable {
    private int amount;
    private String name;
    
    
    
    
    @Override
    public int getAmount(){
        return amount;
    }

    @Override
    public String getName() {
        return name;
    }

    public IngameItem(int amount, String name) {
        this.amount = amount;
        this.name = name;
    }
}
