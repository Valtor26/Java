package Practice;

import java.util.*;

class Player{
    public Player(int id, String name, int iccRank, int matchesPlayed, int runsScored) {
        this.id = id;
        this.name = name;
        this.iccRank = iccRank;
        this.matchesPlayed = matchesPlayed;
        this.runsScored = runsScored;
    }
    private int id;
    private String name;
    private int iccRank;
    private int matchesPlayed;
    private int runsScored;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getIccRank() {
        return iccRank;
    }
    public void setIccRank(int iccRank) {
        this.iccRank = iccRank;
    }
    public int getMatchesPlayed() {
        return matchesPlayed;
    }
    public void setMatchesPlayed(int matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
    }
    public int getRunsScored() {
        return runsScored;
    }
    public void setRunsScored(int runsScored) {
        this.runsScored = runsScored;
    }
}

public class Ipa26 {
    public static Double[] findAverageOfRuns(Player pl[], int target){
        ArrayList<Double> avgWithCondition = new ArrayList<>();

        for(Player p : pl){
            if(p.getMatchesPlayed() >= target){
                double avgRun = (double) p.getRunsScored()/p.getMatchesPlayed();
                avgWithCondition.add(avgRun);
            }
        }
        if(avgWithCondition.isEmpty()) return null;

        return avgWithCondition.toArray(new Double[0]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player pl[] = new Player[4];

        for(int i=0;i<4;i++){
            int id = sc.nextInt(); sc.nextLine();
            String name = sc.nextLine();
            int iccRank = sc.nextInt(); sc.nextLine();
            int matchesPlayed = sc.nextInt(); sc.nextLine();
            int runsScored = sc.nextInt(); sc.nextLine();

            pl[i] = new Player(id, name, iccRank, matchesPlayed, runsScored);
        }

        int target = sc.nextInt(); sc.nextLine();

        Double ans[] = findAverageOfRuns(pl, target);

        if(ans != null){
            for(Double d : ans){
                if(d >= 80 && d <= 100){
                    System.out.println("Grade A");
                } else if(d >= 50){
                    System.out.println("Grade B");
                } else{
                    System.out.println("Grade C");
                }
            }
        } else{
            System.out.println("No players with the given target");
        }

        sc.close();
    }
}
