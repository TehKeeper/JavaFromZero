/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework3.Goblin.GoblinAdapter;

import com.mycompany.mavenproject1.Homework3.Goblin.ChainOfResponsibility.BehaviourParams;
import com.mycompany.mavenproject1.Homework3.Goblin.Interfaces.IHealthPoints;
import com.mycompany.mavenproject1.Utils.DLog;
import java.util.Objects;

/**
 *
 * @author lexme
 */
public class StringToLootAdapter implements ILootable {

    private final ILootable lootItem;
    private boolean itemParsed;

    public StringToLootAdapter(String origin) {
        String[] parts = origin.split(" ");
        //сюда тоже гипотетически подойдёт Chain of responsibility
        //по идее Chain of responsibility подходит в места, которые должны выполнять логику в зависимости от разных условий и выходить из процесса если условие подошло
        //но в то же время логика должна нести под собой обоснование использования паттерна, потому что писать его долбше, чем несколько ифов
        //хотя можно и невронку использовать
        if (parts.length < 1) {
            lootItem = null;
            DLog.logError("Incorrect origin string!\n" + origin);
            return;
        }

        if (parts.length == 1) {
            lootItem = new IngameItem(1, origin);
            itemParsed = true;
            return;
        }
        
        int itemAmount = 1;
        int startIndex=0;
        try{
            itemAmount = Integer.parseInt(parts[0]);
            startIndex=1;
        }catch(Exception e){
            DLog.log("Failed to parse string to int");
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = startIndex; i < parts.length; i++) {
            sb.append(parts[i]);
            if(i<parts.length-1){
                sb.append(" ");
            }
        }
        
        lootItem = new IngameItem(itemAmount, sb.toString());
        itemParsed = true;
    }

    @Override
    public int getAmount() {
        if (itemParsed) {
            return lootItem.getAmount();
        }

        DLog.logError("Incorrent origin string!");
        return 0;
    }

    @Override
    public String getName() {
        if (itemParsed) {
            return lootItem.getName();
        }

        DLog.logError("Incorrent origin string!");
        return "";
    }

}
