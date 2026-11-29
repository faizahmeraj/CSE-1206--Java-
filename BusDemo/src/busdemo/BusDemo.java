/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package busdemo;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class BusDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("name");
       String name=sc.nextLine();
       System.out.println("distance");
       double distanceTravelled=sc.nextDouble();
       System.out.println("memeber");
       boolean isPremiumMember=sc.nextBoolean();
       Passenger p=new Passenger(name,distanceTravelled,isPremiumMember);
       
       
       System.out.println("result is: "+p.calculateFare());
               }       
}
