/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Threading;

/**
 *
 * @author lexme
 */
public class LiveLockExec implements Runnable{
    
    private final LiveLockOwner owner;
    private LiveLockResource commonResource;
    private LiveLockOwner otherOwner;

    public LiveLockExec(String ownerMessage, LiveLockResource commonResource) {
        owner = new LiveLockOwner(ownerMessage);
        this.commonResource = commonResource;
    }
    
    
    public void start(){
        System.out.println("Starting thread for worker "+owner.getMessage()+", resource: "+commonResource);
        Thread t = new Thread(this, "Owner "+owner.getMessage()+" thread");
        t.start();
    }

    public void setOtherOwner(LiveLockOwner otherOwner) {
        this.otherOwner = otherOwner;
    }

    public void setCommonResource(LiveLockResource commonResource) {
        this.commonResource = commonResource;
    }

    public LiveLockOwner getOwner() {
        return owner;
    }
    
    @Override
    public void run() {
        owner.workWith(commonResource, otherOwner);
    }
    
}
