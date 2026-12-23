public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        int[]arr= {2,5,6,0,0,1,2};
        boolean ans = serach(arr,0,arr.length-1,3);

        System.out.println(ans);
    }

    static boolean serach(int[]nums, int start, int end, int target){


        if(start>end){

            return false;
        }

        int mid = start+(end-start)/2;

        if(nums[mid] == target){

            return true;
        }

        if(nums[start]==nums[mid] && nums[end]==nums[mid]){

            return serach(nums, start+1, end-1, target);
        }

        else if (nums[start]<=nums[mid]) {

            if(target>=nums[start] && target<=nums[mid]){

                return serach(nums, start, mid-1, target);
            }
            else {

                return serach(nums, mid+1, end, target);
            }

        }

        else if (target>=nums[mid] && target<=nums[end]){

            return serach(nums, mid+1, end, target);
        }

        else {

            return serach(nums, start, mid-1, target);
        }
    }
}
