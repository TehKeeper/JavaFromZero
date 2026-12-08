/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.Objects;

/**
 *
 * @author lexme
 */
public final class ImmutableBox {
    
    private final MutableBoxValues mutableVariable;
        
    public static class MutableBoxValues{
        private int boxCapacity;
        private String boxName;
        
        public MutableBoxValues(int intValue, String text){
            boxCapacity = intValue;
            boxName = text;
        }
        
        public MutableBoxValues getCopy(){
            return new MutableBoxValues(boxCapacity, boxName);
        }
        
        public int getCapacity(){
            return boxCapacity;
        }
        
        public String getName(){
            return boxName;
        }
        
        public void setName(String name){
            boxName = name;
        }
        
        public void setCapacity(int capacity){
            boxCapacity = capacity;
        }
    }
    
    public ImmutableBox(MutableBoxValues mutableVariable) {
        this.mutableVariable = mutableVariable.getCopy();
    }
    
    public MutableBoxValues getMutableVariable() {
        return mutableVariable.getCopy();
    }
    
    @Override 
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof ImmutableBox)) return false;
        ImmutableBox typeO = (ImmutableBox) o;
        return Objects.equals(mutableVariable, typeO.mutableVariable);    
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(mutableVariable);
    }

    @Override
    public String toString(){
        return "Immutable box, values: " + mutableVariable;
    }

    
        

}
