/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedemo;

/**
 *
 * @author ehsan
 */
public class Player {
    private String playerName;
    private int playerHealth;
    public Player(String playerName,int playerHealth){
    this.playerName=playerName;
    this.playerHealth=playerHealth;
   
    }
    public String getPlayerName(){
        return playerName;    
    }
    public void setPlayerName(String playerName){
        this.playerName=playerName;
    }
    public int getPlayerHealth(){
        return playerHealth;
    }
    public void setplayerHealth(int playerHealth){
        this.playerHealth=playerHealth;
    }
    
} 
