/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package medicaldemo;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class MedicalDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        System.out.println("name");
        String name=sc.nextLine();
        System.out.println("enter bodytemp");
        double bodyTemp=sc.nextDouble();
        System.out.println("enter duration");
        int duration=sc.nextInt();
        
        Patient p=new Patient(name,bodyTemp,duration);
        System.out.println("result "+p.diagnosePatient());
    }
    
    
}
