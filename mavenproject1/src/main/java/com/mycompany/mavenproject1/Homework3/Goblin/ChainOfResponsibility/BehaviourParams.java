/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

/**
 *
 * @author lexme
 */
public class BehaviourParams {
    private final int hp;
    private final boolean seenHero;

    public BehaviourParams(Integer hp, Boolean seenHero) {
        this.hp = hp;
        this.seenHero = seenHero;
    }

    public Integer getHp() {
        return hp;
    }

    public Boolean getSeenHero() {
        return seenHero;
    }
    
    
}
