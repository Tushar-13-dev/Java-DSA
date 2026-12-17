import java.util.Arrays;
import java.util.Scanner;

//public class Arrayquestions {
//    public static void main(String[] args) {


        /*       1. Take the input from user and print all element of array
                 2. Swap to Numbers.
                 3. Find the largest element in array
                 4. reverse an array.
                 5. count even and odd numbers
                 6. Find Second Largest Element
          */

//        int[] arr =new  int[6];
//        Scanner sc = new Scanner(System.in);
//
//        for (int i = 0; i <arr.length ; i++) {
//
//            arr[i]= sc.nextInt();
//
//        }
//        System.out.println(Arrays.toString(arr));

//        int[]arr ={23,45,56,77,78,90,89};
//        swap(arr,1,5);
//        System.out.println(Arrays.toString(arr));
//    }
//    static void swap(int[]arr, int index1, int index2){
//        int temp = arr[index1];
//        arr[index1]= arr[index2];
//        arr[index2]= temp;

//        int[]arr = {34,45,67,77,89,90};
//        largest(arr);



//    static void largest(int[] arr){
//        int largest = arr[0];
//
//        for (int i = 0; i < arr.length ; i++) {
//            if (arr[i]>largest){
//                largest = arr[i];
//            }
//
//        }
//        System.out.println(largest);

//        int[] arr = {2};
//        reverse(arr);
//
//
//    }
//    static void reverse(int[] arr){
//        int start = 0;
//        int end = arr.length-1;
//        if(arr.length<=2){
//            System.out.println("array must contain at least two elements");
//            return;
//        }
//
//        while (start<end){
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//            start++;
//            end--;
//
//
//        }
//        System.out.println(Arrays.toString(arr));

//        int[]arr = { 23,45,66,78,89,88,22,46,68};
//
//        count(arr);
//    }
//
//    static void count(int[]arr) {
//        int even = 0;
//        int odd = 0;
//        for (int i = 0; i < arr.length; i++) {
//
//
//            if (arr[i] % 2 == 0) {
//                even++;
//            } else {
//                odd++;
//            }
//        }
//
//        System.out.println("The Even Numbers are : " + even);
//        System.out.println("the Odd numbers are : " + odd);

//        int[] arr= {24,56,78,89,70,80,78,67};
//        secondlargest(arr);
//    }
//
//    static void secondlargest(int[]arr){
//        int max1 = Integer.MIN_VALUE;
//        int max2 = Integer.MIN_VALUE;
//
//        for (int i = 0; i < arr.length ; i++) {
//
//            if (arr[i]>max1){
//                max2 = max1;
//                max1 = arr[i];
//            } else if (arr[i]>max2 && max1!=arr[i]) {
//                max2 =arr[i];
//
//            }
//
//        }
//        System.out.println("The largest element in array is : " + max1);
//        System.out.println("The Second largest element in array is : " + max2 );

//        int[]arr = {34,56,67,88,9089,78,22};
//       int ans=  linearsearch(arr,88);
//        System.out.println(ans);
//    }
//
//    static int linearsearch(int[]arr, int target){
//        if (arr.length>0){
//            System.out.println("Array Must contain two element!!!");
//        }
//
//        for (int i = 0; i <arr.length ; i++) {
//            if (arr[i]==target){
//
//            }
//
//
//        }
//
//
//        return target;

//        int[][] arr ={
//                {34,56,67},
//                {89,90,88,13,45},
//                {67,89,66,77,7,10}
//        };
//
//        int[] ans = search(arr,7);
//        System.out.println(Arrays.toString(ans));
//    }
//
//    static int[] search(int[][]arr,int target){
//
//        for (int row = 0; row < arr.length ; row++) {
//            for (int col = 0; col <arr[row].length ; col++) {
//                if (arr[row][col]==target){
//                    return new int[]{row,col};
//                }
//
//            }
//
//        }
//        return new int[]{-1,-1};

//        int[][]arr= {
//
//                {45,78,99},
//                {23,45,78,89},
//                {1,2,3,4,5,6,7,8,9,}
//        };
//
//        int ans= maxwealth(arr);
//        System.out.println(ans);
//
//    }
//
//    static int maxwealth(int[][] arr){
//        int ans= Integer.MIN_VALUE;
//        for (int row = 0; row < arr.length ; row++) {
//            int sum=0;
//
//            for (int col = 0; col <arr[row].length ; col++) {
//
//                sum= sum+ arr[row][col];
//
//
//
//            }
//            if (sum>ans){
//                ans= sum;
//            }
//
//        }
//        return ans;


