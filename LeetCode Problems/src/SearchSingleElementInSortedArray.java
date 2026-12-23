public class SearchSingleElementInSortedArray {

    public static void main(String[] args) {

        int[]nums= {1,1,2,2,3,4,4,5,5,6,6,7,7};

        int ans = search(nums,0,nums.length-1);

        System.out.println(ans);
    }

    static int search(int[]nums, int start, int end){

        if(start == end){

            return nums[start];
        }

        int mid = start+(end-start)/2;

        boolean isEven= (end-mid)%2==0;

        if(nums[mid] == nums[mid+1]){

            if(isEven){

                return search(nums, mid+2,end);
            }

            else{

                return search(nums, start, mid-1);
            }
        }

        else {

            if(isEven){

                return search(nums,start,mid);
            }
            else {

                return search(nums, start+1, end);
            }
        }
    }
}
