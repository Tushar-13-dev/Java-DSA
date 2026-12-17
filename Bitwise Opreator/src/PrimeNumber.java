public class PrimeNumber {

    public static void main(String[] args) {


        int n = 40;

        for (int i = 1; i <=n ; i++) {

            System.out.println(i + " " + isPrime(i));

        }

    }

    static boolean isPrime(int n){
        if(n<=1){

            return false;
        }


        int a= 2;

        while(a<=Math.sqrt(n)){


            if(n % a==0){

                return false;
            }

            a++;
        }

        return true;





    }
}
