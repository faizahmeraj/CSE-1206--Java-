/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package movieticket;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class MovieTicket {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner sc=new Scanner(System.in);  
        System.out.println("customer");
        String customerName=sc.nextLine();
        System.out.println("age");
        int age=sc.nextInt();
        System.out.println("Student");
        boolean IsStudent=sc.nextBoolean();
        System.out.println("baseTicket");
        double baseTicketPrice=sc.nextDouble();
        
        Customer c=new Customer(customerName,age,IsStudent);
        double finalPrice=c.calculateTicketPrice(baseTicketPrice);
        System.out.println(customerName+" ticker price "+finalPrice+" taka ");
    }
    
}
