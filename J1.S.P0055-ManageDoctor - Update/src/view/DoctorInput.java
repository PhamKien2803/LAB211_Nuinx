package view;

import java.util.Scanner;
import model.Doctor;
import utils.ValidateDoctor;

public class DoctorInput {

    private static final Scanner sc = new Scanner(System.in);
    private static final ValidateDoctor check = new ValidateDoctor();

    // ================= ADD =================
    public static Doctor inputNewDoctor() {
        Doctor doctor = new Doctor();

        // Code
        while (true) {
            System.out.print("Enter Code: ");
            String code = sc.nextLine().trim();

            if (check.checkEmpty(code)) {
                System.out.println("Code cannot be empty.");
                continue;
            }
            doctor.setCode(code);
            break;
        }

        // Name
        while (true) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            if (check.checkEmpty(name)) {
                System.out.println("Name cannot be empty.");
                continue;
            }
            if (!check.inputString(name)) {
                System.out.println("Name must contain letters and spaces only.");
                continue;
            }
            doctor.setName(name);
            break;
        }

        // Specialization
        while (true) {
            System.out.print("Enter Specialization: ");
            String spec = sc.nextLine().trim();

            if (check.checkEmpty(spec)) {
                System.out.println("Specialization cannot be empty.");
                continue;
            }
            if (!check.inputString(spec)) {
                System.out.println("Specialization must contain letters and spaces only.");
                continue;
            }
            doctor.setSpecialization(spec);
            break;
        }

        // Availability
        while (true) {
            try {
                System.out.print("Enter Availability: ");
                String input = sc.nextLine().trim();

                if (check.checkEmpty(input)) {
                    System.out.println("Availability cannot be empty.");
                    continue;
                }

                int avail = Integer.parseInt(input);
                if (avail < 0) {
                    System.out.println("Availability must be >= 0");
                    continue;
                }

                doctor.setAvailability(avail);
                break;

            } catch (NumberFormatException e) {
                System.out.println("Availability must be a number.");
            }
        }

        return doctor;
    }

    // ================= UPDATE =================
    public static Doctor inputUpdateDoctor() {
        Doctor doctor = new Doctor();

        // Name
        while (true) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            if (check.checkEmpty(name)) {
                doctor.setName(null);
                break;
            }

            if (!check.inputString(name)) {
                System.out.println("Name must contain letters and spaces only.");
                continue;
            }

            doctor.setName(name);
            break;
        }

        // Specialization
        while (true) {
            System.out.print("Enter Specialization: ");
            String spec = sc.nextLine().trim();

            if (check.checkEmpty(spec)) {
                doctor.setSpecialization(null);
                break;
            }

            if (!check.inputString(spec)) {
                System.out.println("Specialization must contain letters and spaces only.");
                continue;
            }

            doctor.setSpecialization(spec);
            break;
        }

        // Availability
        while (true) {
            System.out.print("Enter Availability: ");
            String input = sc.nextLine().trim();

            if (check.checkEmpty(input)) {
                doctor.setAvailability(-1);
                break;
            }

            try {
                int avail = Integer.parseInt(input);
                if (avail < 0) {
                    System.out.println("Availability must be >= 0.");
                    continue;
                }
                doctor.setAvailability(avail);
                break;

            } catch (NumberFormatException e) {
                System.out.println("Availability must be a number.");
            }
        }

        return doctor;
    }

    public static String inputCode(String message) {
        while (true) {
            System.out.print(message);
            String code = sc.nextLine().trim();

            if (check.checkEmpty(code)) {
                System.out.println("Code cannot be empty.");
                continue;
            }
            return code;
        }
    }

    public static String inputSearchText() {
        System.out.print("Enter text to search: ");
        return sc.nextLine().trim();
    }

    public static int inputOption() {
        while (true) {
            try {
                String input = sc.nextLine().trim();

                if (check.checkEmpty(input)) {
                    System.out.println("Invalid choice. Please choose 1-5.");
                    continue;
                }

                int choice = Integer.parseInt(input);

                if (choice < 1 || choice > 5) {
                    System.out.println("Invalid choice. Please choose 1-5.");
                    continue;
                }

                return choice;

            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please choose 1-5.");
            }
        }
    }
}
