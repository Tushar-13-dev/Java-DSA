import java.util.Arrays;

public class ifSorted {

    public static void main(String[] args) {


       int[]arr={24,26,66,68,21,33};

      swap(arr,1,5);

        System.out.println(Arrays.toString(arr));


    }


     static void  swap(int[]arr, int index1, int index2){



            int temp = arr[index1];
           arr[index1]= arr[index2];
           arr[index2]= temp;





    }

}
