/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aust.studentvalidation;

/**
 *
 * @author ehsan
 */
public class InvalidStudentNameException extends Exception{

    public InvalidStudentNameException() {
        super();
    }

    public InvalidStudentNameException(String invalidname) {
        super("invalid"+invalidname+"name cannot contain symbols except '-'");
    }
    
    
}
