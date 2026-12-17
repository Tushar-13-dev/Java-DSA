import java.util.Arrays;

public class Reverse {

    public static void main(String[] args) {

        int[]arr = {23,45,56,33,78,67,89};

        reverse(arr);
    }

    static void reverse(int[]arr){

        int start =0;
        int end = arr.length-1;
        for (int i = 0; i < arr.length ; i++) {

            while (start<end){

                int temp = arr[start];
                arr[start]=arr[end];
                arr[end]=temp;

                start++;
                end--;
            }

        }

        System.out.println(Arrays.toString(arr));

    }
}
