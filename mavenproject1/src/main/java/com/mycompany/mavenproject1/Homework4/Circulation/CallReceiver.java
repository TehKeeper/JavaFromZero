/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Circulation;

/**
 *
 * @author lexme
 */
public class CallReceiver extends WaiterExecutorBase {

    public CallReceiver(Waiter waiter, int i) {
        super(waiter, i);
    }

    @Override
    protected void performAction(Waiter waiter, int number) {
        waiter.receiveCall(number);
    }
    
}
