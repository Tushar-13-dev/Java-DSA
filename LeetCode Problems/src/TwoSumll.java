import java.util.Arrays;

public class TwoSumll {

    public static void main(String[] args) {


        int[] arr = {2,7,11,15};

       int[] ans = twoSum(arr, 0, arr.length-1, 9);
        System.out.println(Arrays.toString(ans));

    }

    static int[] twoSum(int[]arr, int start, int end , int target){

        while(start<end){

            

            int sum = arr[start]+arr[end];

            if (sum == target){

                return new int[] {start+1, end+1};
            }

            if(sum>target){

                end--;
            }

            if(sum<target){

                start++;
            }

        }

        return new int[] {-1,-1};


    }
}
