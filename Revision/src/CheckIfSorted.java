public class CheckIfSorted {

    public static void main(String[] args) {
        int[]arr= {5,4,3,2,1};


       boolean ans = check(arr);
        System.out.println(ans);


    }

    static boolean check(int[]arr){

        for (int i = 0; i < arr.length-1 ; i++) {

            if (arr[i]> arr[i+1]){

                return false;
            }



        }
        return true;




    }
}
