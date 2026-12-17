import java.util.Scanner;
public class AreaIOfTriangle{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Height Of Triangle : ");
        double Height = input.nextDouble();
        System.out.print("Enter The Bsae Of Triangle :");
        double Base = input.nextDouble();

        double Area = 0.5 * Height * Base;

        System.out.println("The area of triangle is " + Area);


    }
}

