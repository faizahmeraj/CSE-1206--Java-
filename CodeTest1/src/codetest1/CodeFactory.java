/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codetest1;

/**
 *
 * @author ehsan
 */
public class CodeFactory {
    public Code1 createCode(int Methods){
        double linesOfCode=Methods*20*.8;
        return new Code1(linesOfCode);
    }
    public Code1 createCode(int Methods,int linePerMethod){
        double linesOfCode=Methods*linePerMethod*.8;
        return new Code1(linesOfCode);
    }
    public Code1 createCode(int Methods,int linePerMethod,int redundantLinePerMethod){
        double linesOfCode=.8*((Methods*linePerMethod)/(double)redundantLinePerMethod);
        return new Code1(linesOfCode);
    }
}
