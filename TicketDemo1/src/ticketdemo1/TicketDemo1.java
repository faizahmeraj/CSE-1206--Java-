/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ticketdemo1;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class TicketDemo1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner sc=new Scanner(System.in);
      System.out.println("Customer Name:");
      String customerName=sc.nextLine();
      System.out.println("Birth Year:");
      int birthYear=sc.nextInt();
      System.out.println("Balance");
      double balance=sc.nextDouble();
      System.out.println("Base Ticket Price");
      double baseTicketPrice=sc.nextDouble();
      
      Customer1 customer=new Customer1();
      
      if(customer.isEligible(baseTicketPrice)==true){
          System.out.println(customerName+" is Eligible for the movie");

      }
      else
      System.out.println(customerName+" is not  Eligible for the movie");    
      
    }
    
}
