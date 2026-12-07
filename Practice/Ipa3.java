package Practice;

import java.util.ArrayList;
import java.util.Scanner;

class Student{
    public Student(int rollNo, String name, String branch, double score, boolean dayScholar) {
        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
        this.score = score;
        this.dayScholar = dayScholar;
    }
    private int rollNo;
    private String name;
    private String branch;
    private double score;
    private boolean dayScholar;
    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
    public double getScore() {
        return score;
    }
    public void setScore(double score) {
        this.score = score;
    }
    public boolean getDayScholar() {
        return dayScholar;
    }
    public void setDayScholar(boolean dayScholar) {
        this.dayScholar = dayScholar;
    }
}

public class Ipa3 {
    public static int findCountOfDayScholarStudents(Student studs[]){
        int cnt = 0;

        for(Student s : studs){
            if(s.getScore() > 80 && s.getDayScholar() == true){
                cnt += 1;
            }
        }
        return cnt;
    }

    public static Student findStudentWithSecondHighestScore(Student studs[]){
        ArrayList<Student> arrNonDS = new ArrayList<>();

        for(Student s : studs){
            if(s.getDayScholar() == false){
                arrNonDS.add(s);
            }
        }

        if(arrNonDS.isEmpty()) return null;

        Student firstHigh = arrNonDS.getFirst();
        Student secondHigh = arrNonDS.get(1);

        if(secondHigh.getScore() > firstHigh.getScore()){
            Student temp = firstHigh;
            firstHigh = secondHigh;
            secondHigh = temp;
        }

        for(int i=2;i<arrNonDS.size();i++){
            Student current = arrNonDS.get(i);

            if(current.getScore() > firstHigh.getScore()){
                secondHigh = firstHigh;
                firstHigh = current;
            } 
            else if(current.getScore() > secondHigh.getScore() && !current.equals(firstHigh)){
                secondHigh = current;
            }
        }
        return secondHigh;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student studs[] = new Student[4];

        for(int i=0;i<4;i++){
            int rollNo = sc.nextInt(); sc.nextLine();
            String name = sc.nextLine();
            String branch = sc.nextLine();
            double score = sc.nextDouble(); sc.nextLine();
            boolean dayScholar = sc.nextBoolean();

            studs[i] = new Student(rollNo, name, branch, score, dayScholar);
        }

        int ans1 = findCountOfDayScholarStudents(studs);
        Student ans2 = findStudentWithSecondHighestScore(studs);

        if(ans1 != 0){
            System.out.println(ans1);
        } else{
            System.out.println("There are no such dayscholar students");
        }

        if(ans2 != null){
            System.out.println(ans2.getRollNo()+"#"+ans2.getName()+"#"+ans2.getScore());
        } else{
            System.out.println("There are no student from non day scholar");
        }
    }
}
