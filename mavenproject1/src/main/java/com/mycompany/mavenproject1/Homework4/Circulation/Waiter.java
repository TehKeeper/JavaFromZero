/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Circulation;

/**
 *
 * @author lexme
 */
public class Waiter {

    private boolean flagRaised = false;

    public synchronized boolean receiveCall(int i) {

        while (flagRaised) {
            try {
                wait();
                //Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Interception");
            }
        }

        try {

            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Interception");
        }

        flagRaised = true;
        //System.out.println(" Receive call, flag raised: " + flagRaised);
        System.out.print("" + i);
        notify();
        return flagRaised;
    }

    public synchronized boolean makeCall(int i) {

        while (!flagRaised) {
            try {
                wait();
                //Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Interception");
            }
        }

        try {

            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Interception");
        }

        flagRaised = false;
        System.out.print("" + i);
        //System.out.println("Make call, flag raised: " + flagRaised);
        notify();
        return flagRaised;
    }

}
