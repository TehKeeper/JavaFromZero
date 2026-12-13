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
public class FloatingHealthNode extends BehaviourNodeBase {

    private float targetValue;

    public FloatingHealthNode(float targetValue, IEnemyBehaviour behaviour, Runnable handler) {
        this.targetValue = targetValue;

        super(behaviour,  handler);
    }
    
    public FloatingHealthNode(float targetValue, IEnemyBehaviour behaviour) {
        this.targetValue = targetValue;

        super(behaviour);
    }

    @Override
    protected boolean conditionsMet(BehaviourParams behavoiurParams) {
        return behavoiurParams.getHpTemp() >= targetValue;
    }

}
