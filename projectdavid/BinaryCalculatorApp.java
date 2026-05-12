package projectdavid;

import java.util.Scanner;

public class BinaryCalculatorApp {

    public static void binaryCalculatorApp(Scanner input) {

        input.nextLine();

        System.out.print("Enter first binary number (x): ");
        String xBinary = input.nextLine();

        while (!isBinary(xBinary)) {
            System.out.print("Invalid input. Enter ONLY 0s and 1s: ");
            xBinary = input.nextLine();
        }

        System.out.print("Enter second binary number (y): ");
        String yBinary = input.nextLine();

        while (!isBinary(yBinary)) {
            System.out.print("Invalid input. Enter ONLY 0s and 1s: ");
            yBinary = input.nextLine();
        }

        int x = Integer.parseInt(xBinary, 2);
        int y = Integer.parseInt(yBinary, 2);

        if (y == 0) {
            System.out.println("Division by zero is not allowed.");
            return;
        }

        // Calculations
        int sum = x + y;
        int difference = x - y;
        int product = x * y;
        int quotient = x / y;

        // Output results in binary
        System.out.println("\nResults (in binary):");
        System.out.println("x + y = " + Integer.toBinaryString(sum));
        System.out.println("x - y = " + Integer.toBinaryString(difference));
        System.out.println("x * y = " + Integer.toBinaryString(product));
        System.out.println("x / y = " + Integer.toBinaryString(quotient));
    }
    public static boolean isBinary(String s) {
        return s != null && !s.isEmpty() && s.matches("[01]+");
    }
}
