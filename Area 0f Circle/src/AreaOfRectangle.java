import java.util.Scanner;
public class AreaOfRectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter The Length of Rectangle : ");
        double Length = input.nextDouble();
        System.out.print(" Enter the Width of Rectangle : ");
        double Width = input.nextDouble();

        double Area = Length * Width;
        System.out.println("the Area Of Rectangle Is " + Area);


    }
}
