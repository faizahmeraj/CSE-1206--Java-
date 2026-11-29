/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ridesharing;

/**
 *
 * @author ehsan
 */

public class Sedan extends Vehicle {
    private double trafficMultiplier;
    
    // Constructors
    public Sedan() {
        super();
        this.trafficMultiplier = 1.0;
    }
    
    public Sedan(String driverName, double speed, double trafficMultiplier) {
        super(driverName, speed);
        this.trafficMultiplier = trafficMultiplier;
    }
    
    // Getter and Setter methods
    public double getTrafficMultiplier() {
        return trafficMultiplier;
    }
    
    public void setTrafficMultiplier(double trafficMultiplier) {
        this.trafficMultiplier = trafficMultiplier;
    }
    
    @Override
    public double calculateTravelTime(Customer customer) {
        double distance = customer.getDistance();
        // Formula: distance / (speed * trafficMultiplier)
        return distance / (getSpeed() * trafficMultiplier);
    }
}
