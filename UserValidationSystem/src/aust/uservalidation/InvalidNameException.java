/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aust.uservalidation;

/**
 *
 * @author ehsan
 */



public class InvalidNameException extends Exception{
    public InvalidNameException(){
        super();
    }

    public InvalidNameException(String invalidName) {
        super("Invalid Name:"+invalidName+"Name cannot be empty & each part must start with uppercase letter");
    }
 
    
}
