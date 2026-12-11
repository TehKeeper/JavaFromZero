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

    public FloatingHealthNode(float targetValue, Runnable handler) {
        this.targetValue = targetValue;

        super(handler);
    }

    @Override
    protected boolean conditionsMet(BehaviourParams behavoiurParams) {
        return behavoiurParams.getHpTemp() >= targetValue;
    }

}
