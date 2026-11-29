/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studenttest;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class StudentTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        ApplianceFactory factory=new ApplianceFactory();
        System.out.println("input voltage");
        double voltage=sc.nextDouble();
        Appliance a1=factory.createAppliance(voltage);
        System.out.println("power consumption"+a1.getPowerConsumption());
        System.out.println("input voltage and current");
        double voltag=sc.nextDouble();
        double current=sc.nextDouble();
        Appliance a2=factory.createAppliance(voltag, current);
        System.out.println("power consumption"+a2.getPowerConsumption());
        System.out.println("hour rating efficiency");
        int hours=sc.nextInt();
        int powerRating=sc.nextInt();
        double efficiency=sc.nextDouble();
        Appliance a3=factory.createAppliance(hours, powerRating, efficiency);
        System.out.println("power consumption"+a3.getPowerConsumption());
    }
    
}
