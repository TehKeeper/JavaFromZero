/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.GoblinBuilder;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.GoblinNameBuilder.GoblinNameBuilder;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinDecor.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinProxy.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinUnit;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IGetName;
import com.mycompany.mavenproject1.Utils.DLog;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author lexme
 */
public class Homework3Main {

    public static final String[] titles = new String[]{"Трус","Скряга","Злыдень","Храбрец","Шустрик","Жалкий"};
    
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
                .withName(getGoblinName("Гоббо"))
                .withLoot("3 медные монеты")
                .withBehaviour(behaviourChain)
                .make();

        GoblinUnit boblin = builder
                .reset()
                .setHp(random.nextInt(3, 8))
                .withName(getGoblinName("Боблин"))
                .withLoot("5 медных монет", "Щит из крышки от кастрюли")
                .withBehaviour(behaviourChain)
                .make();

        IGoblinActions[] proxies = new IGoblinActions[]{
            new GoblinProxyUnit(gobbo, gobbo,gobbo.getLoot()),
            new GoblinProxyUnit(boblin, boblin,boblin.getLoot())};

        try {
            for (int j = 0; j < 15; j++) {

                TimeUnit.SECONDS.sleep(1);
                DLog.log("[ХОД " + j + "]");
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

    private static IGetName getGoblinName(String name) {
        //return new GoblinName("Гоббо");
        GoblinNameBuilder nameBuilder = new GoblinNameBuilder();
        nameBuilder.reset(name);
        Random random = new Random();
        int counter = random.nextInt(2, 4);
        for (int i = 0; i < counter; i++) {
            nameBuilder.addTitle(getRandomTitle(random));
        }

        return nameBuilder.make();
    }

    private static String getRandomTitle(Random random) {
        return titles[random.nextInt(0, titles.length)];
    }
}
