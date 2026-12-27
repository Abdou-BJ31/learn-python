import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative decimal number: ");

        if (!scanner.hasNextLong()) {
            System.out.println("Please enter a whole number.");
            scanner.close();
            return;
        }

        long number = scanner.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            scanner.close();
            return;
        }

        if (number == 0) {
            System.out.println("Binary: 0");
        } else {
            StringBuilder binary = new StringBuilder();

            while (number > 0) {
                binary.append(number % 2);
                number /= 2;
            }

            System.out.println("Binary: " + binary.reverse());
        }

        scanner.close();
    }
}