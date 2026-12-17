public class ReduceNumber {

    public static void main(String[] args) {
        int n= 42;

        int ans = reduce(n);
        System.out.println(ans);


    }

    static int reduce(int n){

        int step =0;

        return helper(n, step);


    }

    static int helper(int n, int steps){

        if (n==0){

            return steps;
        }

        if (n%2==0){

            return helper(n/2, steps+1);
        }

        return helper(n-1, steps+1);


    }
}
