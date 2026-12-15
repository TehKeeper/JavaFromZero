/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4;

import com.mycompany.mavenproject1.Homework4.Puddle.RunnableThreadClass;
import com.mycompany.mavenproject1.Homework4.Threading.DeadlockMain;
import com.mycompany.mavenproject1.Utils.DLog;

/**
 *
 * @author lexme
 */
public class Homework4Main {

    public static void main(String[] args) {
        //runnableClassTest();
        new DeadlockMain();    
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
