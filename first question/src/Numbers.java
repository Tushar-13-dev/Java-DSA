import java .util.Scanner;
public class Numbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Pleas Enter First Number : ");
        int Number1 = scanner.nextInt();
        System.out.print("Pleas Enter Second Number : ");
        int number2 = scanner.nextInt();
        if(Number1 > number2){
            System.out.println("the Largest number is " + Number1);

        } else if (number2 > Number1 ){
            System.out.println("The largest Number Is " + number2);
        }
    }
}
