/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package batsmansel;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class BatsmanSel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        System.out.println("totalrun");
        int totalRuns=sc.nextInt();
        System.out.println("totalouts");
        int totalOuts=sc.nextInt();
        System.out.println("selection criteria");
        int selectionCriteria=sc.nextInt();
        
        Batsman b=new Batsman(totalRuns,totalOuts);
        Commitee c=new Commitee(selectionCriteria);
        c.calculateAverage(b);
    }
    
}
