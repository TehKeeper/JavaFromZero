/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinUnit;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author lexme
 */
public class Homework3Main {
    public static void main(String[] args) {
        GoblinUnit goblin = new GoblinUnit();
        try {
            for (int i = 0; i < 5; i++) {
                TimeUnit.SECONDS.sleep(1);
                goblin.damage();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Sleep interrupted: " + e.getMessage());
        }
        
    }
}
