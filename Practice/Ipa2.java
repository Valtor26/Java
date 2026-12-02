package Practice;

import java.util.ArrayList;
import java.util.Scanner;

class Footwear{
    public Footwear(int footwearId, String footwearName, String footwearType, int price) {
        this.footwearId = footwearId;
        this.footwearName = footwearName;
        this.footwearType = footwearType;
        this.price = price;
    }
    private int footwearId;
    private String footwearName;
    private String footwearType;
    private int price;

    public int getFootwearId() {
        return footwearId;
    }
    public void setFootwearId(int footwearId) {
        this.footwearId = footwearId;
    }
    public String getFootwearName() {
        return footwearName;
    }
    public void setFootwearName(String footwearName) {
        this.footwearName = footwearName;
    }
    public String getFootwearType() {
        return footwearType;
    }
    public void setFootwearType(String footwearType) {
        this.footwearType = footwearType;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

}

public class Ipa2{
    public static int getCountByType(Footwear foot[],String footwearType){
        int cnt = 0;

        for(Footwear f : foot){
            if(f.getFootwearType().equalsIgnoreCase(footwearType)){
                cnt+=1;
            }
        }

        return cnt;
    }

    public static Footwear getSecondHighestPriceByBrand(Footwear foot[], String footwearName){
        ArrayList<Footwear> footName = new ArrayList<>();
        for(int i=0;i<foot.length;i++){
            if(foot[i].getFootwearName().equalsIgnoreCase(footwearName)){
                footName.add(foot[i]);
            }
        }

        if(footName.size() < 2) return null;

        Footwear firstFoot = footName.getFirst();
        Footwear secondFoot = footName.get(1);

        if(secondFoot.getPrice() > firstFoot.getPrice()){
            Footwear temp = firstFoot;
            firstFoot = secondFoot;
            secondFoot = temp;
        }

        for(int i=2;i<footName.size();i++){

            Footwear current = footName.get(i);

            if(current.getPrice() > firstFoot.getPrice()){
                secondFoot = firstFoot;
                firstFoot = current;
            }
            else if(current.getPrice() > secondFoot.getPrice() && !current.equals(firstFoot)){
                secondFoot = current;
            }
        }

        return secondFoot;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        Footwear foot[] = new Footwear[5];

        for(int i=0;i<5;i++){
            int footwearId = sc.nextInt(); sc.nextLine();
            String footwearName = sc.nextLine();
            String footwearType = sc.nextLine();
            int price = sc.nextInt(); sc.nextLine();

            foot[i] = new Footwear(footwearId, footwearName, footwearType, price);
        }

        String searchFootwearType = sc.nextLine();
        String searchFootwearName = sc.nextLine();

        int ans1 = getCountByType(foot, searchFootwearType);

        if(ans1 != 0){
            System.out.println(ans1);
        } else{
            System.out.println("Footwear not available");
        }

        Footwear ans2 = getSecondHighestPriceByBrand(foot, searchFootwearName);

        if(ans2 != null){
            System.out.println(ans2.getFootwearId());
            System.out.println(ans2.getFootwearName());
            System.out.println(ans2.getPrice());
        } else{
            System.out.println("Brand not available");
        }

        sc.close();
    }
}