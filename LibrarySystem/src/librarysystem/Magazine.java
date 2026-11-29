/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author ehsan
 */
public class Magazine extends Media {
    private double optimalLevel;
    
    // Constructor
    public Magazine(String title, double baseScore, double optimalLevel) {
        super(title, baseScore);
        this.optimalLevel = optimalLevel;
    }
    
    // Getter and Setter methods
    public double getOptimalLevel() {
        return optimalLevel;
    }
    
    public void setOptimalLevel(double optimalLevel) {
        this.optimalLevel = optimalLevel;
    }
    
    @Override
    public double getSuitable(Member member) {
        // Calculate the suitability using the formula: baseScore - |readingLevel - optimalLevel|
        // The image shows "baseScore = [readingLevel - optimalLevel]" but that seems incomplete
        // Based on typical suitability calculations, it's likely baseScore minus the absolute difference
        double difference = Math.abs(member.getReadingLevel() - optimalLevel);
        return getBaseScore() - difference;
    }
}

