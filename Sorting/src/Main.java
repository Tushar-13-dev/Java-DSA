import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[]arr= {879,-1, 56,67,568,4572,-708,};
        selectionsort(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void selectionsort(int[]arr){

        for (int i = 0; i < arr.length ; i++) {

            int last = arr.length-1-i;
            int start = 0;

            int max = findMaxIndex(arr,start,last);

            swap(arr, max,last);


        }



    }

    static int findMaxIndex(int[]arr, int start, int last){

        int max =start;

        for (int i = start; i <=last ; i++) {

            if (arr[i]>arr[max]){

                max = i;
            }

        }
        return max;

    }


    static void swap(int[]arr,int first,int second){

        int temp = arr[first];
        arr[first]=  arr[second];
        arr[second]= temp;






    }

}