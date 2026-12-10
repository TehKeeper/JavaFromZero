/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

/**
 *
 * @author lexme
 */
public class FloatingHealthNode extends BehaviourNodeBase {

    private float targetValue;
    private final float maxHp;

    public FloatingHealthNode(int maxHp ,float targetValue, Runnable handler) {
        this.targetValue = targetValue;
        this.maxHp = maxHp;

        super(handler);
        
    }

    @Override
    protected boolean conditionsMet(BehaviourParams behavoiurParams) {
        return behavoiurParams.getHp()/maxHp >= targetValue;
    }

}
