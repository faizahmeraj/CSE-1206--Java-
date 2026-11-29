/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codetest1;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class CodeTest1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        CodeFactory factory=new CodeFactory();
        System.out.println("Input Methods");
        int Methods=sc.nextInt();
        System.out.println("Input Methods,Lines Per Method");
        int Methods1=sc.nextInt();
        int linePerMethod=sc.nextInt();
        System.out.println("Input Methods,Lines Per Method,Redundant Line Per Method");
        int Methods2=sc.nextInt();
        int linePerMethod1=sc.nextInt();
        int redundantLinePerMethod=sc.nextInt();
        
        Code1 c1=factory.createCode(Methods);
        Code1 c2=factory.createCode(Methods1, linePerMethod);
        Code1 c3=factory.createCode(Methods2, linePerMethod1, redundantLinePerMethod);
        
        System.out.printf("Lines of Code:%.2f\n",c1.getLinesOfCode());
        System.out.printf("Lines of Code:%.2f\n",c2.getLinesOfCode());
        System.out.printf("Lines of Code:%.2f\n",c3.getLinesOfCode());

    }
    
}
