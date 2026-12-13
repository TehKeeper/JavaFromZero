/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinDecor;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinUnit;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IGetName;

/**
 *
 * @author lexme
 */
public class GoblinDecorator implements IGetName {
    private final String title;
    private final IGetName unit;

    public GoblinDecorator(String title, IGetName unit) {
        this.title = title;
        this.unit = unit;
    }

    @Override
    public String getName() {
        return unit.getName()+"-"+title;
    }
    
  
}
