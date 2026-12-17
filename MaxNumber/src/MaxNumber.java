import java.util.Scanner;
public class MaxNumber {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int d = in.nextInt();

        int max = a;
        if (b> max){
            b= max;

        }
        if ( c> b){
            c = max;

        }
        if (d>c){
            max=d;
        }
        System.out.print("the maximum number is " + max);


    }
}
