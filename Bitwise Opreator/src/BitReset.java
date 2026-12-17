public class BitReset {
    public static void main(String[] args) {

        int number = 224;

        int n = 3;

        System.out.println( offButton(number,n));
    }

    static int offButton(int number, int n){


        return number & ~(1<<(n-1));

    }
}
