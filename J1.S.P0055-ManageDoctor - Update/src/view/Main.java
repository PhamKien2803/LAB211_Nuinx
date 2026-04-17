package view;

import controller.ManageDoctor;

public class Main {

    public static void main(String[] args) {
        ManageDoctor manageDoctor = new ManageDoctor();
        int choice;

        do {
            System.out.println("======== Doctor Management ==========");
            System.out.println("1. Add Doctor");
            System.out.println("2. Update Doctor");
            System.out.println("3. Delete Doctor");
            System.out.println("4. Search Doctor");
            System.out.println("5. Exit");
            System.out.print("Please choose an option (1-5): ");

            choice = DoctorInput.inputOption();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("--------- Add Doctor ---------");
                        manageDoctor.addDoctor();
                        break;
                    case 2:
                        System.out.println("--------- Update Doctor ---------");
                        manageDoctor.displayDoctors(manageDoctor.getAll());
                        manageDoctor.updateDoctor();    
                        break;
                    case 3:
                        System.out.println("--------- Delete Doctor ---------");
                        manageDoctor.displayDoctors(manageDoctor.getAll());
                        manageDoctor.deleteDoctor();
                        break;
                    case 4:
                        System.out.println("--------- Search Doctor ---------");
                        manageDoctor.searchDoctor();
                        break;
                    case 5:
                        System.out.println("Exit program.");
                        break;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 5);
    }
}
