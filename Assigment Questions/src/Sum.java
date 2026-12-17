import java.util.Scanner;
public class Sum {
    static void Add(int a, int b){
        int sum = a+b;
        System.out.println("The sum is "+ sum);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pleas Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Pleas enter  the Second number: ");
        int b = sc.nextInt();
        Add(a,b);
    }
}
