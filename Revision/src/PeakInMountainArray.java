public class PeakInMountainArray {

    public static void main(String[] args) {

        int[]arr = {1,3,5,7,6,4,2};

        int ans = peak(arr);
        System.out.println(ans);
    }

    static int peak(int[]arr){

        int start =0;
        int end = arr.length-1;

        while (start<=end){

            int mid = start + (end - start)/2;


            if(arr[mid]<arr[mid+1]){

//                this means we are in ascending part of Array

                start= mid+1;

            }

            else {
//                 decreasing part of Array
                end = mid-1;
            }


        }

        return start;


    }
}
