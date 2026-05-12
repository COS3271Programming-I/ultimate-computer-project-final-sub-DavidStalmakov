package projectdavid;

import java.util.Scanner;

public class OppishApp {

    public static void oppishApp(Scanner input) {

        input.nextLine();

        System.out.print("Enter an English sentence: ");
        String s = input.nextLine().toLowerCase();

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            if (current == ' ') {
                System.out.print(" ");
                continue;
            }

            System.out.print(current);

            if (isConsonant(current)) {

                if (i + 1 < s.length() && s.charAt(i + 1) != ' ') {

                    if (isVowel(s.charAt(i + 1))) {

                        System.out.print("opp");
                    }
                }
            }
        }

        System.out.println();
    }

    public static boolean isVowel(char c) {
        return (c == 'a' || c == 'e' || c == 'i' ||
                c == 'o' || c == 'u' || c == 'y');
    }

    public static boolean isConsonant(char c) {
        return Character.isLetter(c) && !isVowel(c);
    }
}
