package Practice;

import java.util.*;

class Institution{
    public Institution(int institutionId, String institutionName, int noOfStudentsPlaced, int noOfStudentsCleared,
            String location) {
        this.institutionId = institutionId;
        this.institutionName = institutionName;
        this.noOfStudentsPlaced = noOfStudentsPlaced;
        this.noOfStudentsCleared = noOfStudentsCleared;
        this.location = location;
    }

    private int institutionId;
    private String institutionName;
    private int noOfStudentsPlaced;
    private int noOfStudentsCleared;
    private String location;
    private String grade;

    public int getInstitutionId() {
        return institutionId;
    }
    public void setInstitutionId(int institutionId) {
        this.institutionId = institutionId;
    }
    public String getInstitutionName() {
        return institutionName;
    }
    public void setInstitutionName(String institutionName) {
        this.institutionName = institutionName;
    }
    public int getNoOfStudentsPlaced() {
        return noOfStudentsPlaced;
    }
    public void setNoOfStudentsPlaced(int noOfStudentsPlaced) {
        this.noOfStudentsPlaced = noOfStudentsPlaced;
    }
    public int getNoOfStudentsCleared() {
        return noOfStudentsCleared;
    }
    public void setNoOfStudentsCleared(int noOfStudentsCleared) {
        this.noOfStudentsCleared = noOfStudentsCleared;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }    
}

public class Ipa23 {
    public static int findNumClearedByLoc(Institution inst[],String location){
        int sumOfCleared = 0;

        for(Institution i : inst){
            if(i.getLocation().equalsIgnoreCase(location)){
                sumOfCleared += i.getNoOfStudentsCleared();
            }
        }

        return sumOfCleared;
    }

    public static Institution updateInstitutionGrade(String institutionName, Institution inst[]){
        for(Institution i : inst){
            if(i.getInstitutionName().equalsIgnoreCase(institutionName)){
                int rating = ((i.getNoOfStudentsPlaced() * 100)/i.getNoOfStudentsCleared());
                if(rating >= 80) {
                    i.setGrade("A");
                } else{
                    i.setGrade("B");
                }
                return i;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Institution inst[] = new Institution[4];

        for(int i=0;i<4;i++){
            int institutionId = sc.nextInt(); sc.nextLine();
            String institutionName = sc.nextLine();
            int noOfStudentsPlaced = sc.nextInt(); sc.nextLine();
            int noOfStudentsCleared = sc.nextInt(); sc.nextLine();
            String location = sc.nextLine();

            inst[i] = new Institution(institutionId, institutionName, noOfStudentsPlaced, noOfStudentsCleared, location);
        }

        String searchLocation = sc.nextLine();
        String searchInstitutionName = sc.nextLine();

        int ans1 = findNumClearedByLoc(inst, searchLocation);

        if(ans1 != 0){
            System.out.println(ans1);
        } else{
            System.out.println("There are no cleared students in this particular location");
        }

        Institution ans2 = updateInstitutionGrade(searchInstitutionName, inst);

        if(ans2 != null){
            System.out.println(ans2.getInstitutionName() + "::" + ans2.getGrade());
        } else{
            System.out.println("No Institute is available with the specified name");
        }

        sc.close();
    }
}
