/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studenttest;

/**
 *
 * @author ehsan
 */
public class Appliance {
    private double powerConsumption;
    public Appliance(double powerConsumption){
        if(powerConsumption<2000)
            this.powerConsumption=250;
        else
            this.powerConsumption=powerConsumption;   
    }
    public double getPowerConsumption(){
        return powerConsumption;
    }
    public void setPowerConsumption(double powerConsumption){
        if(powerConsumption<2000)
            this.powerConsumption=250;
        else
            this.powerConsumption=powerConsumption; 
    }
}
