import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       int [] mrk = new int [5];
        for (int i = 0; i <mrk.length ; i++) {
            mrk[i] = sc.nextInt();
            System.out.println(mrk[i]);

        }
    }
}