//        (int i = 0; i < arr.length-1 ; i++) {
//
//            if(arr[i]>arr[i+1]){
//
//            }
//            else {
//
//            }
//
//        }
//        System.out.println("Arrays is not sorted ");
//        System.out.println("Array is sorted");   int[]arr={24,46,67,88,90};
//
//        for

//        int[]arr= {12,34,55,90,89,100,120,560,789,77};
//
//      int ans =  binarysearch(arr,789);
//
//        System.out.println(ans);
//
//
//    }
//
//    static int binarysearch(int[]arr, int target){
//        int start =0;
//        int end = arr.length-1;
//
//        while (start<=end){
//
//            int mid = start+(end-start)/2;
//
//            if (target<arr[mid]){
//                end = mid-1;
//
//            }
//
//            else if (target>arr[mid]) {
//                start= mid+1;
//
//            }
//
//            else {
//                return mid;
//            }
//        }
//
//        return -1;

//        int[]arr={23,45,66,78,89,99,100,110,333};
//
//        orderAgnostic(arr,100);
//
//    }
//     static int orderAgnostic(int[]arr, int target){
//
//        int start = 0;
//        int end = arr.length;
//
//        boolean isAsc;
//        if (arr[start]<arr[end]){
//            isAsc = true;
//        }
//
//        else {
//            isAsc = false;
//        }
//
//        while ( start<=end){
//
//            int mid = start+(end-start)/2;
//
//            if (arr[start]>arr[end]){
//                start = mid+1;
//            }
//
//            else if (arr[start]<arr[end]){
//
//                end = mid-1;
//            }
//
//
//
//
//        }
//
//        return -1;

//        int[]arr= {23,44,56,67,88,90};
//
//       int ans  = ciling(arr,90);
//        System.out.println(ans);
//
//     }
//
//     static int ciling(int[]arr, int target){
//
//        int start=0;
//        int end = arr.length-1;
//
//
//
//        while (start<=end){
//
//            int mid = start+(end-start)/2;
//
//            if (target<arr[mid]){
//
//               end = mid-1;
//            }
//
//
//            else if (target>arr[mid]) {
//               start= mid+1;
//            }
//
//            else{
//                return mid;
//            }
//        }
//
//        return start;


        //ciling question


//        int[]arr={12,14,16,18,20,22,24,26,30};
//
//       int ans = cieling(arr,25);
//        System.out.println(ans);
//     }
//
//     static int cieling(int[]arr, int target){
//
//        int start =0;
//        int end = arr.length-1;
//
//        while (start<end){
//
//            int mid = start+(end-start)/2;
//
//            if (target < arr[mid] ){
//            end = mid-1;
//        } else if (target>arr[mid]) {
//
//                start =mid+1;
//            }
//
//            else {
//                return mid;
//            }
//
//            }
//
//            return end;

        //facebook question

//        int[]arr ={2,3,4,10,15,15,15,17,18,18};
//
//
//
//
//        }
//
//        public int Searchinrange(int[]arr, int target){
//         int[] ans = {-1,-1};
//
//         int start =search(arr,target,true);
//         int end = search(arr,target,false);
//
//         ans[0]= start;
//         ans[1]= end;
//
//    return ans;
//        }
//
//
//        // this function will rreturn the index value of target
//        static int search(int[] arr, int target, boolean findstartindex){
//
//    int ans =-1;
//            int start = 0;
//            int end = arr.length-1;
//
//            while(start<end){
//
//                int mid = start+(end-start)/2;
//
//
//                if (target<arr[mid]){
//
//                    end = mid-1;
//                }
//                else if (target>arr[mid]){
//                    start= mid+1;
//                }
//
//                else{
//                    //potential ans is found
//                    ans =mid;
//                    if (findstartindex==true){
//                        end = mid-1;
//                    }
//                    else {
//                        start=mid+1;
//                    }
//                }
//            }
//            return ans;
//        }
//
//
//}
