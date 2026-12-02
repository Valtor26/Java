package Practice;

import java.util.*;

class Fruits{
    public Fruits(int fruitId, String fruitName, int price, int rating) {
        this.fruitId = fruitId;
        this.fruitName = fruitName;
        this.price = price;
        this.rating = rating;
    }
    
    private int fruitId;
    private String fruitName;
    private int price;
    private int rating;

    public int getFruitId() {
        return fruitId;
    }
    public void setFruitId(int fruitId) {
        this.fruitId = fruitId;
    }
    public String getFruitName() {
        return fruitName;
    }
    public void setFruitName(String fruitName) {
        this.fruitName = fruitName;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        this.rating = rating;
    } 
}

public class Ipa21 {
    public static Fruits findMaximumPriceByRating(Fruits fru[], int rating){

        ArrayList<Fruits> fruitswithRating = new ArrayList<>();
        for(Fruits f : fru){
            if(f.getRating() > rating){
                fruitswithRating.add(f);
            }
        }

        if(fruitswithRating.isEmpty()) return null;

        fruitswithRating.sort(Comparator.comparingInt(Fruits::getPrice));
        

        return fruitswithRating.getLast();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fruits fru[] = new Fruits[4];

        for(int i=0;i<4;i++){
            int fruitId = sc.nextInt(); sc.nextLine();
            String fruitName = sc.nextLine();
            int price = sc.nextInt(); sc.nextLine();
            int rating = sc.nextInt(); sc.nextLine();

            fru[i] = new Fruits(fruitId, fruitName, price, rating);
        }

        int searchRating = sc.nextInt(); sc.nextLine();

        Fruits ans = findMaximumPriceByRating(fru, searchRating);

        if(ans != null){
            System.out.println(ans.getFruitId());
        } else{
            System.out.println("No such fruit");
        }
        sc.close();
    }
}
