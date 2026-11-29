/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ridesharing;

/**
 *
 * @author ehsan
 */
public class Customer {

    private String name;
    private double distance;
    
    // Constructors
    public Customer() {
        this.name = "";
        this.distance = 0.0;
    }
    
    public Customer(String name, double distance) {
        this.name = name;
        this.distance = distance;
    }
    
    // Getter and Setter methods
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getDistance() {
        return distance;
    }
    
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

