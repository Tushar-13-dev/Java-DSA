class College {
    String collegeName;
    String location;

    // Parameterized constructor
    College(String collegeName, String location) {
        this.collegeName = collegeName;
        this.location = location;
    }

    void displayCollegeInfo() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Location: " + location);
    }
}

// Single Inheritance Example
class Student extends College {
    String studentName;
    int rollNo;

    Student(String collegeName, String location, String studentName, int rollNo) {
        super(collegeName, location);
        this.studentName = studentName;
        this.rollNo = rollNo;
    }

    void displayStudent() {
        displayCollegeInfo();
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll No: " + rollNo);
    }
}

// Hierarchical Inheritance Example
class Faculty extends College {
    String facultyName;
    String subject;

    Faculty(String collegeName, String location, String facultyName, String subject) {
        super(collegeName, location);
        this.facultyName = facultyName;
        this.subject = subject;
    }

    void displayFaculty() {
        displayCollegeInfo();
        System.out.println("Faculty Name: " + facultyName);
        System.out.println("Subject: " + subject);
    }
}

class Department extends College {
    String deptName;

    Department(String collegeName, String location, String deptName) {
        super(collegeName, location);
        this.deptName = deptName;
    }

    void displayDepartment() {
        displayCollegeInfo();
        System.out.println("Department Name: " + deptName);
    }
}

// Multiple Inheritance via Interfaces
interface Activities {
    void showActivity();
}

class SportsStudent extends Student implements Activities {
    String sport;

    SportsStudent(String collegeName, String location, String studentName, int rollNo, String sport) {
        super(collegeName, location, studentName, rollNo);
        this.sport = sport;
    }

    public void showActivity() {
        System.out.println("Sport Activity: " + sport);
    }

    void displaySportsStudent() {
        displayStudent();
        showActivity();
    }
}

// Multilevel Inheritance Example
class HeadOfDepartment extends Department {
    String hodName;

    HeadOfDepartment(String collegeName, String location, String deptName, String hodName) {
        super(collegeName, location, deptName);
        this.hodName = hodName;
    }

    void displayHOD() {
        displayDepartment();
        System.out.println("Head of Department: " + hodName);
    }
}

// Main Class
 class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("----- Single Inheritance -----");
        Student s = new Student("SB Jain College", "Nagpur", "Sunidhi", 107);
        s.displayStudent();

        System.out.println("\n----- Hierarchical Inheritance -----");
        Faculty f = new Faculty("SB Jain College", "Nagpur", "Tehzeeb Khan ", "Java Programming");
        f.displayFaculty();

        Department d = new Department("SB Jain College", "Nagpur", "Computer Science");
        d.displayDepartment();

        System.out.println("\n----- Multiple Inheritance (Using Interface) -----");
        SportsStudent ss = new SportsStudent("SB Jain College", "Nagpur", "Sunidhi", 107, "badminton");
        ss.displaySportsStudent();

        System.out.println("\n----- Multilevel Inheritance -----");
        HeadOfDepartment hod = new HeadOfDepartment("SB Jain College", "Nagpur", "Computer Science", "Dr Gahane");
        hod.displayHOD();
    }
}