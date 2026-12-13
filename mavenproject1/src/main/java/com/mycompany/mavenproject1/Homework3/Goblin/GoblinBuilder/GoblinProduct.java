/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.BehaviourNodeBase;
import com.mycompany.mavenproject1.Homework3.Goblin.IGetName;
import com.mycompany.mavenproject1.Utils.Utilities;

/**
 *
 * @author lexme
 */
public class GoblinProduct {

    private int hp = 3;
    private IGetName name;
    private String[] loot = new String[0];
    private BehaviourNodeBase behaviourNodes;

    public GoblinProduct(GoblinProduct origin) {
        this.hp = origin.hp;
        this.name = origin.name;
        this.loot = origin.loot;
        this.behaviourNodes = origin.behaviourNodes;
    }

    public GoblinProduct() {

    }

    public int getHp() {
        return this.hp;
    }

    public IGetName getName() {
        return this.name;
    }

    public String[] getLoot() {
        return this.loot;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setName(IGetName name) {
        this.name = name;
    }

    public void setLoot(String[] loot) {
        this.loot = loot;
    }

    public GoblinProduct copy() {
        return new GoblinProduct(this);
    }

    public void setBehaviour(BehaviourNodeBase behaviourNodes) {
       
        this.behaviourNodes = behaviourNodes;
    }

    public BehaviourNodeBase getBehavoiurChain() {
        return this.behaviourNodes;
    }

}
