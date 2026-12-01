package Practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Flowers{
    public Flowers(int flowerId, String flowerName, int price, int rating, String type) {
        this.flowerId = flowerId;
        this.flowerName = flowerName;
        this.price = price;
        this.rating = rating;
        this.type = type;
    }
    private int flowerId;
    private String flowerName;
    private int price;
    private int rating;
    private String type;
    public int getFlowerId() {
        return flowerId;
    }
    public void setFlowerId(int flowerId) {
        this.flowerId = flowerId;
    }
    public String getFlowerName() {
        return flowerName;
    }
    public void setFlowerName(String flowerName) {
        this.flowerName = flowerName;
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
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    
}

public class Ipa19 {
    public static Flowers findMinPriceByType(Flowers flow[], String type){
        
        Flowers minFlower = null;

        for(Flowers fl : flow){
            if(fl.getType().equalsIgnoreCase(type) && fl.getRating() > 3){
                if(minFlower == null || fl.getPrice() < minFlower.getPrice()){
                    minFlower = fl;
                }
            }
        }

        return minFlower;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Flowers flow[] = new Flowers[4];

        for(int i=0;i<4;i++){
            int flowerId = sc.nextInt(); sc.nextLine();
            String flowerName = sc.nextLine();
            int price = sc.nextInt(); sc.nextLine();
            int rating = sc.nextInt(); sc.nextLine();
            String type = sc.nextLine();

            flow[i] = new Flowers(flowerId, flowerName, price, rating, type);
        }

        String searchType = sc.nextLine();

        Flowers ans = findMinPriceByType(flow, searchType);

        if(ans != null){
            System.out.println(ans.getFlowerId());
        } else{
            System.out.println("There is no flower with given type");
        }

        sc.close();
    }
}
