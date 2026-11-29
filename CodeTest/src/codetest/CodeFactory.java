/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codetest;

/**
 *
 * @author ehsan
 */
public class CodeFactory {
    public Code createFactory(int methods){
        double linesOfCode=methods*20;
        return new Code(linesOfCode);
    
    }
    public Code createFactory(int methods,int linesPerMethod){
        double linesOfCode=methods*linesPerMethod;
        return new Code(linesOfCode);
    
    }
    public Code createFactory(int methods,int linesPerMethod,int redundantLinePerMethod){
        double linesOfCode=methods*linesPerMethod/(double)redundantLinePerMethod;
        return new Code(linesOfCode);
    
    }
}
