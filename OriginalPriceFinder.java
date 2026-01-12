import java.util.Scanner;

public class OriginalPriceFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter discounted price: ");
        double discountedPrice = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        // Formula: Original = Discounted / (1 - rate)
        double originalPrice = discountedPrice / (1 - (discountPercent / 100));

        System.out.println("The original selling price was: " + originalPrice);
    }
}

