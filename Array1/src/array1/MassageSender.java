/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package array1;

/**
 *
 * @author ehsan
 */
public class MassageSender implements ISender{

    @Override
    public void send(String massage) {
        System.out.println("Sending a massage"+massage);
    }
    
}
