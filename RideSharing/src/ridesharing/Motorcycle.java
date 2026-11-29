/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ridesharing;

/**
 *
 * @author ehsan
 */

public class Motorcycle extends Vehicle {
    private double fuelLevel;
    
    // Constructors
    public Motorcycle() {
        super();
        this.fuelLevel = 0.0;
    }
    
    public Motorcycle(String driverName, double speed, double fuelLevel) {
        super(driverName, speed);
        this.fuelLevel = fuelLevel;
    }
    
    // Getter and Setter methods
    public double getFuelLevel() {
        return fuelLevel;
    }
    
    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }
    
    @Override
    public double calculateTravelTime(Customer customer) {
        double distance = customer.getDistance();
        
        // If fuelLevel is less than 0.5 * distance, return Integer.MAX_VALUE
        if (fuelLevel < 0.5 * distance) {
            return Integer.MAX_VALUE;
        } else {
            // Otherwise return distance/speed
            return distance / getSpeed();
        }
    }
}

