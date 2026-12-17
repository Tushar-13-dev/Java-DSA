import java.util.Scanner;
public class Voating {
    static void Eligible(int age){
        if(age>=18){
            System.out.println("Your Eligible to Vote");

        } else {
            System.out.println("Your Under Age");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pleas Enter your Age");
        int a = sc.nextInt();
        Eligible(a);
    }
}
