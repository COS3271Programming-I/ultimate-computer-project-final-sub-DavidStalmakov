package projectdavid;

import java.util.Random;
import java.util.Scanner;

public class DiceApp {


    public static void diceApp(Scanner input) {

        Random random = new Random();

        String choice = "yes";

        while (choice.equalsIgnoreCase("yes")) {

            int dice1 = random.nextInt(6) + 1;
            int dice2 = random.nextInt(6) + 1;

            int sum = dice1 + dice2;

            System.out.println("Dice 1: " + dice1);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Dice 2: " + dice2);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Sum: " + sum);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.print("Do you want to roll again? (Yes/No): ");
            choice = input.next();
        }

        System.out.println("Ending program.");
    }
}
