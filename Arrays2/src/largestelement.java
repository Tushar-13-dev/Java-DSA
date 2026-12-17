public class largestelement {

    public static void main(String[] args) {


        int[]arr= {23,56,88,67,77,999,100,145,12131456};

         largest(arr);


    }

    static void largest(int[]arr){
     int largest =0;
        for (int i = 0; i < arr.length ; i++) {

            if (arr[i]>largest){

                largest = arr[i];
            }



        }

        System.out.println(largest);
    }
}
