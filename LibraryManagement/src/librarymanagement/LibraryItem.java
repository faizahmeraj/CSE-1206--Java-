/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

/**
 *
 * @author ehsan
 */
public class LibraryItem {
    private String Title;
    private double Price;

    public String getTitle() {
        return Title;
    }

    public void setTitle(String Title) {
        this.Title = Title;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }

    public LibraryItem(String Title, double Price) {
        this.Title = Title;
        this.Price = Price;
    }
    
    public void printDetails(){
        System.out.println("title"+Title);
        System.out.println("price"+Price );
    }
}
