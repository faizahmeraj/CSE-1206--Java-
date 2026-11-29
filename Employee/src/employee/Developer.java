/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employee;

/**
 *
 * @author ehsan
 */
public class Developer {
    private int totalProject,totalMonth;
    public Developer(int totalProject,int totalMonth){
        this.totalProject=totalProject;
        this.totalMonth=totalMonth;
    }
    public int getTotalProject(){
        return totalProject;
    }
    public void setTotalProject(int totalProject){
        this.totalProject=totalProject;
    }
    public int getTotalMonth(){
        return totalMonth;
    }
    public void setTotalMonth(int totalMonth){
        this.totalMonth=totalMonth;
    }
    
}
