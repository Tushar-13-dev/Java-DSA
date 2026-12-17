//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    int a = 10;
    int b = 40;

     Sum(10,20);
        Sum(10,20);
        Sum(10,20);

        String HeroName = "Spider man";
        Avenger(HeroName);

    }
    static int Sum(int a, int b){
        int c = a + b;
        System.out.println("The Addition Of Two Number is : " + c);
        return c;


    }

    static String Avenger(String name){
        System.out.println("Avenger");
        return name;
    }
}
