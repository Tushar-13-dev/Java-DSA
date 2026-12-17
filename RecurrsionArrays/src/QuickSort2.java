import java.util.Arrays;


public class QuickSort2 {
    public static void main(String[] args) {

        int[]arr= {12,3,455,-1,-10,88,10,22,35,678};

        sort(arr, 0, arr.length-1);

        System.out.println(Arrays.toString(arr));

    }

    static void sort(int[]arr, int low, int high){

        if (low>=high){

            return;
        }

        int start = low;
        int end = high;

        int mid = start+ (end - start)/2;

        int pivot = arr[mid];


        while(start<=end){



            while(arr[start]<pivot){


                start++;
            }


            while(arr[end]>pivot){

                end--;
            }



            if (start<=end){


                int temp = arr[start];
                arr[start] = arr[end];
                arr[end]= temp;

                start++;
                end--;
            }
        }

        sort(arr,low, end);
        sort(arr, start, high);





    }
}
