/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package salarydemo;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class SalaryDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        System.out.println("des");
        String designation=sc.nextLine();
        System.out.println("house");
        int houseWorker=sc.nextInt();
        
        Worker w=new Worker(designation,houseWorker);
        SalaryCal s=new SalaryCal();
        System.out.println("salary is"+s.calSalary(w));
    }
    
}
