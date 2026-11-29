/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aust.uservalidation;

/**
 *
 * @author ehsan
 */





public class InvalidIdException extends Exception{

    public InvalidIdException() {
        super();
    }

    public InvalidIdException(int invalidId) {
        super("Invalid id:"+invalidId+"id must contain only number & start with 73");
    }
    
}
