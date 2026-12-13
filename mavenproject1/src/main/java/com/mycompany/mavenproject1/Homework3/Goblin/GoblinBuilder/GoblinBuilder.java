/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinBuilder;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.BehaviourNodeBase;
import com.mycompany.mavenproject1.Homework3.Goblin.GoblinUnit;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IGetName;

/**
 *
 * @author lexme
 */
public class GoblinBuilder {

    public static GoblinProduct product;

    public GoblinUnit make() {
        GoblinProduct cachedProduct = product.copy();
        reset();
        return new GoblinUnit(cachedProduct);
    }

    public GoblinBuilder reset() {
        product = new GoblinProduct();
        return this;
    }

    public GoblinBuilder withName(IGetName name) {
        product.setName(name);
        return this;
    }

    public GoblinBuilder setHp(int hp) {
        product.setHp(hp);
        return this;
    }

    public GoblinBuilder withLoot(String... loot) {
        product.setLoot(loot);
        return this;
    }

    public GoblinBuilder withBehaviour(BehaviourNodeBase behaviourNodes) {
        product.setBehaviour(behaviourNodes);
        return this;
    }
}
