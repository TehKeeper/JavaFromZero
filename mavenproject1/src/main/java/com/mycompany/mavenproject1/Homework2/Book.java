/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework2;

import java.util.Comparator;
import java.util.Objects;

/**
 *
 * @author lexme
 */
public class Book {

    private String name;
    private Integer year;
    private Integer pages;
    private String author;

    public Book(String author,String name, Integer year, Integer pages) {
        this.author = author;
        this.name = name;
        this.year = year;
        this.pages = pages;
        
    }

    public String getAuthor() {
        return author;
    }

    public Integer getYear() {
        return year;
    }

    public Integer getPages() {
        return pages;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, year, pages, author);
    }

    @Override
    public String toString() {
        return author + ": \"" + name + "\", " + year + " г., " + pages + " стр. ";
    }
    
    public static Book fromString(String s){
        //System.out.println("Books String: "+s);
        String[] split = s.split("~");
        /* for (int i = 0; i < split.length; i++) {
            System.out.println(" ["+i+"]"+split[i]);
        }*/
        return new Book(split[0],split[1],Integer.parseInt(split[2].substring(0, 4)), Integer.parseInt(split[3].replace(" стр.", "")));
    }

}
