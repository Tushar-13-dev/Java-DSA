public class PowerOfTwo {

    public static void main(String[] args) {

        int n = 1;

        boolean ans = power(n);
        System.out.println(ans);
    }

    static boolean power(int n){

        if (n==1){

            return true;
        }

        if (n>=0 || n%2 != 0){


            return false;
        }

        return power(n/2);


    }
}
