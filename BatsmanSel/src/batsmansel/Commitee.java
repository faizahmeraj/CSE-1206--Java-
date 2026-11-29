/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package batsmansel;

/**
 *
 * @author ehsan
 */
public class Commitee {
    private int selectionCriteria;
    public Commitee(int selectionCriteria){
        this.selectionCriteria=selectionCriteria;
    }
    public void calculateAverage(Batsman b){
        int average=b.getTotalRuns()/b.getTotalOuts();
        System.out.println("average"+average);
        if(average>=selectionCriteria)
            System.out.println("batsman selected");
        else
            System.out.println("batsman is not selected");
    }
}
