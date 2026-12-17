import java.util.Scanner;
public class Input {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int number;
        int max= Integer.MIN_VALUE;
        System.out.print("Enter the number (enter 0 to stop) " );

        while (true){
            number = in.nextInt();
            if (number==0){
                break;

            }
            if (number >max);
            max= number;

            System.out.println("the maximum number is "+ number);
        }
    }

}
