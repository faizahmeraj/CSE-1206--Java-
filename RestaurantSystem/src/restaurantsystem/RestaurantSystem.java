/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package restaurantsystem;

/**
 *
 * @author ehsan
 */
public class RestaurantSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Item burger=new Item("burger", 12.3);
        Item pizza=new Item("Pizza", 20);
        
        DineInRestaurant d=new DineInRestaurant("diner", 10, 2);
        TakeoutRestaurant t=new TakeoutRestaurant(3, "take", 10);
        
        OrderManagement.addRestaurant(d);
        OrderManagement.addRestaurant(t);
        
        System.out.println("dine-burger"+d.getPreparationTime(pizza)+"min");
        System.out.println("dine-pizza"+d.getPreparationTime(burger)+"min");
        System.out.println("takeout-pizza"+t.getPreparationTime(pizza)+"min");
        
        DineInRestaurant k=new DineInRestaurant("k", 0, 0);
        TakeoutRestaurant s=new TakeoutRestaurant(0, "f", 0);
        
        System.out.println("dine-pizza"+k.getPreparationTime(burger)+"min");
        System.out.println("takeout-pizza"+s.getPreparationTime(pizza)+"min");
    }
    
}
