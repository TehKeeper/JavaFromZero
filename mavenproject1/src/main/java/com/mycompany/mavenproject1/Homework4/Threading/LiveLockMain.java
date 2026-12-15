/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Threading;

/**
 *
 * @author lexme
 */
public class LiveLockMain {

    private LiveLockExec execA;
    private LiveLockExec execB;

    private LiveLockResource commonResource = new LiveLockResource();

    public LiveLockMain() {

        execA = new LiveLockExec("1", commonResource);
        execB = new LiveLockExec("2", commonResource);

        execA.setOtherOwner(execB.getOwner());
        execB.setOtherOwner(execA.getOwner());

        commonResource.setOwner(execA.getOwner());

        System.out.println("Workers are ready");

        execA.start();
        execB.start();
    }

}
