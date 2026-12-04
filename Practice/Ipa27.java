package Practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Sim{
    public Sim(int id, String company, int balance, double ratePerSecond, String circle) {
        this.id = id;
        this.company = company;
        this.balance = balance;
        this.ratePerSecond = ratePerSecond;
        this.circle = circle;
    }
    private int id;
    private String company;
    private int balance;
    private double ratePerSecond;
    private String circle;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }
    public int getBalance() {
        return balance;
    }
    public void setBalance(int balance) {
        this.balance = balance;
    }
    public double getRatePerSecond() {
        return ratePerSecond;
    }
    public void setRatePerSecond(double ratePerSecond) {
        this.ratePerSecond = ratePerSecond;
    }
    public String getCircle() {
        return circle;
    }
    public void setCircle(String circle) {
        this.circle = circle;
    }
}

public class Ipa27 {
    public static Sim[] matchAndSort(Sim sm[], String searchCircle, double searchRate){
        ArrayList<Sim> arr = new ArrayList<>();

        for(Sim s : sm){
            if(s.getCircle().equalsIgnoreCase(searchCircle) && s.getRatePerSecond() < searchRate){
                arr.add(s);
            }
        }

        if(arr.isEmpty()) return null;

        arr.sort(Comparator.comparingDouble(Sim::getBalance).reversed());

        return arr.toArray(new Sim[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Sim sm[] = new Sim[4];

        for(int i=0;i<4;i++){
            int id = sc.nextInt(); sc.nextLine();
            String company = sc.nextLine();
            int balance = sc.nextInt(); sc.nextLine();
            double ratePerSecond = sc.nextDouble(); sc.nextLine();
            String circle = sc.nextLine();

            sm[i] = new Sim(id, company, balance, ratePerSecond, circle);
        }
        
        String searchCircle = sc.nextLine();
        double searchRate = sc.nextDouble(); sc.nextLine();

        Sim ans[] = matchAndSort(sm, searchCircle, searchRate);

        if(ans != null){
            for(Sim s : ans){
                System.out.println(s.getId());
            }
        } else{
            System.out.println("No sims with given parameters");
        }

        sc.close();
    }
}