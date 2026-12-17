public class BitFinder {

    public static void main(String[] args) {

        int number = 345;

        int n =4;

        System.out.println(bitChecker(345,4));


    }

    static int bitChecker(int number,int n){

        return number&1<<(n-1);





    }
}
