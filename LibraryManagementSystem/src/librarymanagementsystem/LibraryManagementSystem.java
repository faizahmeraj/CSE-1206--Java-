/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package librarymanagementsystem;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class LibraryManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        Library l=new Library();
        System.out.println("Base price");
        int basePrice=sc.nextInt();
        System.out.println("base price ,extra cost");
    int basePrice1=sc.nextInt();
            int extraCostPerPage=sc.nextInt();
        System.out.println("base price ,extra cost,extra discount");
int basePrice2=sc.nextInt();
        int extraCostPerPage1=sc.nextInt();
                int extradiscount=sc.nextInt();
                Book b1=l.createBook(basePrice);
                Book b2=l.createBook(basePrice1, extraCostPerPage);
                Book b3=l.createBook(basePrice2, extraCostPerPage1, extradiscount);
        System.out.printf("price=%.2f\n",b1.getPrice());
        System.out.printf("price=%.2f\n",b2.getPrice());
        System.out.printf("price=%.2f\n",b3.getPrice());

    }
    
}
