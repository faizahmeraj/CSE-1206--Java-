/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagementsystem;

/**
 *
 * @author ehsan
 */
public class Library {
    private double discountRate;
    
    public Library(){
        this.discountRate=10;
    }
    public Book createBook(int basePrice){
    double price=basePrice-(basePrice/discountRate);
    return new Book(price);
    }
    public Book createBook(int basePrice,int extraCostPerPage){
    double price=basePrice-(basePrice*extraCostPerPage/discountRate);
    return new Book(price);
    }
    public Book createBook(int basePrice,int extraCostPerPage,int extradiscount){
       double price=basePrice-(basePrice*extraCostPerPage/discountRate+extradiscount);
    return new Book(price);
    }
}
