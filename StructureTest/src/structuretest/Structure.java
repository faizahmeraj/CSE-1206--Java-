/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structuretest;

/**
 *
 * @author ehsan
 */
public class Structure {
    private double structureVolume;
public Structure(double structureVolume){
        if(structureVolume<0)
        this.structureVolume=-structureVolume;
        else
            this.structureVolume=structureVolume;
    }
    public double getStructureVolume(){
    return structureVolume;
    }
    public void setStructureVolume(double structureVolume){
        if(structureVolume<0)
        this.structureVolume=-structureVolume;
        else
            this.structureVolume=structureVolume;
    
    }
    
}
