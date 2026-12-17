import java.util.Scanner;
public class TwoMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Eneter the first Number :");
        int num1 = sc.nextInt();

        System.out.print("Enter the second Number : ");
        int num2 = sc.nextInt();

        System.out.print("Enetr the thirsd number : ");
         int num3 = sc.nextInt();

        System.out.println("The maximum of three number is : " +max(num1, num2, num3));

        System.out.println("The minimum of three number is" + min(num1, num2,num3));

    }
    static int max(int num1, int num2, int num3){
        int max = num1;
        if(num2> max){
            max = num2;
        }
        if(num3> max){
            max = num3;
        }
        return max;

    }
    static int min(int num1, int num2, int num3){
        int min = num1;
        if(num2<min){
            min = num2;
        }
        if(num3<min){
            min = num3;
        }
        return min;
    }
}
