public class secondlargest {
    public static void main(String[] args) {

        int[]arr={23,13,43,89,76,77,100};

        secondBiggest(arr);
    }

    static void secondBiggest(int[]arr){

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length ; i++) {

            if(arr[i]>max1){

                max2= max1;
                max1 =arr[i];
            }
            else if (arr[i]>max2 && max1!=arr[i]) {

                max2 = arr[i];

            }

        }

        System.out.println("the largets element in array is :  " + max1);
        System.out.println("the second largest elemnt in array is :  " + max2);


    }
}
