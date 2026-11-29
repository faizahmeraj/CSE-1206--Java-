/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ridesharing;

/**
 *
 * @author ehsan
 */
public class RideSharing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Main.java - To test the ride-sharing system

        // Create some customers
        Customer alice = new Customer("Alice", 50.0);
        Customer bob = new Customer("Bob", 30.0);
        Customer charlie = new Customer("Charlie", 100.0);
        Customer diana = new Customer("Diana", 15.0);
        
        // Create some vehicles
        Sedan sedan1 = new Sedan("John", 60.0, 1.2);  // Speed 60 mph, traffic multiplier 1.2 (slower due to traffic)
        Sedan sedan2 = new Sedan("Mike", 65.0, 1.5);  // Speed 65 mph, heavy traffic
        Sedan sedan3 = new Sedan("Sarah", 55.0, 1.0); // Speed 55 mph, no traffic
        
        Motorcycle motorcycle1 = new Motorcycle("Alex", 80.0, 40.0);  // Fuel level 40
        Motorcycle motorcycle2 = new Motorcycle("Lisa", 75.0, 20.0);  // Fuel level 20
        Motorcycle motorcycle3 = new Motorcycle("Tom", 85.0, 5.0);    // Fuel level 5 (low fuel)
        
        // Add vehicles to RideManagement
        System.out.println("Adding vehicles to ride management:");
        RideManagement.addVehicle(sedan1);
        RideManagement.addVehicle(sedan2);
        RideManagement.addVehicle(sedan3);
        RideManagement.addVehicle(motorcycle1);
        RideManagement.addVehicle(motorcycle2);
        RideManagement.addVehicle(motorcycle3);
        
        
        
        // Demonstrate specific calculations
        System.out.println("\n--- Detailed Calculation Examples ---");
        
        // Sedan calculation
        Customer shortTrip = new Customer("Short Trip", 10.0);
        System.out.println("\nSedan calculation (distance/speed * trafficMultiplier):");
        System.out.println(sedan1.getDriverName() + " - Distance: 10 miles, Speed: 60 mph, Traffic: 1.2");
        System.out.println("Travel time: " + sedan1.calculateTravelTime(shortTrip) + " hours");
        
        // Motorcycle calculation with sufficient fuel
        Customer mediumTrip = new Customer("Medium Trip", 30.0);
        System.out.println("\nMotorcycle calculation with sufficient fuel:");
        System.out.println(motorcycle1.getDriverName() + " - Distance: 30 miles, Speed: 80 mph, Fuel: 40");
        System.out.println("Travel time: " + motorcycle1.calculateTravelTime(mediumTrip) + " hours");
        
        // Motorcycle calculation with insufficient fuel
        Customer longTrip = new Customer("Long Trip", 100.0);
        System.out.println("\nMotorcycle calculation with insufficient fuel:");
        System.out.println(motorcycle3.getDriverName() + " - Distance: 100 miles, Speed: 85 mph, Fuel: 5");
        double time = motorcycle3.calculateTravelTime(longTrip);
        if (time >= Integer.MAX_VALUE) {
            System.out.println("Result: Cannot complete trip (insufficient fuel)");
        } else {
            System.out.println("Travel time: " + time + " hours");
        }
    }
}
    
    

