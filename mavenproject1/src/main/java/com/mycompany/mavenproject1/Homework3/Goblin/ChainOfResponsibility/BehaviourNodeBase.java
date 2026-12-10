/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

import java.util.Objects;
import java.util.function.Predicate;

/**
 *
 * @author lexme
 */
public abstract class BehaviourNodeBase {

    private BehaviourNodeBase nextNode;
    private boolean hasNextNode;
    private final Runnable handler;

    public BehaviourNodeBase(Runnable handler) {
        this.handler = Objects.requireNonNull(handler, "Пустое действие недопустимо!");
    }

    public void execute(BehaviourParams behavoiurParams) {
        if (conditionsMet(behavoiurParams)) {
            handler.run();
            return;
        }

        if (hasNextNode) {
            nextNode.execute(behavoiurParams);
        }
    }

    protected abstract boolean conditionsMet(BehaviourParams behavoiurParams);

    public BehaviourNodeBase then(BehaviourNodeBase nextNode) {
        this.nextNode = nextNode;
        this.hasNextNode = nextNode != null;
        return nextNode;
    }
}
