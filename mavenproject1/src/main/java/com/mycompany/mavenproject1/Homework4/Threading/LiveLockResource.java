/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Threading;

/**
 *
 * @author lexme
 */
public class LiveLockResource {
    private LiveLockOwner owner;

    public LiveLockResource() {

    }

    public synchronized LiveLockOwner getOwner() {
        return owner;
    }
    
    public synchronized void setOwner(LiveLockOwner owner){
        this.owner = owner;
    }
    
    public synchronized void use(String message){
        System.out.println("Resource used by: "+message);
    }
    
    
}
