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

    public GoblinUnit(GoblinProduct builder) {
        this.name = builder.getName();
        this.hp = builder.getHp();
        hpMax = hp;
        this.loot = builder.getLoot();
        
        behaviourChain = new FloatingHealthNode(0.9f, () -> {
            message(name + " полностью здоровье");
            enemyBehaviour = new EnemyRoamBehaviour();
        });

        behaviourChain.then(new FloatingHealthNode(0.2f, () -> {
            message(name + " с парой синяков");
            enemyBehaviour = new EnemyAttackBehaviour();
        }))
                .then(new SimpleBehaviourNode(0, () -> {
                    message(name + " ощутимо побит");
                    enemyBehaviour = new EnemyEscapeBehaviour();
                }))
                .then(new SimpleBehaviourNode(-1, () -> {
                    message(name + " ПОМЕР");
                    enemyBehaviour = new EnemyDeadBehaviour();
                }));

        behaviourChain.execute(new BehaviourParams(hp, getHpTemp()));
        enemyBehaviour.PerformAction(name);
    }

    public void damage() {
        if (hp > 0) {
            hp--;
        }
        behaviourChain.execute(new BehaviourParams(hp, getHpTemp()));
        enemyBehaviour.PerformAction(name);
    }

    private void message(String messageText) {
        System.out.println(messageText);
    }

    public Integer getHp() {
        return hp;
    }

    private float getHpTemp() {
        return hp/hpMax;
    }
    
}
