/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salarydemo;

/**
 *
 * @author ehsan
 */
public class Worker {
    private String designation;
    private int houseWorker;
    public Worker(String designation,int houseWorker){
        this.designation=designation;
        this.houseWorker=houseWorker;        
    }
    public String getDesignation(){
        return designation;
    }
    public void setDesignation(String designation){
        this.designation=designation;
    }
    
    public int getHouseWorker(){
        return houseWorker;
    }
    public void setHouseWorker(int houseWorker){
        this.houseWorker=houseWorker;
    }
    
    
}
