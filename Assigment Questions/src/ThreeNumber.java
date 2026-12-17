import java.util.Scanner;
public class ThreeNumber{
    static void max(int a, int b, int c){
        int max = a;
        if(b>max){
             max = b;
            if(c>max){
                 max = c;
            }
            System.out.println("The maximum of three number is " + max);
        }
    }
    static void mini(int a, int b, int c){
        int mini = a;
        if(b<mini){
            mini=b;
            if(c<mini){
                mini = c;
            }
        }
        System.out.println("The mininmum of three number is " + mini);
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        int x = scanner.nextInt();
        System.out.println("Enter the second number");
        int y = scanner.nextInt();
        System.out.println("Enter the third number");
        int z = scanner.nextInt();
        max(x,y,z);
        mini(x,y,z);
    }
}