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

    public static void main(String[] args) {
        StudentReader sReader = new StudentReader();
        //sReader.readStudents("E:\\Java Projects\\JavaFromZero\\mavenproject1\\src\\main\\java\\com\\mycompany\\plainText.txt");
        sReader.readStudents("E:\\Java Projects\\JavaFromZero\\mavenproject1\\src\\main\\java\\com\\mycompany\\Students with Books.txt");
        //sReader.writeStudents("E:\\Java Projects\\JavaFromZero\\mavenproject1\\src\\main\\java\\com\\mycompany\\Students with Books.txt");
    }
}
