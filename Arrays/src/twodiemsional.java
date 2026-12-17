import java.util.Arrays;
import java.util.Scanner;
public class twodiemsional {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        int[][] arr = new int[3][3];
//        for (int row = 0; row <arr.length ; row++) {
//            for (int column = 0; column <arr[row].length ; column++) {
//                System.out.println(arr[row][column]+ "");
//
//
//                arr[3][3] = in.nextInt();
//            }
//
//
//        }
//        int[][] arr = new int[3][3];
//        arr[3][3] = in.nextInt();
//        for (int[] a:arr){
//            System.out.println(Arrays.toString(a));
        int[][] arr = {
            {1,2,3,4,},
            {5,6},
            {7,8,9},
        };
        for (int row = 0; row < arr.length ; row++) {
            for (int col = 0; col <arr[row].length ; col++) {

                System.out.print(arr[row][col] + " ");
            }

            System.out.println();
        }


    }
}
