package Practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Student{
    private int rollNo;
    private String name;
    private String subject;
    private char grade;
    private String date;

    public Student(int rollNo, String name, String subject, char grade, String date) {
        this.rollNo = rollNo;
        this.name = name;
        this.subject = subject;
        this.grade = grade;
        this.date = date;
    }
    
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
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public char getGrade() {
        return grade;
    }
    public void setGrade(char grade) {
        this.grade = grade;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
}

public class Ipa17 {
    public static Student[] findStudentByGradeAndMonth(Student studs[], char grade, int month){
        ArrayList<Student> st = new ArrayList<>();

        for(Student s : studs){
            String m[] = s.getDate().split("/");
            if(s.getGrade() == grade && Integer.parseInt(m[1]) == month){
                st.add(s);
            }
        }

        st.sort(Comparator.comparingInt(Student::getRollNo));

        return (st.size()>0) ? st.toArray(new Student[0]) : null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Student studs[] = new Student[4];

        for(int i=0;i<4;i++){
            int rollNo = sc.nextInt(); sc.nextLine();
            String name = sc.nextLine();
            String subject = sc.nextLine();
            char grade = sc.nextLine().charAt(0);
            String date = sc.nextLine();

            studs[i] = new Student(rollNo, name, subject, grade, date);
        }

        char searchGrade = sc.nextLine().charAt(0);
        int searchMonth = sc.nextInt(); sc.nextLine();

        Student sts[] = findStudentByGradeAndMonth(studs, searchGrade, searchMonth);

        if(sts != null){
            for(Student s : sts){
                System.out.println(s.getName());
                System.out.println(s.getSubject());
            }
        } else{
            System.out.println("No students found");
        }
        
        if(sts.length != 0){
            System.out.println(sts.length);
        }

        sc.close();
    }
}
