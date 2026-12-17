import java.util.Scanner;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] num = new int [4];
        int sum = 0;
        System.out.print("Enter the four number : ");

        for (int i = 0; i <num.length ; i++) {
            num[i] = sc.nextInt();

        }

        for (int i = 0; i <num.length ; i++) {
             sum = sum+num[i];
            System.out.println("The sum of four number is : " + sum);
        }
    }
}
