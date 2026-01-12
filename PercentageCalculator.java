
import java.util.Scanner;

public class PercentageCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter obtained marks: ");
        double obtained = input.nextDouble();

        System.out.print("Enter total (maximum) marks: ");
        double total = input.nextDouble();

        double percentage = (obtained / total) * 100;
        System.out.println("The percentage is: " + percentage + "%");
    }
}
