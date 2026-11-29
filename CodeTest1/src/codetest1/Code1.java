/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codetest1;

/**
 *
 * @author ehsan
 */
public class Code1 {
    private double linesOfCode;
    public Code1(double linesOfCode){
        setLinesOfCode(linesOfCode);
    }

    public double getLinesOfCode() {
        return linesOfCode;
    }

    public void setLinesOfCode(double linesOfCode) {
        if(linesOfCode<=200)
            this.linesOfCode=250;
        else
            this.linesOfCode = linesOfCode;
    }
    
}
