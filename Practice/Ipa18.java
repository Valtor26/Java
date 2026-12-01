package Practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Antenna{
    private int antennaId;
    private String antennaName;
    private String projectLead;
    private double antennaVSWR;

    public Antenna(int antennaId, String antennaName, String projectLead, double antennaVSWR) {
        this.antennaId = antennaId;
        this.antennaName = antennaName;
        this.projectLead = projectLead;
        this.antennaVSWR = antennaVSWR;
    }

    public int getAntennaId() {
        return antennaId;
    }

    public void setAntennaId(int antennaId) {
        this.antennaId = antennaId;
    }

    public String getAntennaName() {
        return antennaName;
    }

    public void setAntennaName(String antennaName) {
        this.antennaName = antennaName;
    }

    public String getProjectLead() {
        return projectLead;
    }

    public void setProjectLead(String projectLead) {
        this.projectLead = projectLead;
    }

    public double getAntennaVSWR() {
        return antennaVSWR;
    }

    public void setAntennaVSWR(double antennaVSWR) {
        this.antennaVSWR = antennaVSWR;
    }
}

public class Ipa18 {
    public static int searchAntennaByName(Antenna ant[], String antennaName){
        for(Antenna a : ant){
            if(a.getAntennaName().equalsIgnoreCase(antennaName)){
                return a.getAntennaId();
            }
        }
        return 0;
    }

    public static Antenna[] sortAntennaByVSWR(Antenna ant[],double antennaVSWR){
        ArrayList<Antenna> sortedAntennas = new ArrayList<>();

        for(Antenna a : ant){
            if(a.getAntennaVSWR() < antennaVSWR){
                sortedAntennas.add(a);
            }
        }

        sortedAntennas.sort(Comparator.comparingDouble(Antenna::getAntennaVSWR));

        return (sortedAntennas.size() != 0) ? sortedAntennas.toArray(new Antenna[0]) : null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Antenna ant[] = new Antenna[4];

        for(int i=0;i<4;i++){
            int antennaId = sc.nextInt(); sc.nextLine();
            String antennaName = sc.nextLine();
            String projectLead = sc.nextLine();
            double antennaVSWR = sc.nextDouble(); sc.nextLine();

            ant[i] = new Antenna(antennaId, antennaName, projectLead, antennaVSWR);
        }

        String searchAntennaName = sc.nextLine();
        double searchAntennaVSWR = sc.nextDouble(); sc.nextLine();

        int ans1 = searchAntennaByName(ant, searchAntennaName);

        if(ans1 != 0){
            System.out.println(ans1);
        } else{
            System.out.println("There is no antenna with the given parameter");
        }

        Antenna ans2[] = sortAntennaByVSWR(ant, searchAntennaVSWR);

        if(ans2 != null){
            for(Antenna a : ans2){
                System.out.println(a.getProjectLead());
            }
        } else{
            System.out.println("No Antenna found");
        }

        sc.close();
    }
}
