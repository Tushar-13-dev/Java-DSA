public class BitSeter {

    public static void main(String[] args) {
        int number = 456;

        int n = 5;

        System.out.println(onButton(number,n));
    }


    static int onButton(int number,int n){

        return number|1<<(n-1);




    }
}
