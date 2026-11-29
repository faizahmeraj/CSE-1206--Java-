/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrentalsystem;

/**
 *
 * @author ehsan
 */
public class CarRentalAgency {
    private double extraChargePerDay;
    public CarRentalAgency(){
        this.extraChargePerDay=10;
    }
    public Car createCar(int basePrice){
        double rentalPricePerDay=basePrice+extraChargePerDay;
        return new Car(rentalPricePerDay);
    }
    
    
    public Car createCar(int basePrice,int numberOfDays){
        double rentalPricePerDay=basePrice+(extraChargePerDay*numberOfDays);
        return new Car(rentalPricePerDay);
    }
    public Car createCar(int basePrice,int numberOfDays,int discountFactor){
        double rentalPricePerDay=(basePrice/discountFactor)+(extraChargePerDay*numberOfDays);
        return new Car(rentalPricePerDay);
    }
}
