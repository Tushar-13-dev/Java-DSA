public class SearchInsertPosition {

    public static void main(String[] args) {
        int[] nums = {1,3,5,6};
        int target = 2;

        int ans = insertSearch(nums,0,nums.length-1, target);
        System.out.println(ans);
    }

    static int insertSearch(int[]nums, int start, int end, int target){

       if(start>end){

           return start;
       }

       int mid = start+(end-start)/2;

       if(nums[mid] == target){

           return mid;
       }

       if(nums[mid]<target){

           return insertSearch(nums, mid+1, end, target);
       }

       else{

           return insertSearch(nums, start, mid-1, target);
       }

    }
}
