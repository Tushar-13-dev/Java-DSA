public class BinaryRecurrsion {

    public static void main(String[] args) {

        int[]arr={22,44,67,78,98,110};
        int target = 78;

        int ans = search(arr,0,arr.length-1,target);
        System.out.println(ans);

    }

    static int search(int[]arr,int start, int end, int target){

        if(start> end){

            return -1;
        }

        int mid = start+(end-start)/2;

        if(arr[mid]==target){

            return mid;
        }

        if(arr[mid] >target){

            return search(arr,0, mid-1,target);
        }



        return search(arr,mid+1, arr.length-1,target );




    }
}
