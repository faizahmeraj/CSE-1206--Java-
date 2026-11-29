/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aust.studentvalidation;

/**
 *
 * @author ehsan
 */

public class Student {
    private String studentName;
    private int enrollmentYear;

    public Student(String studentName, int enrollmentYear) throws InvalidStudentNameException,InvalidEnrollmentException{
        setStudentName(studentName);
        setEnrollmentYear(enrollmentYear);
       
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) throws InvalidStudentNameException{
        for(int i=0;i<studentName.length();i++){
            char c=studentName.charAt(i);
            if(!Character.isLetterOrDigit(c) && c!=' ' && c!='-'){
                throw new InvalidStudentNameException(studentName);
            }
        }
        this.studentName = studentName;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int enrollmentYear) throws InvalidEnrollmentException{
        if(enrollmentYear<2000 || enrollmentYear>2099){
            throw new InvalidEnrollmentException(enrollmentYear);
        }
        
        this.enrollmentYear = enrollmentYear;
    }
    
    
    
}
