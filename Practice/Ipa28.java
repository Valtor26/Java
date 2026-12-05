package Practice;

import java.util.Scanner;

class Team{
    public Team(int tId, String tName, String tCountry, int tRun) {
        this.tId = tId;
        this.tName = tName;
        this.tCountry = tCountry;
        this.tRun = tRun;
    }
    private int tId;
    private String tName;
    private String tCountry;
    private int tRun;
    public int gettId() {
        return tId;
    }
    public String gettName() {
        return tName;
    }
    public String gettCountry() {
        return tCountry;
    }
    public int gettRun() {
        return tRun;
    }
    public void settId(int tId) {
        this.tId = tId;
    }
    public void settName(String tName) {
        this.tName = tName;
    }
    public void settCountry(String tCountry) {
        this.tCountry = tCountry;
    }
    public void settRun(int tRun) {
        this.tRun = tRun;
    }
}

public class Ipa28 {
    public static Team findPlayer(Team tm[], int run, String country){
        for(Team t : tm){
            if(t.gettCountry().equalsIgnoreCase(country) && t.gettRun() > run){
                return t;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); sc.nextLine();
        Team tm[] = new Team[n];

        for(int i=0;i<n;i++){
            int tId = sc.nextInt(); sc.nextLine();
            String tName = sc.nextLine();
            String tCountry = sc.nextLine();
            int tRun = sc.nextInt(); sc.nextLine();

            tm[i] = new Team(tId, tName, tCountry, tRun);
        }

        int searchRun = sc.nextInt(); sc.nextLine();
        String searchCountry = sc.nextLine();

        Team ans = findPlayer(tm, searchRun, searchCountry);

        if(ans != null){
            System.out.println(ans.gettId());
            System.out.println(ans.gettName());
            System.out.println(ans.gettCountry());
            System.out.println(ans.gettRun());
        } else{
            System.out.println("No team is found from the given country and run");
        }

        sc.close();
    }
}