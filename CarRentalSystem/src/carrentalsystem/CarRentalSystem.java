/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carrentalsystem;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class CarRentalSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        CarRentalAgency car=new CarRentalAgency();
        System.out.println("base price");
        int basePrice=sc.nextInt();
        System.out.println("base price number of days");
        int basePrice1=sc.nextInt();
        int numberOfDays=sc.nextInt();
        System.out.println("base price number of days discount factor"); 
        int basePrice2=sc.nextInt();
        int numberOfDays1=sc.nextInt();
        int discountFactor=sc.nextInt();
        
        Car c1=car.createCar(basePrice);
        Car c2=car.createCar(basePrice1, numberOfDays);
        Car c3=car.createCar(basePrice2, numberOfDays1, discountFactor);
        
        System.out.printf("base price=%.2f\n",c1.getRentalPricePerDay());
        System.out.printf("base price=%.2f\n",c2.getRentalPricePerDay());
        System.out.printf("base price=%.2f\n",c3.getRentalPricePerDay());
        
    }
    
}
