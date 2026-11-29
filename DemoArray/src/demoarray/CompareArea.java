/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package demoarray;

/**
 *
 * @author ehsan
 */
public class CompareArea {
    static boolean compareshape(Shape a,Shape b){
        if(a.getArea()>b.getArea())
            return true;
        else
            return false;
    }
}
