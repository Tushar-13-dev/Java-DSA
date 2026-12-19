public class PeakInArray {

    public static void main(String[] args) {


        int[] arr = {2,8,16,46,16,10,5};

        int ans =peak(arr,0,arr.length-1);
        System.out.println(ans);


    }

    static int peak(int[]arr, int start, int end){

        if(start == end){

            return start;
        }

        int mid = start+(end-start)/2;

        if(arr[mid]<=arr[mid+1]){

           return peak(arr, mid+1, end);
        }

        else {

            return peak(arr, start, mid);
        }


    }
}
