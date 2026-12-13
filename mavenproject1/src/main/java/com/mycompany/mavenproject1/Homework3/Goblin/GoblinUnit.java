/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin;

import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IGetName;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IHealthPoints;
import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinAdapter.ILootable;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinAdapter.StringToLootAdapter;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder.*;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinProxy.IGoblinActions;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinStrategy.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lexme
 */
public class GoblinUnit implements IGoblinActions, IHealthPoints, IGetName {

    private Integer hp = 3;
    private ILootable[] loot;
    private final BehaviourNodeBase behaviourChain;

    private IEnemyBehaviour enemyBehaviour = new EnemyRoamBehaviour();

    private IGetName nameProvider;
    private final float hpMax;

    private boolean hasBehaviour;

    public GoblinUnit(GoblinProduct builder) {
        this.nameProvider = builder.getName();
        this.hp = builder.getHp();
        hpMax = hp;
        this.loot = adaptLoot(builder.getLoot());
        behaviourChain = builder.getBehavoiurChain();

        hasBehaviour = behaviourChain != null;

        System.out.println("Behaviour chain: " + behaviourChain + ", has Chain: " + hasBehaviour);

        updateBehaviour();
    }

    private void damage() {
        if (hp > 0) {
            hp--;
        }
        updateBehaviour();
    }

    @Override
    public Integer getHp() {
        return hp;
    }

    private float getHpTemp() {
        return hp / hpMax;
    }

    public ILootable[] getLoot() {
        return loot;
    }

    private void updateBehaviour() {
        if (hasBehaviour) {
            enemyBehaviour = behaviourChain
                    .execute(new BehaviourParams(getHp(), getHpTemp()))
                    .orElse(enemyBehaviour);
        } else {
            System.err.println("Goblin has no behaviour!");
        }

        enemyBehaviour.PerformAction(nameProvider.getName());
    }

    @Override
    public void tryPerformAct() {
        damage();
    }

    @Override
    public String getName() {
        return nameProvider.getName();
    }

    private ILootable[] adaptLoot(String[] stringLoot) {
        if (stringLoot == null || stringLoot.length == 0) {
            return new ILootable[0];
        }

        ArrayList<ILootable> outp = new ArrayList<ILootable>(stringLoot.length);

        for (int i = 0; i < stringLoot.length; i++) {
            outp.add(new StringToLootAdapter(stringLoot[i]));
        }

        return outp.toArray(ILootable[]::new);
    }

}
