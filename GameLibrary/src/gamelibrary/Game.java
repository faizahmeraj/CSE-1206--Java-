/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamelibrary;

/**
 *
 * @author ehsan
 */
public class Book{
    







public class Library {

    private Book[] storedBooks;
    private int totalBooks;


    public Library() {
        storedBooks = new Book[10];
        totalBooks = 0;
    }


    public void storeBooks(Book b) {
        if (totalBooks < storedBooks.length) {
            storedBooks[totalBooks] = b;
            totalBooks++;
        }
    }

  
    public int[] filterBooks(double price) {
        int count = 0;

        for (int i = 0; i < totalBooks; i++) {
            if (storedBooks[i].getPrice() < price) {
                count++;
            }
        }

        int[] ids = new int[count];
        int index = 0;

        for (int i = 0; i < totalBooks; i++) {
            if (storedBooks[i].getPrice() < price) {
                ids[index++] = storedBooks[i].getBookId();
            }
        }

        return ids;
    }

 
    public void printAllBooks() {
        for (int i = 0; i < totalBooks; i++) {
            storedBooks[i].printDetails();
            System.out.println("-------------------");
        }
    }
}
