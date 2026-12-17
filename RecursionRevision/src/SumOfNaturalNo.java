public class SumOfNaturalNo {
    public static void main(String[] args) {


        int n = 5;

        int ans = sum(n);
        System.out.println(ans);

    }

    static int sum(int n){

        if (n==0){

            return n;
        }

        return n+sum(n-1);


    }
}
