import java.util.Scanner;
public class AreaofCircle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //System.out.println("Enter the radius of circle ");
        //double radius = scanner.nextDouble();
        //double area = Math.PI * radius * radius;
        //System.out.println("The area of circle is   " + area);\\
        System.out.print("Enter the the base of triangle : ");
        double base = scanner.nextDouble();
        System.out.print("Enter the height of triangle : ");
        double height = scanner.nextDouble();
        double area = base * height /2;
        System.out.println("The area of Triangle is " + area);

    }
}