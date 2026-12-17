public class AlternatingBits {
    public static void main(String[] args) {


        int n =8;

        boolean ans= alternateCheck(n);
        System.out.println(ans);

    }


    static boolean alternateCheck(int n){


        int result = n^(n>>1);

        if((result&(result+1))==0){



            return true;

        }

        return false;



    }
}
