/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.GoblinBuilder;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinProxy.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinUnit;
import com.mycompany.mavenproject1.Utils.DLog;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author lexme
 */
public class Homework3Main {

    public static void main(String[] args) {
        var behaviourChain = new FloatingHealthNode(0.9f, new EnemyRoamBehaviour()/*, (String name) -> {message(name + " полностью здоровье");}*/);

        behaviourChain
                .then(new FloatingHealthNode(0.2f, new EnemyAttackBehaviour()))/* () -> {message(name + " с парой синяков");}*/
                .then(new SimpleBehaviourNode(0, new EnemyEscapeBehaviour()))/*, () -> {message(name + " ощутимо побит");})*/
                .then(new SimpleBehaviourNode(-1, new EnemyDeadBehaviour()));/* () -> {message(name + " ПОМЕР");})*/


        var builder = new GoblinBuilder();
        Random random = new Random();
        GoblinUnit gobbo = builder
                .reset()
                .setHp(random.nextInt(3, 8))
                .withName("Гоббо")
                .withLoot("3 медные монеты")
                .withBehaviour(behaviourChain)
                .make();

        GoblinUnit boblin = builder
                .reset()
                .setHp(random.nextInt(3, 8))
                .withName("Боблин")
                .withLoot("5 медных монет", "Щит из крышки от кастрюли")
                .withBehaviour(behaviourChain)
                .make();

        IGoblinActions[] proxies = new IGoblinActions[]{
            new GoblinProxyUnit(gobbo, gobbo),
            new GoblinProxyUnit(boblin, boblin),};

        try {
            for (int j = 0; j < 15; j++) {
             
                TimeUnit.SECONDS.sleep(1);
                DLog.log("[ХОД "+j+"]");
                for (int i = 0; i < proxies.length; i++) {
                    proxies[i].tryPerformAct();
                }
            }

            /*
            while (gobbo.getHp() > 0 && boblin.getHp() > 0) {
                TimeUnit.SECONDS.sleep(1);

                for (int i = 0; i < proxies.length; i++) {
                    proxies[i].tryPerformAct();
                }

            }
            */
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Sleep interrupted: " + e.getMessage());
        }

    }
}
