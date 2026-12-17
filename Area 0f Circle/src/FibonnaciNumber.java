public class FibonnaciNumber {
    public static void main(String[] args) {
        int n = 10;
        int firstterm = 0;
        int secondterm = 1;

        System.out.println("Fibonnaci series up to " + n + "term");
        for (int i = 0; i< n; n++) {
            System.out.println(firstterm + " ");
            int nextTerm = firstterm + secondterm;
            firstterm = secondterm;
            secondterm = nextTerm;

        }

    }
}
