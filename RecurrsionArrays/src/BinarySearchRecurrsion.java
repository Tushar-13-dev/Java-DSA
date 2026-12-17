public class BinarySearchRecurrsion {

    public static void main(String[] args) {
        int [] arr = {24,56,78,88,89,120};

       int ans =  search3(arr, 89, 0, arr.length);

        System.out.println(ans);
    }

    static int search3(int[]arr, int target, int start, int end ){

        if (start>end){

            return -1;
        }

           int mid = start + (end - start)/2;


           if (arr[mid]== target){

               return mid;
           }


           if (arr[mid]> target){

               return search3(arr, 89, 0,mid-1);
           }



               return search3(arr, 89, mid + 1, end);














    }
}
