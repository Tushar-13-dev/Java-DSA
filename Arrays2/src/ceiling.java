public class ceiling {

    public static void main(String[] args) {

        int[]arr={24,36,48,50,54,68};

        int ans =ceilingOfNumber(arr,47);
        System.out.println(ans);
    }

    static int ceilingOfNumber(int[]arr, int target){

        int start =0;
        int end = arr.length-1;

        while (start<=end){

            int mid = start+(end-start);

            if(target<arr[mid]){
                end = mid-1;

            }
            else if(target>arr[mid]) {
                start=mid+1;
            }
            else {
                return mid;
            }

        }

        return start;


    }
}
