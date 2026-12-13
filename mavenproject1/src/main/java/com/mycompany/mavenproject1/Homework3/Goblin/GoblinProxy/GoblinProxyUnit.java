/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinProxy;

import com.mycompany.mavenproject1.Homework3.Goblin.IHealthPoints;

/**
 *
 * @author lexme
 */
public class GoblinProxyUnit implements IGoblinActions {

    private final IHealthPoints healthTarget;
    private final IGoblinActions actionTarget;

    public GoblinProxyUnit(IHealthPoints healthTarget, IGoblinActions actionTarget) {
        this.healthTarget = healthTarget;
        this.actionTarget = actionTarget;
    }

    @Override
    public void tryPerformAct() {
        if (actionTarget == null || healthTarget == null) {
            return;
        }

        if ( healthTarget.getHp() > 0) {
            actionTarget.tryPerformAct();
        }
    }

}
