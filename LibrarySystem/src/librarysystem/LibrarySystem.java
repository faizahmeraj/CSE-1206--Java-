/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package librarysystem;

/**
 *
 * @author ehsan
 */
public class LibrarySystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Book book1 = new Book("The Hobbit", 10.0, 4.0);
        Book book2 = new Book("Advanced Java", 15.0, 7.0);
        Book book3 = new Book("Children's Stories", 8.0, 2.0);
        
        Magazine magazine1 = new Magazine("Science Monthly", 12.0, 6.0);
        Magazine magazine2 = new Magazine("Kids Today", 9.0, 3.0);
        Magazine magazine3 = new Magazine("Tech Review", 14.0, 8.0);
        
        // Add media to the library
        System.out.println("Adding media to library:");
        Library.addMedia(book1);
        Library.addMedia(book2);
        Library.addMedia(book3);
        Library.addMedia(magazine1);
        Library.addMedia(magazine2);
        Library.addMedia(magazine3);
        
        
        
        
    }
}
    
    

