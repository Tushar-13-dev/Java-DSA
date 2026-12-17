import java.util.Scanner;
public class AreaOfIsoscelesTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the base of isosceles : ");
        double Base = input.nextDouble();
        System.out.printf("enter the height of isosceles : ");
        double height = input.nextDouble();

        double area = Base * height;
        System.out.println("The area of isosceles triangle is " + area);


    }
}
