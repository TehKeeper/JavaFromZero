/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy;

/**
 *
 * @author lexme
 */
public class EnemyRoamBehaviour implements IEnemyBehaviour{

    @Override
    public void PerformAction(String enemyName) {
       System.out.println(enemyName + " бродит по окрестностям.");
    }

}
