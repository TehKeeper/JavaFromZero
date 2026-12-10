/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.BehaviourNodeBase;
import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.BehaviourParams;
import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.SimpleBehaviourNode;

/**
 *
 * @author lexme
 */
public class GoblinUnit {

    private Integer hp = 3;
    private String[] loot;
    private BehaviourNodeBase behaviourChain;

    public GoblinUnit() {
        behaviourChain = new SimpleBehaviourNode(2, () -> {
            message("Полное здоровье");
        });
        
        behaviourChain.then(new SimpleBehaviourNode(1, () -> {
                    message("Пара синяков");
                }))
                .then(new SimpleBehaviourNode(0, () -> {
                    message("Ощутимо побит");
                }))
                .then(new SimpleBehaviourNode(-1, () -> {
                    message("ПОМЕР");
                }));

        behaviourChain.execute(new BehaviourParams(hp, false));
    }

    public void damage() {
        if (hp > 0) {
            hp--;
        }
        behaviourChain.execute(new BehaviourParams(hp, false));
    }

    private void message(String messageText) {
        System.out.println(messageText);
    }

}
