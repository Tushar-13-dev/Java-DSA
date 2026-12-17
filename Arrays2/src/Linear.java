public class Linear {

    public static void main(String[] args) {
        int[]arr={23,56,29,40,49,77,100,7,10};

        int ans =linearSearch(arr,100);
        System.out.println(ans);
    }

    static int linearSearch(int[]arr, int target){

        for (int i = 0; i < arr.length ; i++) {

            if(arr[i]==target){

               return i;
            }

        }
        return -1;
    }
}
