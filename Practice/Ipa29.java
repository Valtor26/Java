package Practice;

import java.util.*;

class Account{
    public Account(int id, double balance, double interestRate) {
        this.id = id;
        this.balance = balance;
        this.interestRate = interestRate;
    }
    private int id;
    private double balance;
    private double interestRate;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}

public class Ipa29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id = sc.nextInt(); sc.nextLine();
        double baland = sc.nextDouble(); sc.nextLine();
        double interestRate = sc.nextDouble(); sc.nextLine();

        Account ac = new Account(id, baland, interestRate);

        int year = sc.nextInt(); sc.nextLine();

        double percentage = (double)((ac.getInterestRate() * 100) / year);
        double interest = (double) (percentage + ac.getInterestRate());

        System.out.format("%.3f",interest);

        sc.close();
    }
}
