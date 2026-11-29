
package string2;
import java.util.Scanner;

public class String2 {
    public static boolean CheckEmail(String email){
        if(email.endsWith("@gmail.com") && email.length()>10){
            return true;
}
        else {
            return false;
        
    }

    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        System.out.println("Email:");
        String s=sc.nextLine();
        boolean result=String2.CheckEmail(s);
        System.out.println(result);
        
    }
    
}
