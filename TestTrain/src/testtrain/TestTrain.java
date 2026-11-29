/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testtrain;

/**
 *
 * @author ehsan
 */
public class TestTrain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Train t=new Train(10000,"dhaka",7000);
        System.out.println(t.getTicketPrice());
        System.out.println(t.getDistance());
        System.out.println(t.getDestination());
        System.out.println(t.getDiscount());
    }
    
}
