public class FindMin {

    public static void main(String[] args) {

        int[] arr = {5,4,3,2,1};

        int ans = min(arr,0,arr[0]);
        System.out.println(ans);



    }
    static int min(int []arr, int start, int min){

        if (start == arr.length){

            return min;


        }

        if (arr[start]<min){

            min = arr[start];
        }

        return min(arr, start+1, min);


    }
}
