/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structuretest;

/**
 *
 * @author ehsan
 */
public class DevelopStructure {
    public Structure produceStructure(double radius){
        double structureVolume=(4./3.)*Math.PI*radius*radius;
        return new Structure(structureVolume);
    }
    public Structure produceStructure(double radius,double height){
        double structureVolume=(1./3.)*Math.PI*radius*radius*height;
        return new Structure(structureVolume);
    }
    public Structure produceStructure(double base,double height,double length){
        double structureVolume=(1./2.)*(base*height)*length;
        return new Structure(structureVolume);
    }
}
 //4/3 hobe na 4.0/3.0 hobe 