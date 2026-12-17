import java.util.Scanner;
public class Multiplication {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);

        System.out.print("Enter the First Number : ");
        int num1= in.nextInt();

        System.out.print("Enter the Second Number : ");
        int num2 = in.nextInt();
        int ans = product(num1,num2);
        System.out.println("The product is : " + ans);
    }
    static int product(int num1, int num2){
        return num1*num2;
    }

}

