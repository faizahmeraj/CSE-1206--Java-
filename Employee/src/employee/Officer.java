/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employee;

/**
 *
 * @author ehsan
 */
public class Officer {
    private int cutoff;
    public Officer(){
        this.cutoff=150;
    }
    
    public void checkPerformance(Developer developer){
        int performance=developer.getTotalProject()+10*developer.getTotalMonth();
        System.out.println("performance"+performance);
        if(performance>=cutoff){
            System.out.println("promoted");    
        }
        else
            System.out.println("not promoted");
        
    }
}
