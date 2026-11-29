/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gamedemo;
import java.util.Scanner;
/**
 *
 * @author ehsan
 */
public class GameDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        System.out.println("player name");
        String playerName=sc.nextLine();
        System.out.println("player Health");
        int playerHealth=sc.nextInt();
        System.out.println("threshold");
        int lifeThreshold=sc.nextInt();
        
        Player p=new Player(playerName,playerHealth);
        LevelManager l=new LevelManager(lifeThreshold);
        l.checkPlayer(p);
    }
    
}
