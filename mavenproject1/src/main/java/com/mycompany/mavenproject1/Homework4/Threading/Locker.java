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
public class Locker{

    private final String message;

    public Locker(String message) {
        this.message = message;
    }
   

    synchronized void call(Locker l) {
        try{
            printMessage();
            Thread.sleep(1000);
        }catch(Exception e){
            DLog.logError("Thread error! "+e);
        }
        l.printMessage();
        
    }
    
    synchronized void printMessage(){
        DLog.log(message);
    }

   
}
