/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrentalsystem;

/**
 *
 * @author ehsan
 */
public class Car {
    private double rentalPricePerDay;
    public Car(double rentalPricePerDay){
        setRentalPricePerDay(rentalPricePerDay);
    }
    public double getRentalPricePerDay(){
        return rentalPricePerDay;
    }
    public void setRentalPricePerDay(double rentalPricePerDay){
        if(rentalPricePerDay<=50)
            this.rentalPricePerDay=50;
        else
            this.rentalPricePerDay=rentalPricePerDay;
    }
}
