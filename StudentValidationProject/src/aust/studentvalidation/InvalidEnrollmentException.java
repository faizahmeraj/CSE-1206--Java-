/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aust.studentvalidation;

/**
 *
 * @author ehsan 
 */
public class InvalidEnrollmentException extends Exception{

    public InvalidEnrollmentException() {
        super();
              
    }

    public InvalidEnrollmentException(int invalidEnrollment) {
        super("invalid enrollment"+invalidEnrollment+"must start with 20");
    }
    
    
}
