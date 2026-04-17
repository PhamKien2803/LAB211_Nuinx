package view;

import java.util.Scanner;
import utils.ValidateAccount;

public class AccountInput {

    private static final Scanner sc = new Scanner(System.in);
    private static final ValidateAccount validate = new ValidateAccount();

    public static int inputOption() {
        while (true) {
            try {
                System.out.print("Please choice one option: ");
                int opt = Integer.parseInt(sc.nextLine().trim());

                if (opt >= 1 && opt <= 3) {
                    return opt;
                }

                System.out.println("Please choose between 1 - 3.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter number.");
            }
        }
    }

    public static String inputString(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();

            if (!validate.isBlank(s)) {
                return s;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    public static String inputPhone(String msg) {
        while (true) {
            System.out.print(msg);
            String phone = sc.nextLine().trim();

            if (validate.isValidPhone(phone)) {
                return phone;
            }

            System.out.println("Phone number must be 10 or 11 digits.");
        }
    }

    public static String inputEmail(String msg) {
        while (true) {
            System.out.print(msg);
            String email = sc.nextLine().trim();

            if (validate.isValidEmail(email)) {
                return email;
            }

            System.out.println("Email is invalid.");
        }
    }

    public static String inputDob(String msg) {
        while (true) {
            System.out.print(msg);
            String dob = sc.nextLine().trim();

            if (validate.isValidDob(dob)) {
                return dob;
            }

            System.out.println("Date of birth must be dd/MM/yyyy.");
        }
    }

}