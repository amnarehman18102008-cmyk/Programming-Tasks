 import java.util.Scanner;

public class CircleCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        double radius = input.nextDouble();

        // Formula for circumference and area
        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * Math.pow(radius, 2);

        System.out.println("Circumference: " + circumference);
        System.out.println("Area: " + area);
    }
}

