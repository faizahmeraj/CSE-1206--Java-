/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

/**
 *
 * @author ehsan
 */
public class Book {
   
    private int BookID;
    private Book[] storedBooks;
    private int totalBooks;

    public Book(int BookID, Book[] storedBooks, int totalBooks) {
        this.BookID = BookID;
        this.storedBooks = storedBooks;
        this.totalBooks = totalBooks;
    }
    
    
    
    public int getBookID() {
        return BookID;
    }

    public void setBookID(int BookID) {
        this.BookID = BookID;
    }

    public Book[] getStoredBooks() {
        return storedBooks;
    }

    public void setStoredBooks(Book[] storedBooks) {
        this.storedBooks = storedBooks;
    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(int totalBooks) {
        this.totalBooks = totalBooks;
    }
    
    

    public Book() {
        storedBooks = new Book[100];
        totalBooks = 0;
    }


    public void addBook(Book b) {
        if (totalBooks < storedBooks.length) {
            storedBooks[totalBooks] = b;
            totalBooks++;
        }
    }

  
    public void filterBooks(double price) {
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
                ids[index++] = storedBooks[i].getPrice();
            }
        }

        return ids;
    }

 
    public void printAllBooks() {
        for (int i = 0; i < totalBooks; i++) {
            storedBooks[i].printDetails();
            
        }
    }
}


