/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deliverysystem;

/**
 *
 * @author ehsan
 */

public class Truck extends DeliveryVehicle {
    private double fuel;
    
    
    public Truck(String riderName, double speed, double fuel) {
        super(riderName, speed);
        this.fuel = fuel;
    }
    
   
    public double getFuel() {
        return fuel;
    }
    
    public void setFuel(double fuel) {
        this.fuel = fuel;
    }
    
    @Override
    public double getDeliveryTime(Customer customer) {
        double customerDistance = customer.getDistance();
        
        
        if (fuel < 1) {
            return 99999;
        } else {
           
            return customerDistance / getSpeed();
        }
    }
    
}