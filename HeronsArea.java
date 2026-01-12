import java.util.Scanner;

public class HeronsArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side a: ");
        double a = input.nextDouble();

        System.out.print("Enter side b: ");
        double b = input.nextDouble();

        System.out.print("Enter side c: ");
        double c = input.nextDouble();

        // Step 1: Calculate semi-perimeter (s)
        double s = (a + b + c) / 2;

        // Step 2: Calculate Area using Heron's Formula
        // Area = sqrt(s * (s-a) * (s-b) * (s-c))
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("The area of the triangle is: " + area);
    }
}

