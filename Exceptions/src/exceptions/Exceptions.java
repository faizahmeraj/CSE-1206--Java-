/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exceptions;
import student.Student;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class Exceptions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Student s=new Student();
        try{
         s.setName("ds@gd");
            
        }catch(Exception ex){
            System.out.println(ex.getMessage());
            for(var st:ex.getStackTrace()){
                System.out.println(st);
            }
        }
    }
    
}
