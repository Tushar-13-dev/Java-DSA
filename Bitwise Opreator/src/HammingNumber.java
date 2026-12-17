public class HammingNumber {
    public static void main(String[] args) {

        int x=6;
        int y =10;
        int z = x^y;

        int ans = hammingFinder(z);
        System.out.println(ans);
    }


    static int hammingFinder(int z){

        int count =0;

        while (z>0){


            if ((z&1)==1){

                count++;
            }

            z>>=1;
        }

        return count;


    }
}
