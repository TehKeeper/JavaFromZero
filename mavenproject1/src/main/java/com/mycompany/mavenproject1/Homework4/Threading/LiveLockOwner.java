/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework4.Threading;

/**
 *
 * @author lexme
 */
public class LiveLockOwner {

    private final String message;
    private boolean busy;

    public LiveLockOwner(String message) {
        this.message = message;
        busy = false;
    }

    public synchronized boolean isBusy() {
        return busy;
    }

    public void workWith(LiveLockResource resource, LiveLockOwner otherWorker) {
        while (!isBusy()) {
            if (resource.getOwner() != this) {
                try {

                    Thread.sleep(500);
                } catch (Exception e) {
                    System.err.println("Thread error");

                }
                continue;
            }

            if (!otherWorker.isBusy()) {
                System.out.println(message);
                resource.setOwner(otherWorker);
                continue;
            }

            resource.use(message);
            busy = true;
            resource.setOwner(otherWorker);
        }
    }

    public String getMessage() {
        return message;
    }
}
