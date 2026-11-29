/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studenttest;

/**
 *
 * @author ehsan
 */
public class ApplianceFactory {
    public Appliance createAppliance(double voltage){
        double powerConsumption=voltage*5;
        return new Appliance(powerConsumption);
    }
    public Appliance createAppliance(double voltage,double current){
        double powerConsumption=voltage*current;
        return new Appliance(powerConsumption);
    }
    public Appliance createAppliance(int hours,int powerRating,double efficiency){
        double powerConsumption=(powerRating/efficiency)*hours;
        return new Appliance(powerConsumption);
    }
}
