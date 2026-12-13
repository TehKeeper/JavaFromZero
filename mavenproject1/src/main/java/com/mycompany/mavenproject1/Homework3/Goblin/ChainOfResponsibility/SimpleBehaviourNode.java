/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy.IEnemyBehaviour;

/**
 *
 * @author lexme
 */
public class SimpleBehaviourNode extends BehaviourNodeBase {

    private int targetHp;
    
    public SimpleBehaviourNode(int targetHp, IEnemyBehaviour behaviour) {
        this.targetHp = targetHp;

        super(behaviour);
        
    }

    public SimpleBehaviourNode(int targetHp, IEnemyBehaviour behaviour, Runnable handler) {
        this.targetHp = targetHp;

        super(behaviour,  handler);
        
    }

    @Override
    protected boolean conditionsMet(BehaviourParams behavoiurParams) {
        return behavoiurParams.getHp() > targetHp;
    }

}
