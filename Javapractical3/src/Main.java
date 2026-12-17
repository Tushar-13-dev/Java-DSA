import java.util.*;
// Abstract class
abstract class College {
    String name;
    College(String name) {
        this.name = name;
    }
    abstract void displayDetails();
    abstract void getRoles();
    abstract void getInfo();
}
// Student class
class Student extends College {
    String course;
    Student(String name, String course) {
        super(name);
        this.course = course;
    }
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Course: " + course);
    }
    void getRoles() {
        System.out.println("Role: Attend classes and study.");
    }
    void getInfo() {
        System.out.println("Info: Student is part of the college.");
    }
}
// Faculty class
class Faculty extends College {
    String subject;
    Faculty(String name, String subject) {
        super(name);
        this.subject = subject;
    }
    void displayDetails() {
        System.out.println("Faculty Name: " + name);
        System.out.println("Subject: " + subject);
    }
    void getRoles() {
        System.out.println("Role: Teach students.");
    }
    void getInfo() {
        System.out.println("Info: Faculty is responsible for teaching.");
    }
}

// Department class
class Department extends College {
    int totalStudents;

    Department(String name, int totalStudents) {
        super(name);
        this.totalStudents = totalStudents;
    }

    void displayDetails() {
        System.out.println("Department Name: " + name);
        System.out.println("Total Students: " + totalStudents);
    }

    void getRoles() {
        System.out.println("Role: Manage academic activities.");
    }

    void getInfo() {
        System.out.println("Info: Department is part of the college structure.");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Student input ---
        System.out.println("Enter Student Name:");
        String sName = sc.nextLine();
        System.out.println("Enter Student Course:");
        String sCourse = sc.nextLine();

        Student s = new Student(sName, sCourse);
        s.displayDetails();
        s.getRoles();
        s.getInfo();

        // --- Faculty input ---
        System.out.println("Enter Faculty Name:");
        String fName = sc.nextLine();
        System.out.println("Enter Faculty Subject:");
        String fSubject = sc.nextLine();

        Faculty f = new Faculty(fName, fSubject);
        f.displayDetails();
        f.getRoles();
        f.getInfo();

        // --- Department input ---
        System.out.println("Enter Department Name:");
        String dName = sc.nextLine();
        System.out.println("Enter Total Students:");
        int dTotal = sc.nextInt();

        Department d = new Department(dName, dTotal);
        d.displayDetails();
        d.getRoles();
        d.getInfo();

        sc.close();
    }
}