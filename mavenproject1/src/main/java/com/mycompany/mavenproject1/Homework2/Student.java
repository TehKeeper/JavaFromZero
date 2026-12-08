/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author lexme
 */
public class Student {

    public String getName() {
        return name;
    }
    private List<Book> bookList;
    private String name;


    private static Integer studentCounter = 0;

    public Student(String name, List<Book> bookList) {
        this.bookList = bookList;
        this.name = name;
    }

    //Основная фабрика-парсер
    public static Student makeFromString(String s) {
        String[] parts = s.split(" - ");

        return new Student(parts[0], Arrays.stream(parts[1].split("; "))
                .filter(s1->!s1.isEmpty())
                .map(Book::fromString)
                .toList());
    }

    //Тестовая фабрика из префабов 
    public static Student makeFromPrefabs(String s) {
        HashSet<Student> tmpStudents = new HashSet<Student>();
        studentCounter = ++studentCounter % 5;

        return getPrefab(studentCounter);
    }

    @Override
    public String toString() {
        return name + ", книги:\n" + Arrays.toString(bookList.toArray());
    }

    public List<Book> getBookList() {
        return bookList;
    }

    public static Student getPrefab(int i) {
        switch (i) {
            case 1:
                return StudentPrefabs.PREFAB_2;
            case 2:
                return StudentPrefabs.PREFAB_3;
            case 3:
                return StudentPrefabs.PREFAB_4;
            case 4:
                return StudentPrefabs.PREFAB_5;
            default:
                return StudentPrefabs.PREFAB_1;
        }
    }

}
