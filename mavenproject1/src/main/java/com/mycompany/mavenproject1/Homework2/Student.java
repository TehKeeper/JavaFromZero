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

    public static final Student PREFAB_1 = new Student("Плейсхолдеров П.П.", List.of(
            new Book("Иванов И.И.", "Букварь", 1995, 33),
            new Book("Петров П.П.", "Азбука", 1999, 33),
            new Book("Елена Молоховец", "Книга о вкусной и здоровой пище", 1953, 412),
            new Book("Герберт Шилдт", "Java. Полное руководство. 8-е издание", 2012, 1103),
            new Book("Эрих Гамма и др.", "Паттерны объектно-ориентированного программирования", 2023, 447)
    ));

    public static final Student PREFAB_2 = new Student("Иванова М. С.", List.of(
            new Book("Лев Толстой", "Война и мир. Том 1", 1869, 464),
            new Book("Фёдор Достоевский", "Преступление и наказание", 1866, 672),
            new Book("Роберт Мартин", "Чистый код. Создание, анализ и рефакторинг", 2008, 464),
            new Book("Рауль-Габриэль Урма и др.", "Современный Java. Рецепты разработки", 2021, 384)
    ));

    public static final Student PREFAB_3 = new Student("Смирнов А. В.", List.of(
            new Book("Дуглас Адамс", "Автостопом по галактике", 1979, 224),
            new Book("Фрэнк Герберт", "Дюна", 1965, 704),
            new Book("Стив Макконнелл", "Совершенный код. Мастер-класс", 2004, 896),
            new Book("Адитья Бхаргава", "Грокаем алгоритмы", 2016, 288),
            new Book("Джошуа Блох", "Эффективная Java", 2018, 464)
    ));

    public static final Student PREFAB_4 = new Student("Кузнецова А. Д.", List.of(
            new Book("Михаил Булгаков", "Мастер и Маргарита", 1967, 480),
            new Book("Джордж Оруэлл", "1984", 1949, 320),
            new Book("Джошуа Блох", "Java. Эффективное программирование. 3-е издание", 2018, 416)
    ));

    public static final Student PREFAB_5 = new Student("Соколов Д. А.", List.of(
            new Book("Дж. Р. Р. Толкин", "Хоббит, или Туда и обратно", 1937, 317),
            new Book("Дж. Р. Р. Толкин", "Властелин колец. Братство Кольца", 1954, 480),
            new Book("Роберт Лафоре", "Структуры данных и алгоритмы в Java", 2003, 704),
            new Book("Брюс Эккель", "Философия Java", 2015, 1168),
            new Book("Крейг Уоллс", "Spring в действии", 2020, 528),
            new Book("Крис Ричардсон", "Проектирование микросервисов", 2021, 624)
    ));

    private static Integer studentCounter = 0;

    public Student(String name, List<Book> bookList) {
        this.bookList = bookList;
        this.name = name;
    }

    public static Student makeFromString(String s) {
        String[] parts = s.split(" - ");

        return new Student(parts[0], Arrays.stream(parts[1].split("; "))
                .filter(s1->!s1.isEmpty())
                .map(Book::fromString)
                .toList());
    }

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
                return PREFAB_2;
            case 2:
                return PREFAB_3;
            case 3:
                return PREFAB_4;
            case 4:
                return PREFAB_5;
            default:
                return PREFAB_1;
        }
    }

}
