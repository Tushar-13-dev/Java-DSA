 class Addition {
    void add(int a, int b){
        System.out.println("the sum of two digit is " + (a+b));
    }
    void add(int a,int b,int c){
        System.out.println("The sum of Three digit is " + (a+b+c));
    }
    void add(double a, double b){
        System.out.println("The sum of two double is " + (a+b));
    }
}
public class MethodOverloding{
    public static void main(String[] args) {
        Addition a1 = new Addition();
        a1.add(10,20);
        a1.add(10, 20,30);
        a1.add(3.5,4.5);
    }
}

