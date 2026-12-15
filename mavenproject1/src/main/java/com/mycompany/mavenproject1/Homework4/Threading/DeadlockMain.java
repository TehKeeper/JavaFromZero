/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Threading;

import com.mycompany.mavenproject1.Utils.DLog;

/**
 *
 * @author lexme
 */
public class DeadlockMain implements Runnable {
    private final Locker lockerA = new Locker("1");
    private final Locker lockerB = new Locker("2");

    public DeadlockMain() {
        Thread t = new Thread(this, "Secondary thread");
        
        t.start();
        lockerA.call(lockerB);
        DLog.log("Call B");
        
    }

    @Override
    public void run() {
        lockerB.call(lockerA);
        DLog.log("Run B");
    }
}
