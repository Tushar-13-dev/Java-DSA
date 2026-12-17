import java.util.Scanner;
public class Marks {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your Marks : ");
        int marks = in.nextInt();
        int ans= grade(marks);
    }
    static int grade(int marks){
        if(marks>=91){
            System.out.println("Your grade is AA");
        }
        else if(marks>=80){
            System.out.println("Your grade is AB");

        }
        else if(marks>=70){
            System.out.println("Your grade is BB");

        }
        else if(marks>=60){
            System.out.println("Your grade is BC");

        }
        else if(marks>=50){
            System.out.println("Your Grade is CD");

        }
        else if(marks>=40){
            System.out.println("Your grade is DD");

        }
        else{
            System.out.println(" You are Failed");
        }
        return marks;
    }
}
