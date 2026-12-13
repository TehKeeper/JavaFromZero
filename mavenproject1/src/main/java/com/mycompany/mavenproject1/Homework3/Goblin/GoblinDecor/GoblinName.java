/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinDecor;

import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IGetName;

/**
 *
 * @author lexme
 */
public class GoblinName implements IGetName {
    private final String baseName;

    public GoblinName(String baseName) {
        this.baseName = baseName;
    }
    
    
    @Override
    public String getName() {
        return baseName;
    }
    
    
    
}
