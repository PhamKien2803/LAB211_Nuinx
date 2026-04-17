package view;

import java.util.Scanner;

public class EbankInput {

    private static final Scanner sc = new Scanner(System.in);

    public static int inputOption() {
        while (true) {
            try {
                System.out.print("Please choice one option: ");
                int option = Integer.parseInt(sc.nextLine().trim());
                if (option >= 1 && option <= 3)
                    return option;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
            }
        }
    }

    public static String inputString(String message) {
        System.out.print(message + " ");
        return sc.nextLine().trim();
    }
}