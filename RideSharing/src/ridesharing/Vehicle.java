/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ridesharing;

/**
 *
 * @author ehsan
 */
public abstract class Vehicle {

    private String driverName;
    private double speed;
    
    // Constructors
    public Vehicle() {
        this.driverName = "";
        this.speed = 0.0;
    }
    
    public Vehicle(String driverName, double speed) {
        this.driverName = driverName;
        this.speed = speed;
    }
    
    // Getter and Setter methods
    public String getDriverName() {
        return driverName;
    }
    
    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
    
    public double getSpeed() {
        return speed;
    }
    
    public void setSpeed(double speed) {
        this.speed = speed;
    }
    
    // Template method to be overridden by subclasses
    public abstract double calculateTravelTime(Customer customer);
}

