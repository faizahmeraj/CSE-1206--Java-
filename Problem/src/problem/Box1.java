/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problem;

/**
 *
 * @author ehsan
 */
public class Box1 {
    private double length;
    private double width;
    private double height;
    
    public Box1(){
    
    }
    
    
    public Box1(double length,double width,double height){
    this.length= length;
    this.width=width;
    this.height=height;
    
    
    }
    void setHeight(double height){
  
    this.height=height;
     
    }
    public double getHeight(){
    return height;
    }
    void setWidth(double width){
   
    this.width =width;
     
    }
    public double getWidth(){
    return width;
    }
    
    
    
    void setLength(double length){
    
    
       this.length=length; 
    }
    public double getlength(){
    return length;
    }
    
    
    
    
    
    public double getVolume(){
    return length*width*height;
   
}
    public void compareBox(Box1 b1){
    
    }
    
    
}
