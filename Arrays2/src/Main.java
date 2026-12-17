import java.util.Arrays;
import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


//        int[]ans={346,7,45,81,7,10,11};
//
//        swap(ans,1,5);
//
//
//    }
//
//    static void swap(int[]ans,int index1,int index2){
//        int temp =ans[index1];
//        ans[index1] = ans[index2];
//        ans[index2]=temp;
//
//        System.out.println(Arrays.toString(ans));
//        int[] nums = {23, 100, 69, 53, 177, 678, 456};
//
//        int ans = maxval(nums);
//        System.out.println((ans));
//    }
//
//
//
//
//
//    static int maxval(int[] nums) {
//        int largest = nums[0];
//
//                for(int i =0; i<nums.length;i++){
//                    if (nums[i]>largest){
//                        largest= nums[i];
//
//                    }
//                }
//
//                return largest;



//        int[]ans= {56,78,4,5,90,12,45,678,100,1243};
//
//        reverse(ans);
//        System.out.println(Arrays.toString(ans));
//
//
//    }
//
//    static void reverse(int[]arr){
//
//        int start =0;
//        int end = arr.length-1;
//
//        while(start<end){
//
//            int temp = arr[start];
//            arr[start]= arr[end];
//            arr[end]= temp;
//
//            start++;
//            end--;
//        }


//        for(int i =1; i<=9; i++)
//        {
//            for(int j=1; j<=7; j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//        int n= 10;
//
//        for (int row =1; row<n; row++){
//
//            for (int col=1; col<=n; col++){
//
//                System.out.print("*   ");
//            }
//
//            System.out.println();
//        }


//   String result= printwelcome("Tushar");
//        System.out.println(result);





//    }
//    static int GetMax(int a, int b){
//        int max;
//
//        if( a>  b){
//          max = a;
//            System.out.println(max);
//        }
//        else{
//            max = b;
//            System.out.println(max);
//
//        }
//        return max;

//    int[] arr ={34,56,67,69};
//      reverse(arr);
//        System.out.println(Arrays.toString(arr));
// }
//
// static void reverse(int[] arr){
//        int start =0;
//        int end = arr.length-1;
//
//        while(start<end){
//            int temp = arr[start];
//            arr[start]= arr[end];
//            arr[end]= temp;
//
//            start++;
//            end--;
//        }


//       int[]arr = { 34, 56 ,67, 78 ,89,98,69,45,22,44,64};
//
//       count(arr);
//
// }
//
// static void count(int[]arr){
//        int even = 0;
//        int odd = 0;
//     for (int i = 0; i < arr.length ; i++) {
//
//         if (arr[i]%2==0){
//             even++;
//         }
//
//         else {
//             odd++;
//         }
//
//     }
//
//     System.out.println("The even numbers are: " + even);
//     System.out.println("the odd numbers are : " + odd);

//        int[] arr= {23,56,67,89,90};

//        check(arr);


// static void check(int[]arr){
//        if (arr.length<2){
//            System.out.println("Array Must contain two elements!");
//        }
//
//        int max1 = Integer.MIN_VALUE;
//        int max2 = Integer.MIN_VALUE;
//
//     for (int i = 0; i < arr.length ; i++) {
//         if (arr[i]>max1){
//             max2= max1;
//             max1= arr[i];
//         } else if (arr[i]> max2 && arr[i] != max1) {
//             max2=arr[i];
//
//         }
//
//
//     }
//     System.out.println("The largest element is : " + max1);
//     System.out.println("The Second largest elemt is : " + max2);





        int[]arr = { 23,45,56,24,34};

        SecondLargest(arr);
 }

    static void SecondLargest(int[]arr){
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length ; i++) {

            if (arr.length<2){
                System.out.println("Array Must contain two elemnets!");
            }

            if (arr[i]>max1){
                max2=max1;
                max1=arr[i];
            } else if (arr[i]>max2 && arr[i]!=max1) {
                max2 = arr[i];

            }

        }

        System.out.println("the largest element in array is : " + max1);
        System.out.println("The second largest element in array is : " + max2);
    }

    }

