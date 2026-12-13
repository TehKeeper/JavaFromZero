/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinProxy;

import com.mycompany.mavenproject1.Homework3.Goblin.GoblinAdapter.ILootable;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IHealthPoints;
import com.mycompany.mavenproject1.Utils.DLog;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 *
 * @author lexme
 */
public class GoblinProxyUnit implements IGoblinActions {

    private final IHealthPoints healthTarget;
    private final IGoblinActions actionTarget;
    private final ILootable[] loot;
    private boolean lootDropped;

    public GoblinProxyUnit(IHealthPoints healthTarget, IGoblinActions actionTarget, ILootable[] loot) {
        this.healthTarget = healthTarget;
        this.actionTarget = actionTarget;
        this.loot = loot;
    }

    @Override
    public void tryPerformAct() {
        if (actionTarget == null || healthTarget == null) {
            return;
        }

        if (healthTarget.getHp() > 0) {
            actionTarget.tryPerformAct();
        } else if (!lootDropped) {
            lootDropped = true;
            DLog.log(dropLoot(loot));
        }
    }

    private String dropLoot(ILootable[] lootDrop) {
        if (lootDrop == null || lootDrop.length == 0) {
            return "ничего не выпало";
        }

        String items = Arrays.stream(lootDrop)
                .filter(Objects::nonNull)
                .map(item -> item.getAmount() + "x " + item.getName())
                .collect(Collectors.joining(", "));

        return items.isEmpty() ? "ничего не выпало" : "Выпало: " + items;
    }

}
