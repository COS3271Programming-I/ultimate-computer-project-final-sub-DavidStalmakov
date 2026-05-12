package projectdavid;

import java.util.Scanner;

public class MyClass {

    static Scanner userinput = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();
            choice = getValidChoice();

            switch (choice) {

                case 1:
                    DisplayApp.displayApp();
                    break;

                case 2:
                    TextArtApp.textArtApp();
                    break;

                case 3:
                    CalculatorApp.calculatorApp(userinput);
                    break;

                case 4:
                    BinaryCalculatorApp.binaryCalculatorApp(userinput);
                    break;

                case 5:
                    EncouragementApp.encouragementApp(userinput);
                    break;

                case 6:
                    DiceApp.diceApp(userinput);
                    break;

                case 7:
                    OppishApp.oppishApp(userinput);
                    break;

                case 8:
                    FibonacciApp.fibonacciApp(userinput);
                    break;

                case 9:
                    DoubleFactorialApp.doubleFactorialApp(userinput);
                    break;

                case 0:
                    System.out.println("Program ended");
                    break;
            }

        } while (choice != 0);

    }

    public static void displayMenu() {

        System.out.println("\nULTIMATE COMPUTER MENU");
        System.out.println("1. Display App");
        System.out.println("2. Text Art App");
        System.out.println("3. Calculator App");
        System.out.println("4. Binary Calculator App");
        System.out.println("5. Encouragement App");
        System.out.println("6. Dice App");
        System.out.println("7. Oppish App");
        System.out.println("8. Fibonacci App");
        System.out.println("9. Double Factorial App");
        System.out.println("0. Exit");

        System.out.print("Choose an option: ");
    }

    public static int getValidChoice() {

        while (!userinput.hasNextInt()) {

            System.out.print("Invalid input. Enter a number 0-9: ");
            userinput.next();
        }

        int choice = userinput.nextInt();

        while (choice < 0 || choice > 9) {

            System.out.print("Please enter a number between 0 and 9: ");

            while (!userinput.hasNextInt()) {

                System.out.print("Invalid input. Enter a number 0-9: ");
                userinput.next();
            }

            choice = userinput.nextInt();
        }

        return choice;
       
    }
}