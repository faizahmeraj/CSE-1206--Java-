/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieticket;

/**
 *
 * @author ehsan
 */
public class Customer {
   private String customerName;
   private int age;
   private boolean IsSudent;       

public void setCustomerName(String customerName){
this.customerName=customerName;
}
public String getCustomerName(){
return customerName; 

}
public void setAge(int age){
this.age=age;
}
public int getAge(){
return age;
}
public void setIsSudent(boolean IsSudent){
this.IsSudent=IsSudent;

}
public boolean getIsSudent(){
return IsSudent;

}
public Customer(){


}
public Customer(String customerName,int age,boolean IsSudent){
this.customerName=customerName;
this.age=age;
this.IsSudent=IsSudent;
}
public double calculateTicketPrice(double baseTicketPrice){
if(age<=12 && IsSudent==true){
return baseTicketPrice*.8;
}
else if(age>12 && IsSudent==true){
return baseTicketPrice*1.1;
}
else
    return baseTicketPrice*1.15;
}

}