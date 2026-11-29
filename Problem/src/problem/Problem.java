/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problem;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class Problem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        double height=sc.nextDouble();
        double width=sc.nextDouble();
        double length=sc.nextDouble();
        
        
        
        
        Box1 b1=new Box1 (height,width,length);
      
    
        System.out.println(b1.getHeight());
        System.out.println(b1.getWidth());
        System.out.println(b1.getlength());
       
      
        System.out.println("volume is:"+b1.getVolume());
    }
    
}
