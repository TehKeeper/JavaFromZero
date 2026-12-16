/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4;

import com.mycompany.mavenproject1.Homework4.Circulation.*;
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

        System.out.println("Press [L] for livelock, [D] for deadlock, [C] for 1-2-1-2 circulation");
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

            if (result.toLowerCase().equals("c")) {
                System.out.println("Ping-pong circulate");
                Waiter waiter = new Waiter();

                new CallReceiver(waiter, 1);
                new CallMaker(waiter, 2);
                return;

            }
        } catch (Exception e) {
            System.err.println("Exception! " + e);
        }

        System.out.println("Program is finished. GOODBYE.");
        //runnableClassTest();
        //new DeadlockMain();    
    }

}
