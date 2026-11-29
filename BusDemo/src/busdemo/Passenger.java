/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busdemo;

/**
 *
 * @author ehsan
 */
public class Passenger {
    private String name;
    private double distanceTravelled;
    private boolean isPremiumMember;
    
  public Passenger(){}
    public Passenger(String name,double distanceTravelled,boolean isPremiumMember){
    this.name=name;
    this.distanceTravelled=distanceTravelled;
    this.isPremiumMember=isPremiumMember;
    }
   public String getName(){
   return name;
   } 
   void setName(String name){
   this.name=name;
   }
   public double getDistanceTravelled (){
   return distanceTravelled;
   
   }
   void setDistanceTravelled(){
   this.distanceTravelled=distanceTravelled;
   }
   public boolean getIsPremiumMember(){
   return isPremiumMember;
   }
   void setIsPremiumMember(boolean isPremiumMember){
   this.isPremiumMember=isPremiumMember;
   }
   public double calculateFare(){
   if(distanceTravelled>=15 && isPremiumMember==true){
       return (distanceTravelled*9)-10;
   }
   else if(distanceTravelled<15 && isPremiumMember==true){
    
       return (distanceTravelled*10)-9;
   }
   else{
     return distanceTravelled*11;      
           }
     
}
}