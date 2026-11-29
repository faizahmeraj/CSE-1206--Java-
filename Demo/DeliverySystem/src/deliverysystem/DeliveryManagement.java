/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deliverysystem;

/**
 *
 * @author ehsan
 */

import java.util.ArrayList;

public class DeliveryManagement {
   
    private static ArrayList<DeliveryVehicle> availableVehicles = new ArrayList<>();
    
    
    public static void addVehicle(DeliveryVehicle vehicle) {
        availableVehicles.add(vehicle);
        System.out.println(vehicle.getRiderName() +  " was added ");
    }
    
    
    public static ArrayList<DeliveryVehicle> getAvailableVehicles() {
        return availableVehicles;
    }
    
   
   
}
