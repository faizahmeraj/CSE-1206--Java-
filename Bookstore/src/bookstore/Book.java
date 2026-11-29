/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bookstore;

/**
 *
 * @author ehsan
 */
public class Book {
    private String title ;
     private String genre;
     private int numberOfPage;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getNumberOfPage() {
        return numberOfPage;
    }

    public void setNumberOfPage(int numberOfPage) {
        this.numberOfPage = numberOfPage;
    }
   
    public Book(){}
    public Book(String title,String genre,int numberOfPage){
     this.title=title;
     this.genre=genre;
     this.numberOfPage=numberOfPage;
    }
    public String ReadingTime(){
    double readingSpeed;
    if(genre=="fiction"){
    readingSpeed=1.5;
    }
    else if(genre=="not fiction"){
    readingSpeed=2.0;
    }
    else if(genre=="comics"){
    readingSpeed=.5;
    } 
    else{
    readingSpeed=1.8;
    }
     double time=(numberOfPage*readingSpeed)/60;
     return (" time "+time+" hour ");
    }
}
