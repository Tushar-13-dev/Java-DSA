import java.util.Arrays;
import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] arr = {23,47,34,23 };
        System.out.println(Arrays.toString(arr));

        change(arr);
        System.out.println(Arrays.toString(arr));


    }
    static void change(int[] arr){
         arr [1] = 33;
    }

}
