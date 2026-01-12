 import java.util.Scanner;

public class TrapezoidArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length of first parallel side (a): ");
        double sideA = input.nextDouble();

        System.out.print("Enter length of second parallel side (b): ");
        double sideB = input.nextDouble();

        System.out.print("Enter the height (h): ");
        double height = input.nextDouble();

        // Formula: K = h * (a + b) / 2
        double area = height * (sideA + sideB) / 2;

        System.out.println("The area of the trapezoid is: " + area);
    }
}

