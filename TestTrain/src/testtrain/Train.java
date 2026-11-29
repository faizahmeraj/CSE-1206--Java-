/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testtrain;

/**
 *
 * @author ehsan
 */
public class Train {
    private double ticketPrice;
    private String destination;
    private double distance;
    
    public Train(){
    
    }
    public Train(double ticketPrice,String destination,double distance){
    this.ticketPrice=ticketPrice;
    this.destination=destination;
    this.distance=distance;
  
    }
    public double getTicketPrice(){
    return ticketPrice;
    }
   void setTicketPrice(double ticketPrice){
       this.ticketPrice=ticketPrice;
       
   }
   public String getDestination(){
   return destination;
   }
void setDestination(){
this.destination=destination;
}
public double getDistance(){
return distance;
}
void setDistance(){
this.distance=distance;
}
public double getDiscount(){
if(ticketPrice>=6000){
return ticketPrice*.25;
}
else
    return 0;
}

}
    

   
    

