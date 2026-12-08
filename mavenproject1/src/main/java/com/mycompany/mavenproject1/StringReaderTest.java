/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author lexme
 */
public class StringReaderTest {
    public void getText(){
        try{
            var paths = Paths.get("E:/Java Projects/JavaFromZero/mavenproject1/src/main/java/com/mycompany/plainText.txt");
            Files.writeString(paths, "Hello world\n", StandardOpenOption.APPEND);
            //Files.read
        }catch (FileNotFoundException e){
            System.out.print(e);
        } catch (IOException ex) {
            System.getLogger(StringReaderTest.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public void testGenericLists(){
        List<? extends SubBase> extList = new ArrayList();
        var listStream =  extList.stream();
    }
    
    public void testLinq(){
        List<Integer> intList = List.of(1,2,3,4,5);
        List<Integer> changedList = intList.stream().filter(i1 -> i1%2==0).peek(i1-> System.out.println(i1)).map(i -> i+1).toList();
        
        System.out.println(Arrays.toString(changedList.toArray()));
    }
    
    public abstract static class SubBase{
        protected abstract void subMethod();
    }
    
    public static class SubClass extends SubBase{

        public SubClass() {
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        protected void subMethod() {
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
    
    public static class MidClass extends SubBase{

        @Override
        protected void subMethod() {
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
        
    }
}
