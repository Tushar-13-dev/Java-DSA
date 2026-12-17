import java.util.Scanner;
public class perimeteroftriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the area of equilateral triangle : ");
        double area = input.nextDouble();
        double perimeter = 3*area;
        System.out.println("the perimeter of eqilateral triangle is " + perimeter);

    }
}
