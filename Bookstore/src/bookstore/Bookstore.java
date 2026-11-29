/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bookstore;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class Bookstore {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          // TODO code application logic here
      Scanner sc=new Scanner(System.in);  
        System.out.println("title");
        String title=sc.nextLine();
        System.out.println("genre");
        String genre=sc.nextLine();
        System.out.println("page");
        int page=sc.nextInt();
        
        
        Book b=new Book(title,genre,page);
        
        System.out.println(b.ReadingTime());
    }
    
    }
    

