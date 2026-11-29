/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package structuretest;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class StructureTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        DevelopStructure dev=new DevelopStructure();
        
        System.out.println("input radius");
        double radius=sc.nextDouble();
        Structure s1=dev.produceStructure(radius);
        
        System.out.println("volume"+s1.getStructureVolume());
        System.out.println("input radius height");
                       double radiu=sc.nextDouble();
                    double height=sc.nextDouble();
                    Structure s2=dev.produceStructure(radiu, height);
        System.out.println("volume"+s2.getStructureVolume());
                System.out.println("input base height length");

                        double base=sc.nextDouble();
                        double heigh=sc.nextDouble();
                        double length=sc.nextDouble();
                        Structure s3=dev.produceStructure(base, heigh, length);
        System.out.println("volume"+s3.getStructureVolume());
        
        

        
        
        
                                
    }
    
}
