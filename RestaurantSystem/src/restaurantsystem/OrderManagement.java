/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurantsystem;
import java.util.ArrayList;
/**
 *
 * @author ehsan
 */
public class OrderManagement {
    private static ArrayList<Restaurant>availableRestaurants=new ArrayList<>();
    public static void addRestaurant(Restaurant restaurant){
        availableRestaurants.add(restaurant);
        System.out.println(restaurant.getName() + "-Restaurant was added");
        
        
    }

    public static ArrayList<Restaurant> getAvailableRestaurants() {
        return availableRestaurants;
    }
            
}
