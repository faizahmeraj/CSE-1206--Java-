/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedemo;

/**
 *
 * @author ehsan
 */
public class LevelManager {
    public LevelManager(){
     
    }
    private int lifeThreshold;
    public LevelManager(int lifeThreshold){
        this.lifeThreshold=lifeThreshold;
    }
    public int getLifeThreshold(){
        return lifeThreshold;
    }
    public void setLifeThreshold(){
        this.lifeThreshold=lifeThreshold;
    }
    public void checkPlayer(Player p){
        if(p.getPlayerHealth()<=lifeThreshold)
            System.out.println(p.getPlayerName()+" is dead");
        else
            System.out.println(p.getPlayerName()+" is alive");
        
    }
}
