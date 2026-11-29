/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentvalidationsystem;
import aust.studentvalidation.InvalidEnrollmentException;
import aust.studentvalidation.InvalidStudentNameException;
import aust.studentvalidation.Student;
/**
 *
 * @author ehsan
 */
public class StudentValidationSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try{
            Student student1=new Student("Faizah-Meraj",2026);
            System.out.println("name:"+student1.getStudentName());
            System.out.println("enrollment:"+student1.getEnrollmentYear());
        
        }catch(InvalidEnrollmentException | InvalidStudentNameException e ){
            System.out.println("error: "+ e.getMessage());
        }
    }
    
}
