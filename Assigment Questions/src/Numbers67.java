import java.util.Scanner;
public class Numbers67 {
    static void checkEvenOdd(int num){
        if(num%2==0){
            System.out.println("The number is even number" + num);
        }
        else {
            System.out.println("The Number is Odd Number" + num);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Number");
        int n = scanner.nextInt();
        checkEvenOdd(n);
}





}
