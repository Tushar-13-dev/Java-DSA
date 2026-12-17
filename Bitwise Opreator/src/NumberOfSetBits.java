public class NumberOfSetBits {

    public static void main(String[] args) {

        int n =5;

       int result= countSetBits(n);

        System.out.println(result);
    }

    static int countSetBits(int n){

       int count =0;

       while (n>0){

           int lastdigit = n & 1;

           if (lastdigit == 1){

               count++;


           }
           n>>=1;

       }


       return count;
    }
}
