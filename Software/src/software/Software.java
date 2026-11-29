/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package software;

/**
 *
 * @author ehsan
 */
public class Software {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Dsoftware del1 = new RedXService();
        OrderManager man1 = new OrderManager(del1);
        man1.confirmPurchase("abcd");
        
        Dsoftware del2 = new SundarbanService();
        OrderManager man2 = new OrderManager(del2);
        man1.confirmPurchase("fghj");
    }
}
        
        
    
