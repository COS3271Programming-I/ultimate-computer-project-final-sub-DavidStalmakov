package projectdavid;

import java.util.Scanner;

public class CalculatorApp {
	public static void calculatorApp(Scanner input) {

        // Get user input
        System.out.print("Enter a value for x: ");
        double x = input.nextDouble();

        System.out.print("Enter a value for y: ");
        double y = input.nextDouble();

        // Calculations
        double sum = x + y;
        double product = x * y;
        double quotient = x / y;
        double power = Math.pow(x, y);
        double logBaseYofX = Math.log(x) / Math.log(y);

        // Display results
        System.out.println("\nResults:");
        System.out.println("x + y = " + sum);
        System.out.println("x * y = " + product);
        System.out.println("x / y = " + quotient);
        System.out.println("x ^ y = " + power);
        System.out.println("log base y of x = " + logBaseYofX);

    }
}

