import java.util.Scanner;
public class Integers {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int sum= 0;
        int number;
        System.out.println("Enter Integers (enter 0 to stop) : ");
        while (true){
            number = in.nextInt();
            if (number ==0){
                break;


            }
            sum+= number;


        }
        System.out.println("Sum of entered number is " +sum);
        in.close();
    }
}
