/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uservalidationsystem;
import aust.uservalidation.InvalidIdException;
import aust.uservalidation.InvalidNameException;
import aust.uservalidation.User;
/**
 *
 * @author ehsan
 */
public class UserValidationSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InvalidNameException,InvalidIdException{
        // TODO code application logic here
        try{
            User user1=new User("FAIZAH MERAJ",73);
            System.out.println("Name:"+user1.getUsername());
            System.out.println("id:"+user1.getId());
            
        }catch(InvalidIdException | InvalidNameException e){
            System.out.println("Error: "+ e.getMessage());
        }
    }
    
}
