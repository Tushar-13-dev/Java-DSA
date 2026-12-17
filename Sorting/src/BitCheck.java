public class BitCheck {

    public static void main(String[] args) {
       int num = 152;
       int n= 5;

       int ans = num &(1<<n-1);

        System.out.println(ans);
    }
}
