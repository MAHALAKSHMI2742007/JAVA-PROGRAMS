import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int m1, m2, m3;
    int total;
    double average;
    char grade;

    Student(int rollNo, String name, int m1, int m2, int m3) {
        this.rollNo = rollNo;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;

        total = m1 + m2 + m3;
        average = total / 3.0;

        if (average >= 75) {
            grade = 'A';
        } else if (average >= 60) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }
    }

    void displayResult() {
        System.out.println("----- STUDENT RESULT ----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Subject 1   : " + m1);
        System.out.println("Subject 2   : " + m2);
        System.out.println("Subject 3   : " + m3);
        System.out.println("Total       : " + total);
        System.out.println("Average     : " + average);
        System.out.println("Grade       : " + grade);
        System.out.println("------------------------");
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks in Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Marks in Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Marks in Subject 3: ");
        int m3 = sc.nextInt();

        Student s = new Student(rollNo, name, m1, m2, m3);
        s.displayResult();

        sc.close();
    }
}