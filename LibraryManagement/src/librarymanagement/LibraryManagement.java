/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package librarymanagement;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class LibraryManagement {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        System.out.println("How many books do you want to insert?");
        int n=sc.nextInt();
        Book [] book=new Book[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter Book 1 Information"+(i+1));
            String Title=sc.nextLine();
            double Price=sc.nextDouble();
            book[i]=new Book();
        }
        
        
        System.out.println("Filter a price"+Book.printDetails());
        
    }
    
}
