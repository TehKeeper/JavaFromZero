/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.GoblinBuilder;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinUnit;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author lexme
 */
public class Homework3Main {
    public static void main(String[] args) {
        var builder = new GoblinBuilder();
        Random random = new Random();
        GoblinUnit gobbo = builder
                .reset()
                .setHp(random.nextInt(3, 8))
                .withName("Гоббо")
                .withLoot("3 медные монеты")
                .make();
        
        GoblinUnit boblin = builder
                .reset()
                .setHp(random.nextInt(3, 8))
                .withName("Боблин")
                .withLoot("5 медных монет", "Щит из крышки от кастрюли")
                .make();
        
        
        try {
            for (int i = 0; i < 5; i++) {
             
            }
            
            while(gobbo.getHp()>0 && boblin.getHp()>0){
                   TimeUnit.SECONDS.sleep(1);
                gobbo.damage();     //todo check on dead goblins and get loot
                boblin.damage();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Sleep interrupted: " + e.getMessage());
        }
        
    }
}
