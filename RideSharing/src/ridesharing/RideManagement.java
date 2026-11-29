/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ridesharing;

/**
 *
 * @author ehsan
 */

    // RideManagement.java
import java.util.ArrayList;

public class RideManagement {
    // Private static variable to store available vehicles
    private static ArrayList<Vehicle> availableVehicles = new ArrayList<>();
    
    // Static method to add a vehicle
    public static void addVehicle(Vehicle vehicle) {
        availableVehicles.add(vehicle);
        System.out.println(vehicle.getDriverName() + " was added.");
    }
    
    // Optional: Getter for availableVehicles
    public static ArrayList<Vehicle> getAvailableVehicles() {
        return availableVehicles;
    }
    
    
    
}

