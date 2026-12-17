import java.lang.reflect.Array;
import java.util.Arrays;

public class SelectionSortUsingRecursion {

    public static void main(String[] args) {
        int[]arr = {5,4,3,2,1};

        selectionSort(arr, 0, arr.length-1, 0);

        System.out.println(Arrays.toString(arr));

    }

    static void selectionSort(int[]arr, int start, int end, int max){

        if (end==0){

            return;
        }

        if (start<=end){


            if (arr[start] > arr[max]){

                selectionSort(arr, start+1, end, start);

            }
            else {

               selectionSort(arr, start+1, end, max);

            }
        } else {

            int temp = arr[max];
            arr[max] = arr[end];
            arr[end] = temp;
        }




    }
}
