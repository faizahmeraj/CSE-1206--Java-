/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketdemo1;

/**
 *
 * @author ehsan
 */
public class Customer1 {
    private String customerName;
    private int birthYear;
    private double balance;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    
    
  
    public Customer1(){}
    public Customer1(String customerName,int birthYear,double balance){
    this.customerName=customerName;
    this.birthYear=birthYear;
    this.balance=balance;
    
    }
    
    public Boolean isEligible(double baseTicketPrice){
    if(birthYear>2008 && balance>baseTicketPrice){
    return true;
    }
    else
        return false;
    }
    
    
}

