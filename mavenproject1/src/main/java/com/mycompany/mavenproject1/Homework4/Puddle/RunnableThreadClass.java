/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Puddle;

import com.mycompany.mavenproject1.Utils.DLog;

/**
 *
 * @author lexme
 */
public class RunnableThreadClass implements Runnable {

    private Thread t;

    public RunnableThreadClass() {
        t = new Thread(this, "Demo thread");
        t.start();
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                DLog.log("Child thread output: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            DLog.log("Child thread interrupted!");
        }

        DLog.log("Child thread finished");

    }

}
