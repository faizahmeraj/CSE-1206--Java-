/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package deliverysystem;

/**
 *
 * @author ehsan
 */
public class DeliverySystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        

     
        Customer Rofiq = new Customer("Rofiq", 50);
        Customer Asif= new Customer("Asif", 70);
        
        
       
        Cycle cycle1 = new Cycle("Ashfiq", 20, 20);    
        Cycle cycle2 = new Cycle("Afi", 2, 70);     
         
        
   
        Truck truck1 = new Truck("Rafi", 30,50);    
       
 
        DeliveryManagement.addVehicle(cycle1);
        DeliveryManagement.addVehicle(cycle2);
        
        DeliveryManagement.addVehicle(truck1);
        
        
        
    }
}
    
    

