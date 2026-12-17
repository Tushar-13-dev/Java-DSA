import java.util.Arrays;

public class Firstandlast {

    public static void main(String[] args) {

        int[] arr ={2,4,6,8,8,8,8,8,8,10,14,18,22,55};

      int[] ans = search(arr,4);
        System.out.println(Arrays.toString(ans));

    }

    static int[] search(int[]arr,int target){
        int[] ans = {-1,-1};

        ans[0]= firstAndLastIndex(arr, target ,true);
        ans[1]=  firstAndLastIndex(arr,target,false);


        return ans;
    }



    static int firstAndLastIndex(int[]arr, int target, boolean isfirstindex){

        int ans =0;
        int start = 0;
        int end = arr.length-1;

        while(start<=end){


            int mid = start+(end -start)/2;

            if(arr[mid]>target){

                end = mid-1;
            }

            else if (arr[mid]<target) {

                start= mid+1;

            }

            else{

                ans = mid;

                if(isfirstindex){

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


