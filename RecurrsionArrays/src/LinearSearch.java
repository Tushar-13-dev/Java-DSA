public class LinearSearch {

    public static void main(String[] args) {

        int[] arr = {2,8,10,45,78,55,11,44};

        int ans = search(arr,45,0);

        System.out.println(ans);
    }

    static int search(int[]arr, int target, int index){

        if (index== arr.length-1){

            return -1;
        }

        if(arr[index]==target){

            return index;
        }
        else {

            return search(arr,target,index+1);
        }





    }
}
