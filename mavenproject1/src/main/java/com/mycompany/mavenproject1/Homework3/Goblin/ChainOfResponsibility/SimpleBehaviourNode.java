/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

/**
 *
 * @author lexme
 */
public class SimpleBehaviourNode extends BehaviourNodeBase {

    private int targetHp;
    private String scode;

    public SimpleBehaviourNode(int targetHp, Runnable handler) {
        this.targetHp = targetHp;

        super(handler);
        
    }

    @Override
    protected boolean conditionsMet(BehaviourParams behavoiurParams) {
        return behavoiurParams.getHp() > targetHp;
    }

}
