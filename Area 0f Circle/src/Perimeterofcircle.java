import java.lang.foreign.SymbolLookup;
import java.util.Scanner;
public class Perimeterofcircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the radius of circle : ");
        double radius = input.nextDouble();
         double area = 2 * Math.PI * radius;
        System.out.println("the circumference of circle is " + area);

    }
}
