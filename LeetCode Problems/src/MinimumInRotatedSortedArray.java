public class MinimumInRotatedSortedArray {

    public static void main(String[] args) {

        int[] nums = {};
    }

    static int minimum(int[]nums, int start, int end){

        if(start>=end){

            return nums[start];
        }

        int mid = start+(end-start)/2;

        if(nums[mid]> nums[end]){

            return minimum(nums, mid+1, end);
        }
        else {

            return minimum(nums, start, mid);
        }
    }
}
