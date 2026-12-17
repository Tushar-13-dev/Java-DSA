public class Range {

    public static void main(String[] args) {
        int[]arr={2,3,4,10,15,15,15,17,18,18};

        int[] result = searchInRange(arr, 15);
        System.out.println(result[0]);
        System.out.println(result[1]);

    }


    static int[] searchInRange(int[] arr, int target){

        int[] ans = {-1,-1};

        int start = search(arr,target,true);
        int end = search(arr,target,false);

       ans[0] =start;
       ans[1]=end;


        return ans;
    }

    static int search(int[]arr, int target, boolean findFirstIndex){
        int ans =-1;

        int start = 0;
        int end = arr.length-1;

        while (start<end){

            int mid = start+(end-start)/2;

            if (target<arr[mid]){

                end = mid-1;
            } else if (target>arr[mid]) {
                start = mid;

            }

            else{

                ans = mid;

                if(findFirstIndex){

                    end = mid-1;
                }

                else {

                    start = mid+1;
                }
            }
        }

        return ans;


    }
}
