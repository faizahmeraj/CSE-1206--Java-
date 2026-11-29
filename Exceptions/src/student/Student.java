/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

/**
 *
 * @author ehsan
 */
public class Student {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) throws Invalid{
        validName(name);
        this.name = name;
    }
    public void validName(String name) throws Invalid{
    if(name.contains("@")){
        throw new Invalid(name);
    }
    
    }
}
