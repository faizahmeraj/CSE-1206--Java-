/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employee;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class Employee {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        System.out.println("total project");
        int project=sc.nextInt();
        System.out.println("total month");
        int month=sc.nextInt();
        
        Developer dev=new Developer(project,month);
        Officer o=new Officer();
        o.checkPerformance(dev);
                
    }
    
}
