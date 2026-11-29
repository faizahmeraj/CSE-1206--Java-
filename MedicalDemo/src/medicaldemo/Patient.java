/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medicaldemo;

/**
 *
 * @author ehsan
 */
public class Patient {
    private String name;
    private double bodyTemp;
    private int duration;       

public Patient(){
}
public Patient(String name,double bodyTemp,int duration){
this.name=name;
this.bodyTemp=bodyTemp;
this.duration=duration;
}
public String getName(){
return name;
}
void setName(String name){
this.name=name;
}
public double getBodyTemp(){
return bodyTemp;
}
void setBodyTemp(double bodyTemp){
this.bodyTemp=bodyTemp;
}
public int getDuration(){
return duration;
}
void setDuration(int duration){
this.duration=duration;
}
public String diagnosePatient(){
if(bodyTemp>=103 && duration>7){
return "Dengue";
}
else if(bodyTemp>=100 && duration>7){
return "Common Fever";
}
else
    return "nothing";
}

}