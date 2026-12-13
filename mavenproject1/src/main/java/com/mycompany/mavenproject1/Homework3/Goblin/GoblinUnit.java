/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy.*;

/**
 *
 * @author lexme
 */
public class GoblinUnit {

    private Integer hp = 3;
    private String[] loot;
    private final BehaviourNodeBase behaviourChain;

    private IEnemyBehaviour enemyBehaviour = new EnemyRoamBehaviour();

    private String name = "Гоблин";
    private final float hpMax;

    private boolean hasBehaviour;

    public GoblinUnit(GoblinProduct builder) {
        this.name = builder.getName();
        this.hp = builder.getHp();
        hpMax = hp;
        this.loot = builder.getLoot();
        behaviourChain = builder.getBehavoiurChain();
     
        hasBehaviour = behaviourChain != null;
        
        System.out.println("Behaviour chain: "+behaviourChain+", has Chain: "+hasBehaviour);

        updateBehaviour();
    }

    public void damage() {
        if (hp > 0) {
            hp--;
        }
        updateBehaviour();
    }

    public Integer getHp() {
        return hp;
    }

    private float getHpTemp() {
        return hp / hpMax;
    }

    private void updateBehaviour() {
        if (hasBehaviour) {
            enemyBehaviour = behaviourChain
                    .execute(new BehaviourParams(hp, getHpTemp()))
                    .orElse(enemyBehaviour);
        }
        else
            System.err.println("Goblin has no behaviour!");

        enemyBehaviour.PerformAction(name);
    }

}
