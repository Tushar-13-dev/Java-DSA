public class RotatedSortedArray {

    public static void main(String[] args) {

        int [] arr= {6,7,8,1,2,3,4};

        int ans = check(arr,8,0, arr.length-1 );

        System.out.println(ans);
    }

    static int check(int[]arr, int target, int start, int end ){

        if (start>end){
            return -1;
        }

        int mid = start + (end - start)/2;

        if (arr[mid]==target){
            return mid;
        }

        if (arr[start] <= arr [mid]){

            if (target>=arr[start]&& target<=arr[mid]){

                return check(arr, target, 0, mid-1);
            }

            else {

                return check(arr, target, mid+1, end);
            }
        }

        if(target>=arr[mid] && target<=arr[end]){


            return check(arr, target, mid+1, end);
        }

        return check(arr, target, start, mid-1);







    }
}
