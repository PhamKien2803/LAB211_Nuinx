package view;

import model.Worker;
import utils.ValidateWorker;

import java.util.Scanner;

public class WorkerInput {

    private static final Scanner sc = new Scanner(System.in);
    private static final ValidateWorker check = new ValidateWorker();

    public static Worker inputNewWorker() {
        String id = inputId("Enter code: ");
        String name = inputString("Enter name: ");
        int age = inputAge();
        double salary = inputSalary();
        String location = inputString("Enter location: ");

        return new Worker(id, name, age, salary, location);
    }

    public static String inputId(String message) {
        String id;
        while (true) {
            System.out.print(message);
            id = sc.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("Code cannot be empty");
                continue;
            }
            return id;
        }
    }

    public static String inputString(String message) {
        String value;
        while (true) {
            System.out.print(message);
            value = sc.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }
            if (!check.inputString(value)) {
                System.out.println("Invalid format. Letters only.");
                continue;
            }
            return value;
        }
    }

    public static int inputAge() {
        int age;
        while (true) {
            try {
                System.out.print("Enter age: ");
                age = Integer.parseInt(sc.nextLine().trim());
                if (age >= 18 && age <= 50) {
                    return age;
                }
                System.out.println("Age must be in range 18-50");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            }
        }
    }

    public static double inputSalary() {
        double salary;
        while (true) {
            try {
                System.out.print("Enter salary: ");
                salary = Double.parseDouble(sc.nextLine().trim());
                if (salary > 0) {
                    return salary;
                }
                System.out.println("Salary must be greater than 0");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            }
        }
    }

    public static double inputSalaryAmount() {
        double amount;
        while (true) {
            try {
                System.out.print("Enter amount: ");
                amount = Double.parseDouble(sc.nextLine().trim());
                if (amount > 0) {
                    return amount;
                }
                System.out.println("Amount must be greater than 0");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            }
        }
    }

    public static int inputOption() {
        while (true) {
            try {
                int option = Integer.parseInt(sc.nextLine().trim());
                if (option >= 1 && option <= 5) {
                    return option;
                }
                System.out.print("Invalid option. Please choose (1-5): ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid option. Please choose (1-5): ");
            }
        }
    }

}