/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author ehsan
 */
public class Book extends Media{
    private double requiredLevel;

    public Book(String title,double requiredLevel, double baseScore) {
        super(title, baseScore);
        this.requiredLevel = requiredLevel;
    }

    public double getRequiredLevel() {
        return requiredLevel;
    }

    public void setRequiredLevel(double requiredLevel) {
        this.requiredLevel = requiredLevel;
    }
    
    
    
    @Override
    public double getSuitable(Member member){
        
    if(member.getReadingLevel()<requiredLevel)
        return 0;
    else
        return getBaseScore();
        
    
    }
}
