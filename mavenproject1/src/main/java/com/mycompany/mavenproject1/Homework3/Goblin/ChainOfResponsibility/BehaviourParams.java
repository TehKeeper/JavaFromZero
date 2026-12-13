/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinAdapter.ILootable;

/**
 * Параметры для проверки условий поведения
 *
 * @author lexme
 */
public class BehaviourParams {

    private final int hp;
    private final float hpTemp;

    public BehaviourParams(int hp, float hpTemp) {
        this.hp = hp;
        this.hpTemp = hpTemp;
    }

    public int getHp() {
        return hp;
    }

    /**
     * Отношение текущего здоровья к максимальному (0-1)
     *
     */
    public float getHpTemp() {
        return hpTemp;
    }

}
