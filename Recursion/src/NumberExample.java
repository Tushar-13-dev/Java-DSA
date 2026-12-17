public class NumberExample {

    public static void main(String[] args) {

        int n= 1;

        print1(n);


    }

    static void print1(int n){

        if(n == 5){

            System.out.println(5);
            return;
        }

        System.out.println(n);

        print1(n + 1);
    }
}
