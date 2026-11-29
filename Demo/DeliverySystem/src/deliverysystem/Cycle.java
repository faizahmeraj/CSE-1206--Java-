/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deliverysystem;

/**
 *
 * @author ehsan
 */

public class Cycle extends DeliveryVehicle {
    private double distanceThreshold;
    
    
    public Cycle(String riderName, double speed, double distanceThreshold) {
        super(riderName, speed);  
        this.distanceThreshold = distanceThreshold;
    }
    
    
    public double getDistanceThreshold() {
        return distanceThreshold;
    }
    
    public void setDistanceThreshold(double distanceThreshold) {
        this.distanceThreshold = distanceThreshold;
    }
    
    @Override
    public double getDeliveryTime(Customer customer) {
        double customerDistance = customer.getDistance();
        
        
        if (customerDistance > distanceThreshold) {
            return 99999;
        } else {
           
            return customerDistance / getSpeed();
        }
    }
    
}
