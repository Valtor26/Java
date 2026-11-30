package Practice;

import java.util.Scanner;

class NavalVessel{
    private int vesselId;
    private String vesselName;
    private int noOfVoyagesPlanned;
    private int noOfVoyagesCompleted;
    private String purpose;
    public int getVesselId() {
        return vesselId;
    }

    public NavalVessel(int vesselId, String vesselName, int noOfVoyagesPlanned, int noOfVoyagesCompleted,
            String purpose) {
        this.vesselId = vesselId;
        this.vesselName = vesselName;
        this.noOfVoyagesPlanned = noOfVoyagesPlanned;
        this.noOfVoyagesCompleted = noOfVoyagesCompleted;
        this.purpose = purpose;
    }

    public void setVesselId(int vesselId) {
        this.vesselId = vesselId;
    }
    public String getVesselName() {
        return vesselName;
    }
    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }
    public int getNoOfVoyagesPlanned() {
        return noOfVoyagesPlanned;
    }
    public void setNoOfVoyagesPlanned(int noOfVoyagesPlanned) {
        this.noOfVoyagesPlanned = noOfVoyagesPlanned;
    }
    public int getNoOfVoyagesCompleted() {
        return noOfVoyagesCompleted;
    }
    public void setNoOfVoyagesCompleted(int noOfVoyagesCompleted) {
        this.noOfVoyagesCompleted = noOfVoyagesCompleted;
    }
    public String getPurpose() {
        return purpose;
    }
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
}

public class Ilp16 {
    public static int findAvgVoyagesByPct(NavalVessel nVes[], int percentage){
           int sumCal = 0;
           int cnt = 0;
           for(NavalVessel nv : nVes){
                int calPer = ((nv.getNoOfVoyagesCompleted() * 100) / nv.getNoOfVoyagesPlanned());
                if(calPer >= percentage) {
                    sumCal += nv.getNoOfVoyagesCompleted();
                    cnt += 1;
                }
           }

           if(cnt == 0) return 0;

           return sumCal/cnt;
    }

    public static NavalVessel findVesselByGrade(String purpose, NavalVessel nVes[]){
        for(NavalVessel nv : nVes){
            if(nv.getPurpose().equalsIgnoreCase(purpose)){
                int perCal = ((nv.getNoOfVoyagesCompleted() * 100)/nv.getNoOfVoyagesPlanned());
                if(perCal == 100){
                    nv.setVesselName(nv.getVesselName() + "%Star");
                } else if(perCal <= 99 && perCal >= 80){
                    nv.setVesselName(nv.getVesselName() + "%Leader");
                } else if(perCal <= 79 && perCal >= 55){
                    nv.setVesselName(nv.getVesselName() + "%Inspirer");
                } else{
                    nv.setVesselName(nv.getVesselName() + "%Striver");
                }
                return nv;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        NavalVessel nVes[] = new NavalVessel[4];

        for(int i=0;i<4;i++){
            int vesselId = sc.nextInt(); sc.nextLine();
            String vesselName = sc.nextLine();
            int noOfVoyagesPlanned = sc.nextInt(); sc.nextLine();
            int noOfVoyagesCompleted = sc.nextInt(); sc.nextLine();
            String purpose = sc.nextLine();

            nVes[i] = new NavalVessel(vesselId, vesselName, noOfVoyagesPlanned, noOfVoyagesCompleted, purpose);
        }

        int percentage = sc.nextInt(); sc.nextLine();
        String searchPurpose = sc.nextLine();

        int ans1 = findAvgVoyagesByPct(nVes, percentage);
        System.out.println(ans1);
        
        NavalVessel ans2 = findVesselByGrade(searchPurpose, nVes);
        if(ans2 != null){
            System.out.println(ans2.getVesselName());
        } else{
            System.out.println("No Naval Vessel is available with the specified purpose");
        }

        sc.close();

    }
}
