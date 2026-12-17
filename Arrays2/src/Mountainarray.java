public class Mountainarray {

    public static void main(String[] args) {


        int[]arr ={2,4,6,8,7,5,3,2,};

       int ans = peak(arr);
        System.out.println(ans);
    }

    static int peak(int[]arr){

        int start = 0;
        int end = arr.length-1;

        while(start<end){

            int mid = start+(end-start)/2;


            if(arr[mid]>arr[mid+1]){

                //your in descending part of array which means mid is potential ans

                end =mid;
            }
            else if (arr[mid]<arr[mid+1]) {

                //This means your in ascending part of array which means ans can be prresent further.

                start = mid+1;

            }


        }

        return start;
    }
}
