/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;
import java.util.ArrayList;
/**
 *
 * @author ehsan
 */
public class Library {
    private static ArrayList<Media>availableMedia=new ArrayList<>();
    public static void addMedia(Media media){
        availableMedia.add(media);
        System.out.println(media.getTitle()+ "added");
    
    }

    public static ArrayList<Media> getAvailableMedia() {
        return availableMedia;
    }
    
       public Media recommendMedia(Member obj) {
        double score = availableMedia.get(0).getSuitable(obj);
        
        Media a = availableMedia.get(0);
        
        //int b = 0;
        
        for(Media m : availableMedia) {
            if(score < m.getSuitable(obj)) {
                score = m.getSuitable(obj);
                a = m;
                //b++;
            }
        }
        
        availableMedia.remove(a);
        
        return a;
                
    }
}

