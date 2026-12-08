/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework2;

import java.util.List;

/**
 *
 * @author lexme
 */
public class StudentPrefabs {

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
}
