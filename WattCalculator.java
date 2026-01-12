import java.util.Scanner;

public class WattCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Volts: ");
        double volts = input.nextDouble();

        System.out.print("Enter Amperes: ");
        double amps = input.nextDouble();

        double watts = volts * amps;

        System.out.println("Power Consumption is: " + watts + " Watts");
    }
}

