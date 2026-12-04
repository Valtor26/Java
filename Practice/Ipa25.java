package Practice;

import java.util.*;

class Movie{
    public Movie(int movieId, String director, int rating, int budget) {
        this.movieId = movieId;
        this.director = director;
        this.rating = rating;
        this.budget = budget;
    }
    private int movieId;
    private String director;
    private int rating;
    private int budget;
    public int getMovieId() {
        return movieId;
    }
    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        this.rating = rating;
    }
    public int getBudget() {
        return budget;
    }
    public void setBudget(int budget) {
        this.budget = budget;
    }
}

public class Ipa25 {
    public static int findAvgBudgetByDirector(Movie mov[], String director){
        int sumOfBudget = 0;
        int cnt = 0;
        for(Movie m : mov){
            if(m.getDirector().equalsIgnoreCase(director)){
                sumOfBudget += m.getBudget();
                cnt++;
            }
        }

        return (sumOfBudget != 0) ? (sumOfBudget/cnt) : 0;
    }

    public static Movie getMovieByRatingBudget(int rating, int budget, Movie mov[]){
        for(Movie m : mov){
            if(m.getRating() == rating && m.getBudget() == budget && (m.getBudget()%m.getRating() == 0)){
                return m;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Movie mov[] = new Movie[4];

        for(int i=0;i<4;i++){
            int movieId = sc.nextInt(); sc.nextLine();
            String director = sc.nextLine();
            int rating = sc.nextInt(); sc.nextLine();
            int budget = sc.nextInt(); sc.nextLine();

            mov[i] = new Movie(movieId, director, rating, budget);
        }

        String searchDirector = sc.nextLine();
        int searchRating = sc.nextInt(); sc.nextLine();
        int searchBudget = sc.nextInt(); sc.nextLine();

        int ans1 = findAvgBudgetByDirector(mov, searchDirector);

        if(ans1 != 0){
            System.out.println(ans1);
        } else{
            System.out.println("Sorry - The given director has not yet directed any movie");
        }

        Movie ans2 = getMovieByRatingBudget(searchRating, searchBudget, mov);

        if(ans2 != null){
            System.out.println(ans2.getMovieId());
        } else{
            System.out.println("Sorry - No movie is available with the specified rating and budget requirement");
        }

        sc.close();
    }
}
