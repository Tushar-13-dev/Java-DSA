public class PowerOfThree {

    public static void main(String[] args) {

      int n = 81;

      boolean ans = isPowerOf(n);
        System.out.println( ans);
    }

     static boolean isPowerOf(int n){


        if (n==1){

            return true;
        }

        if (n<=0 || n%3 !=0){

            return false;
        }

        return isPowerOf(n/3);
     }


}
