package com.mycompany.mavenproject51;
import java.util.Scanner;
class Movie{
    private String movieTitle;
    private String director;
    private double rating;

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public Movie() {
        movieTitle = "";
        director = "";
        rating = 0;
    }
     public void updateRating(double newRating) {
        rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
    
}
public class Mavenproject51 {

    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        System.out.print("Enter number of movies: ");
        int n = in.nextInt();
        Movie[] movies = new Movie[n];
        
        for (int i = 0; i < n; i++) {
            System.out.println("Movie " + (i + 1));
            System.out.print("Enter movie title: ");
            String title = in.nextLine();
            System.out.print("Enter director: ");
            String director = in.nextLine();
            System.out.print("Enter rating: ");
            double rating = in.nextDouble();
            movies[i] = new Movie(title, director, rating);
        }
        if (n > 0) {
            movies[0].updateRating(9.0);
        }
        
        for (int i = 0; i < n; i++) {
            System.out.println("Title: " + movies[i].getMovieTitle());
            System.out.println("Director: " + movies[i].getDirector());
            System.out.println("Rating: " + movies[i].getRating());

            if (movies[i].isRecommended()) {
                System.out.println("Recommended");
            } 
            else {
                System.out.println(" Not Recommended");
            }

        }
    }
}
