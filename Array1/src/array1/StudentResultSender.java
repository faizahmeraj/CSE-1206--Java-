/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package array1;

/**
 *
 * @author ehsan
 */
public class StudentResultSender {
    public void sendMessage(Student s,ISender is){
        is.send(s.getResult());
       
    }
}
