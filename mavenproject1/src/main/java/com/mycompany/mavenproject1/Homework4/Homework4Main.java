/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4;

import com.mycompany.mavenproject1.Homework4.Puddle.RunnableThreadClass;
import com.mycompany.mavenproject1.Homework4.Threading.*;
import com.mycompany.mavenproject1.Utils.DLog;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 *
 * @author lexme
 */
public class Homework4Main {

    public static void main(String[] args) {

        System.out.println("Press [L] for livelock, [D] for deadlock");
        BufferedReader r = new BufferedReader(
                new InputStreamReader(System.in));

        try {
            String result = r.readLine();

            if (result.toLowerCase().equals("l")) {
                System.out.println("Daring today, are we?");
                new LiveLockMain();
            }

            if (result.toLowerCase().equals("d")) {
                System.out.println("Daring today, are we?");
                new DeadlockMain();
            }
        } catch (Exception e) {
            System.err.println("Exception! " + e);
        }

        System.out.println("Program is finished. GOODBYE.");
        //runnableClassTest();
        //new DeadlockMain();    
    }

    private void runnableClassTest() {
        var t = new RunnableThreadClass();

        try {
            for (int i = 0; i < 10; i++) {
                DLog.log("Main thread output: " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            DLog.log("Main thread interrupted!");
        }

        DLog.log("Main thread finished");
    }
}
