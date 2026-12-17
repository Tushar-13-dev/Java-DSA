public class FindMax {
    public static void main(String[] args) {

        int[]arr = {2,4,8,22,10,56};



        int ans = max(arr,0,arr[0]);
        System.out.println(ans);
    }

    static int max(int[]arr, int start, int max){

        if (start== arr.length){

            return max;
        }

        if (arr[start]> max){

            max = arr[start];
        }
        return max(arr,start+1,max);



    }
}
