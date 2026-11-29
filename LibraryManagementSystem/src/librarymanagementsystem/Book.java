/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagementsystem;

/**
 *
 * @author ehsan
 */
public class Book {
    private double price;
    public Book(double price){
    setPrice(price);
    }
    public double getPrice(){
    return price;
    }
    public void setPrice(double price){
    if(price<100)
        this.price=100;
        else
        
        this.price=price;
    }
}
