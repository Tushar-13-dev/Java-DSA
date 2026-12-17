public class LargestElement {

    public static void main(String[] args) {
        int[]arr = {2,16,78,99,2};

        checkLargest(arr);
    }

    static void checkLargest(int[]arr){

        int largest =0;

        for (int i = 0; i < arr.length-1 ; i++) {

            if(arr[i]>largest){

                largest= arr[i];
            }

        }
        System.out.println(largest);



    }
}
