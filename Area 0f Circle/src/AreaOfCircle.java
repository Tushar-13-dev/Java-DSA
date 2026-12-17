import java.util.Scanner;
public class AreaOfCircle {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print(" Enter The Radius of Circle: ");
        double radius = input.nextDouble();
         double area = Math.PI * radius * radius;
        System.out.println("The Area of Circle Is " + area);




    }

    }
