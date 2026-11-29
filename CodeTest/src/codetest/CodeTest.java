/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codetest;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class CodeTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        CodeFactory factory=new CodeFactory();

        System.out.println("input method");
        int methods=sc.nextInt();
        Code c1=factory.createFactory(methods);
        System.out.printf("Lines of code=%.2f\n",c1.getLinesOfCode());
        System.out.println("input method and line per method");
        int methods1=sc.nextInt();
        
        int linesPerMethod1=sc.nextInt();
        Code c2=factory.createFactory(methods1, linesPerMethod1);
        
        System.out.printf("Lines of code=%.2f\n",c2.getLinesOfCode());
        
        System.out.println("input method and line per method");
        int methods2=sc.nextInt();
        int linesPerMethod2=sc.nextInt();
        int redundantLinePerMethod=sc.nextInt(); 
        Code c3=factory.createFactory(methods2, linesPerMethod2, redundantLinePerMethod);
        System.out.printf("Lines of code=%.2f\n",c3.getLinesOfCode());


    }
    
}
