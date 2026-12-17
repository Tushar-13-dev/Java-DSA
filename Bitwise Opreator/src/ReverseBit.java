public class ReverseBit {

    public static void main(String[] args) {
        int n =43261596;

        int ans =reverseTheBit(n);
        System.out.println(ans);
    }

    static int reverseTheBit(int n){

        int result =0;

        for (int i = 0; i <32 ; i++) {

            result <<= 1;

            result= result |((n&1));

            n>>=1;

        }

        return result;



    }
}
