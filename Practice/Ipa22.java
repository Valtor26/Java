package Practice;

import java.util.ArrayList;
import java.util.Scanner;

class Associate{
    private int id;
    private String name;
    private String technology;
    private int experienceInYears;

    public Associate(int id, String name, String technology, int experienceInYears){
        this.id = id;
        this.name = name;
        this.technology = technology;
        this.experienceInYears = experienceInYears;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getTechnology(){
        return technology;
    }

    public void setTechnology(String technology){
        this.technology = technology;
    }

    public int getExperienceInYears(){
        return experienceInYears;
    }

    public void setExperienceInYears(int experienceInYears){
        this.experienceInYears = experienceInYears;
    }
}

public class Ipa22 {
    public static Associate[] associatesForGivenTechnology(Associate assoc[], String technology){
        ArrayList<Associate> assocWithCond = new ArrayList<>();

        for(Associate a : assoc){
            if(a.getTechnology().equalsIgnoreCase(technology) && ((a.getExperienceInYears()%5) == 0)){
                assocWithCond.add(a);
            }
        }

        if(assocWithCond.isEmpty()) return null;

        return assocWithCond.toArray(new Associate[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Associate assoc[] = new Associate[5];

        for(int i=0;i<5;i++){
            int id = sc.nextInt(); sc.nextLine();
            String name = sc.nextLine();
            String technology = sc.nextLine();
            int experienceInYears = sc.nextInt(); sc.nextLine();

            assoc[i] = new Associate(id, name, technology, experienceInYears);
        }

        String searchTechnology = sc.nextLine();

        Associate ans[] = associatesForGivenTechnology(assoc, searchTechnology);

        if(ans != null){
            for(Associate a : ans){
                System.out.println(a.getId());
            }
        } else{
            System.out.println("No associates with given technology");
        }

        sc.close();
    }
}
