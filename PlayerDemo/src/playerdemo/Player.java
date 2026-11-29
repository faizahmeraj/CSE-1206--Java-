/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package playerdemo;

/**
 *
 * @author ehsan
 */
public class Player {
    private String playerType;
    private double totalScore;
    private double totalMatches;
    
    public Player(){}
    public Player(String playerType,double totalScore,double totalMatches){
    this.playerType=playerType;
    this.totalMatches=totalMatches;
    this.totalScore=totalScore;
    
    }
    public String getPlayerType(){
    return playerType;
    }
    void setPlayerType(String playerType){
    this.playerType=playerType;
    }
    public double getTotalScore(){
    return totalScore;
    }
    void setTotalScore(double totalScore){
    this.totalScore=totalScore;
    
    }
  public double getTotalMatches(){
    return totalMatches;
    }
  void setTotalMatches(double totalMatches){
  this.totalMatches=totalMatches;
  }
  public double calculateFinalScore(){
  if(playerType=="new"){
      return totalScore/totalMatches;
  }
  else{
  return (2*totalScore*totalMatches)/(totalScore+totalMatches);
  
  
  }
      
      }
  
  
}