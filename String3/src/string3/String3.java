package string3;

import java.util.Scanner;

public class String3 {
    public static String format(String s) {
        String [] arr=s.split(" ");
        for(int i=0;i<arr.length;i++){
            if((i+1)%2==1){
               arr[i]=arr[i].toUpperCase();
            
        }
            else{
            arr[i]=arr[i].toLowerCase();
            
            }
               
    }
        String result="";
        for(int i=0;i<arr.length;i++){
        result=result+arr[i]+" ";
        }
        return result;
    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Sentence: ");
        String s = sc.nextLine();
        
        String result = String3.format(s);
        
        System.out.println(result);
    }
    
}
