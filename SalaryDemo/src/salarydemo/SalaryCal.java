/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salarydemo;

/**
 *
 * @author ehsan
 */
public class SalaryCal {
    public SalaryCal(){
    
    }
    public double calSalary(Worker w){
        if(w.getDesignation().equals("Salesman"))
            return w.getHouseWorker()*100;
        else if(w.getDesignation().equals("Manager"))
            return w.getHouseWorker()*110;
        else
            return w.getHouseWorker()*60;
            
    }
    
    
}
