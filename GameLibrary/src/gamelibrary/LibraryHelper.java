/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamelibrary;

/**
 *
 * @author ehsan
 */
public class LibraryHelper {
    public static String[] fill(Game[] games,double rate){
    int count=0;
    for(Game g:games){
    if(g.getRating()>rate){
        count++;
    }
    }
    String []result=new String[count];
    int index=0;
    for(Game g:games){
    if(g.getRating()>rate){
        result[index++]=g.getTitle();
    }
    }
    return result;
}
    public static void printAll(Game[]games){
    for(Game g:games){
    g.printD();
    }
    }
}