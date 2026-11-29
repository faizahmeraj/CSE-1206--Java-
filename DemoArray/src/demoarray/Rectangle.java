/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package demoarray;

/**
 *
 * @author ehsan
 */
public class Rectangle extends Shape{
    private double height;
    private double width;
    
    public Rectangle(double height, double width, String color, boolean filled){
        super(color,filled);
        this.height=height;
        this.width=width;
        
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
    @Override
    public double getArea(){
        return height*width;    
    }
    
}
