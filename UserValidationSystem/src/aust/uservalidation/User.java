/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aust.uservalidation;

/**
 *
 * @author ehsan
 */





public class User {
    private String username;
    private int id;

    public User(String username, int id) throws InvalidNameException,InvalidIdException{
        setUsername(username);
        setId(id);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) throws InvalidNameException{
        if(username==null || username.trim().isEmpty()){
            throw new InvalidNameException(username);
        }
        String [] nameParts=username.split(" ");
        for(String part:nameParts){
            if(part.length()>0 && !Character.isUpperCase(part.charAt(0))){
                throw new InvalidNameException(username);
            }
        }
        this.username = username;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) throws InvalidIdException{
        String ids=String.valueOf(id);
        if(!ids.startsWith("73")){
            throw new InvalidIdException(id);
        }
        this.id = id;
    }
    
}
