/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import com.mycompany.mavenproject1.Homework2.StudentReader;

/**
 *
 * @author lexme
 */
public class Mavenproject1 {
    
    private static final String filePath = "E:\\Java Projects\\JavaFromZero\\mavenproject1\\src\\main\\java\\com\\mycompany\\mavenproject1\\Homework2\\Students with Books.txt";

    public static void main(String[] args) {
        StudentReader sReader = new StudentReader();
        sReader.readStudents(filePath);
    }
}
