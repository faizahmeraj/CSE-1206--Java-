/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurantsystem;

/**
 *
 * @author ehsan
 */
public class DineInRestaurant extends Restaurant{
    private int kitchenCapacity;

    public DineInRestaurant(String name, double waitTime,int kitchenCapacity) {
        super(name, waitTime);
        this.kitchenCapacity=kitchenCapacity;
    }

    public int getKitchenCapacity() {
        return kitchenCapacity;
    }

    public void setKitchenCapacity(int kitchenCapacity) {
        this.kitchenCapacity = kitchenCapacity;
    }
    @Override
    public double getPreparationTime(Item item){
        double price=item.getPrice();
        if(kitchenCapacity<price/4)
            return Integer.MAX_VALUE;
        else
            return waitTime+(price/2);
    }
    
    
    
}
