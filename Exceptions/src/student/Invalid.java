/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

/**
 *
 * @author ehsan
 */
public class Invalid extends Exception{
    public Invalid(String name){
    super("name contain @: " +name);
    
    }
    
}
