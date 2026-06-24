//write a java program to read marks of the student and display whether the student is pass or fail

import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of 6 subject od the Student: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();
        int m6 = sc.nextInt();
        int total = m1+m2+m3+m4+m5+m6;
        double avg = total/6;
        System.out.println("Toatl marks: "+total);
        System.out.println("Average: "+avg);
        if(m1<=35 || m2<=35 || m3<=35 || m4<=35 || m5<= 35 || m6<= 35) {
            System.out.println("Fail");
        }
        else if(avg > 70) {
            System.out.println("Distinction");
        }
        else if(avg > 60 && avg <= 70) {
            System.out.println("First");
        }
        else if(avg > 50 && avg <= 60) {
            System.out.println("Second");
        }
        else {
            System.out.println("Pass");
        }
        sc.close();
    }
}
