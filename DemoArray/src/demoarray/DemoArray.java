/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package demoarray;

/**
 *
 * @author ehsan
 */
public class DemoArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Circle c=new Circle(10,"red", false); 
        Shape s=c;
        System.out.println(s.getArea());
        
    }
    
}
