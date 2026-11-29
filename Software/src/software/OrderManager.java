/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package software;

/**
 *
 * @author ehsan
 */
public class OrderManager {
    public Dsoftware software;
    
    public OrderManager(Dsoftware software){
        this.software = software;
    }
    
    public void confirmPurchase(String o){
        System.out.println("Purchase confirmed for order o:" + o);
        
        software.Service(o);
    }
}
