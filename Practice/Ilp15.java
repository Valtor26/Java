package Practice;

import java.util.ArrayList;
import java.util.Scanner;

class Phone{
    private int phoneId;
    private String os;
    private String brand;
    private int price;

    public Phone(int phoneId, String os, String brand, int price){
        this.phoneId = phoneId;
        this.os = os;
        this.brand = brand;
        this.price = price;
    }

    public int getPhoneId(){
        return phoneId;
    }

    public void setPhoneId(int phoneId){
        this.phoneId = phoneId;
    }

    public String getOs(){
        return os;
    }

    public void setOs(String os){
        this.os = os;
    }

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price = price;
    }
}

public class Ilp15 {
    public static int findPriceForGivenBrand(Phone pn[],String brand){
        int priceSum = 0;

        for(Phone p : pn){
            if(p.getBrand().equalsIgnoreCase(brand)){
                priceSum += p.getPrice();
            }
        }

        return priceSum == 0 ? 0 : priceSum;
    }

    public static Phone getPhoneIdBasedOnOs(String os, Phone pn[]){

        for(Phone p : pn){
            if(p.getOs().equalsIgnoreCase(os) && p.getPrice() >= 50000){
                return p;
            } 
        }

        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Phone pn[] = new Phone[4];

        for(int i=0;i<4;i++){
            int phoneId = sc.nextInt(); sc.nextLine();
            String os = sc.nextLine();
            String brand = sc.nextLine();
            int price = sc.nextInt(); sc.nextLine();

            pn[i] = new Phone(phoneId, os, brand, price);
        }

        String searchBrand = sc.nextLine();
        String searchOs = sc.nextLine();

        int ans1 = findPriceForGivenBrand(pn, searchBrand);

        if(ans1 != 0){
            System.out.println(ans1);
        } else{
            System.out.println("The given Brand is not available");
        }

        Phone ans2 = getPhoneIdBasedOnOs(searchOs, pn);

        if(ans2 != null){
            System.out.println(ans2.getPhoneId());
        } else{
            System.out.println("No phones are available with specified os and price range");
        }

        sc.close();
    }
}
