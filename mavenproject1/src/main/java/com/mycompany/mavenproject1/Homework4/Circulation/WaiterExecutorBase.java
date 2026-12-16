/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Circulation;

/**
 *
 * @author lexme
 */
public abstract class WaiterExecutorBase implements Runnable {

    public final Waiter waiter;
    private final int number;

    public WaiterExecutorBase(Waiter waiter, int i) {
        this.waiter = waiter;
        number = i;
        new Thread(this, "Circulation "+i).start();
        System.out.println("Thread ["+i+"] started");
    }
    
    @Override
    public void run() {
       while(true){
           performAction(waiter,number);
       }
    }

    protected abstract void performAction(Waiter waiter, int number);
    
}
