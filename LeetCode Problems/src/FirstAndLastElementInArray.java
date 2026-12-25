import java.util.Arrays;

public class FirstAndLastElementInArray {

    public static void main(String[] args) {
        int[]nums = {1,2,3,4,5,5,5,7,8};

        int leftmost = leftMost(nums,0, nums.length-1, 5);
        int rightmost = rightMost(nums, 0, nums.length-1, 5);

        int[] result = {leftmost, rightmost};

        System.out.println(Arrays.toString(result));
    }

    static int leftMost(int[]nums, int start, int end, int target){
        int ans = -1;
        while(start<=end){

            int mid = start + (end-start)/2;

            if(nums[mid]>target){

                end = mid-1;
            } else if (nums[mid]<target) {

                start = mid+1;

            }

            else{

                ans = mid;
                end = mid-1;
            }
        }

        return ans;
    }

    static int rightMost(int[]nums,int start, int end, int target){

        int ans = -1;

        while(start<=end){

            int mid = start+(end-start)/2;

            if(nums[mid]<start){

                start = mid+1;
            } else if (nums[mid]>target) {

                end = mid-1;

            }

            else{

                ans = mid;
                start = mid+1;
            }
        }

        return ans;
    }
}
