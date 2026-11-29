/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package array1;

/**
 *
 * @author ehsan
 */
public class Array1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Student s=new Student("AVG","A+");
        StudentResultSender st=new StudentResultSender();
        st.sendMessage(s,new MailSender());
    }
    
}
