import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {

        int[]arr= {2,15,-1,56,33,77,-10,-20};

        selection1(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void selection1(int[]arr){

        for (int i = 0; i < arr.length; i++) {

            int last = arr.length-i-1;

           int maxindex = findMax(arr,0, last);

            swap(arr,maxindex,last);

        }


    }

    static int findMax(int[]arr, int start,int last){

        int max =start;
        for (int i = start; i <=last ; i++) {



            if (arr[i]>max){

                max= i;
            }

        }

        return max;


    }

    static void swap(int[]arr,int first, int second){

        int temp = arr[first];
        arr[first]= arr[second];
        arr[second]= temp;
    }



}
