public class NumberCompliment {

    public static void main(String[] args) {

        int n =1;
       int ans = complimentOfNo(n);
        System.out.println(ans);
    }

    static int complimentOfNo(int n){

        for (int i = 0; i <=n ; i++) {

            n = n^(1<<i);

        }




        return n;
    }
}
