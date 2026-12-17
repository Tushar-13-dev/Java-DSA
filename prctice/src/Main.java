class Student {
    int rollNo;
    String Name;

    void Display() {
        System.out.println("the rollNo of student is : " + rollNo + "The name of student is : " + Name);
    }
}
public class Main{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.rollNo = 101;
        s1.Name = "Tushar";
        s1.Display();
    }
}