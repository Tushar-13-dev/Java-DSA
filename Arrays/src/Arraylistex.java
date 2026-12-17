import java.util.Arrays;
import java.util.Scanner;


public class Arraylistex {
    public static void main(String[] args) {
//

        Scanner in = new Scanner(System.in);

////
//
//        int[] nums ={22,4,5,56,7,8};
//        System.out.println(Arrays.toString(nums));
//
//
//        change(nums);
//        System.out.println(Arrays.toString(nums));
//
//
//    }
//    static void change(int[]nums){
//        nums[1]=90;


//        int[]nums ={1256, 78,90,67,76};
//
//        swap(nums,0,4);
//        System.out.println(Arrays.toString(nums));
//
//    }
//    static void swap(int[]nums, int index1, int index2){
//        int temp = nums[index1];
//        nums[index1]=nums[index2];
//        nums[index2]=temp;





//        int[]arr = {23,4,67,89, 43};
//        int target = 67;
//        int ans= linerasearch(arr,-7);
//        System.out.println(ans);
//
//    }
//
//    static int linerasearch(int[]arr, int target){
//        if (arr.length==0){
//            return -1;
//        }
//
//        for (int i = 0; i <arr.length ; i++) {
//            int element = arr[i];
//            if (element==target){
//                return i;
//            }
//        }
//        return-1;


//        int[]arr=new int[9];
//
//        for (int i = 0; i <arr.length ; i++) {
//            arr[i]=in.nextInt();
//
//        }
//        System.out.println(Arrays.toString(arr));

//        int[] ans= new int[nums.length];
//        for (int i = 0; i <nums.length ; i++) {
//            ans[i]=nums[nums[i]];
//
//            return ans;

//            int[]ans = new int[nums.length*2];




         int[]arr={34,56,7,90,23};


      int minimum = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]<minimum){
                minimum= arr[i];
            }


        }
        System.out.println(minimum);


    }



    }




