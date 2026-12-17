import java.util.Scanner;
public class Vote {
    public static void main(String[] args) {

        voter(24);
    }

    static void voter(int age) {
        if (age >= 18) {
            System.out.println(" Your Eligible to vote ");
        }
        else{
            System.out.println("Your Under age, You can not vote now");
        }
    }
}
