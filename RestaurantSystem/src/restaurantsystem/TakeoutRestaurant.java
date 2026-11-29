/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurantsystem;

/**
 *
 * @author ehsan
 */
public class TakeoutRestaurant extends Restaurant{
    private int staffcount;

    public TakeoutRestaurant(int staffcount, String name, double waitTime) {
        super(name, waitTime);
        this.staffcount = staffcount;
    }

    public int getStaffcount() {
        return staffcount;
    }

    public void setStaffcount(int staffcount) {
        this.staffcount = staffcount;
    }
    @Override
    public double getPreparationTime(Item item){
        double price=item.getPrice();
        if(staffcount<1)
            return Integer.MAX_VALUE;
        else
            return (waitTime/staffcount)+price;
    }
    
}
