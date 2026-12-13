/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.GoblinNameBuilder;


import com.mycompany.mavenproject1.Homework3.Goblin.GoblinDecor.*;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IGetName;

/**
 *
 * @author lexme
 */
public class GoblinNameBuilder {
    private IGetName decor;
    
    public IGetName make(){
        return decor;
    }
    
    public GoblinNameBuilder reset(String defaultName) {
        decor = new GoblinName(defaultName);
        return this;
    }
    
    public IGetName addTitle(String newTitle){
        decor = new GoblinDecorator(newTitle, decor);
        return decor;
    }
}
