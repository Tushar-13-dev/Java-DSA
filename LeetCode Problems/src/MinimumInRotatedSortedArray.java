public class MinimumInRotatedSortedArray {

    public static void main(String[] args) {

        int[] nums = {3,4,5,0,1,2};

        int ans = minimum(nums ,0, nums.length-1);
        System.out.println(ans);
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
