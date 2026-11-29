/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package playerdemo;

/**
 *
 * @author ehsan
 */
public class PlayerDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Player p=new Player("new",10,20);
        System.out.println(p.getPlayerType());
        System.out.println(p.getTotalMatches());
        System.out.println(p.getTotalScore());
        System.out.println(p.calculateFinalScore());
    }
    
}
