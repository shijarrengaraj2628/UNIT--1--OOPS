import java.util.*;
import java.io.*;

class StudentInfoManager {
    int id;
    String name;
    int age;
    String department;

    StudentInfoManager(int id, String name, int age, String department) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
    }

    void displayStudentDetails() {
        System.out.println("Student Details:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int id;
        String name;
        int age;
        String department;

        System.out.println("Enter the student ID:");
        id = s.nextInt();
        s.nextLine();

        System.out.println("Enter the student name:");
        name = s.nextLine();

        System.out.println("Enter the age:");
        age = s.nextInt();
        s.nextLine();

        System.out.println("Enter the department:");
        department = s.nextLine();

        StudentInfoManager s1 = new StudentInfoManager(id, name, age, department);
        s1.displayStudentDetails();
    }
}