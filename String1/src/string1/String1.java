
package string1;
import java.util.Scanner;

public class String1 {
    public static String insertdas(String s,int n){
        String result="";
        for(int i=0;i<s.length();i++){
            result+=s.charAt(i);
            if((i+1)%n==0 && i!=s.length()-1){
                result+="-";
                
            }
        
        }
            return result;
    
    }
   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("s:");
        String s=sc.nextLine();
        System.out.println("n:");
        int n=sc.nextInt();
        String result=String1.insertdas(s, n);
        System.out.println(result);
    }
    
}
