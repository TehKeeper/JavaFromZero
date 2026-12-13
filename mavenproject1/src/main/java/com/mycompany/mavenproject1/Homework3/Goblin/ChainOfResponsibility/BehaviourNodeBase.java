/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy.IEnemyBehaviour;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Базовый класс для выбора поведения
 * @author lexme
 */
public abstract class BehaviourNodeBase {

    private BehaviourNodeBase nextNode;
    private boolean hasNextNode;
    private final Runnable handler;
    private final IEnemyBehaviour behaviour;

    public BehaviourNodeBase(IEnemyBehaviour behaviourPattern) {
        this(behaviourPattern, null);
    }

    public BehaviourNodeBase(IEnemyBehaviour behaviourPattern, Runnable handler) {
        this.behaviour = Objects.requireNonNull(behaviourPattern, "Пустое поведение недопустимо!");
        this.handler = handler;
    }

    public Optional<IEnemyBehaviour> execute(BehaviourParams behavoiurParams) {
        if (conditionsMet(behavoiurParams)) {
            if (handler != null) {
                handler.run();
            }
            return Optional.ofNullable(behaviour);
        }

        if (hasNextNode) {
            return nextNode.execute(behavoiurParams);
        }
        
        return Optional.empty();

    }

    protected abstract boolean conditionsMet(BehaviourParams behavoiurParams);

    public BehaviourNodeBase then(BehaviourNodeBase nextNode) {
        this.nextNode = nextNode;
        this.hasNextNode = nextNode != null;
        return nextNode;
    }
}
