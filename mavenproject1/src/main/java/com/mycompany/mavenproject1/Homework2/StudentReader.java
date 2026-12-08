/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.Homework2;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author lexme
 */
public class StudentReader {

    private Comparator<Book> compareByPages = Comparator.comparing(Book::getPages);

    private Integer counter = 0;

    public void readStudents(String filePath) {
        System.out.println("Begin read students");
        try {
            counter = 0;
            Files.readAllLines(Paths.get(filePath))
                    .stream()
                    .map(Student::makeFromString)
                    .peek(v -> {
                        System.out.println("[" + counter.toString() + "] " + v);
                        counter++;
                    }) //печатаем студентов
                    .flatMap(stu -> stu.getBookList().stream()) //получаем список книг
                    //.peek(v -> System.out.println(v)) //печатаем книги
                    .distinct() //уникальные книги
                    .sorted(compareByPages)
                    .filter(b1 -> b1.getYear() > 2000)
                    .limit(3)
                    .map(by -> by.getYear())
                    .findFirst()
                    .ifPresentOrElse(by1 -> System.out.println("Год выпуска самой маленькой книги после 2000 года: " + by1), () -> System.out.println("Книга не найдена"));
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        System.out.println("End read students");
    }
    
    public void writeStudents(String filePath){
        StringBuilder sb = new StringBuilder();
        
        Student cachedStudent;
        for (int i = 0; i < 5; i++) {
           cachedStudent = Student.getPrefab(i);
           sb.append(cachedStudent.getName());
           sb.append(" - ");
           sb.append(Arrays.toString(cachedStudent.getBookList().toArray()));
           if(i==4)
               continue;
           
           sb.append('\n');
        }
        
        try{
            Files.write(Paths.get(filePath), sb.toString().getBytes(), StandardOpenOption.CREATE);//.writeAllLines(Paths.get(filePath), sb.toString(), StandardOpenOption.CREATE);
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
