package view;

import controller.ManageWorker;
import model.Worker;

public class Main {

    public static void main(String[] args) {

        ManageWorker manageWorker = new ManageWorker();
        int choice;
        double amount;
        String id;

        do {
            System.out.println("======== Worker Management ==========");
            System.out.println("1. Add Worker");
            System.out.println("2. Up Salary");
            System.out.println("3. Down Salary");
            System.out.println("4. Display Information salary");
            System.out.println("5. Exit");
            System.out.print("Please choose an option (1-5): ");

            choice = WorkerInput.inputOption();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("--------- Add Worker ---------");
                        Worker newWorker = WorkerInput.inputNewWorker();
                        manageWorker.addWorker(newWorker);
                        break;
                    case 2:
                        System.out.println("--------- Increase Salary ---------");
                        manageWorker.displayWorkers(manageWorker.getAll());
                        id = WorkerInput.inputId("Enter worker code: ");
                        amount = WorkerInput.inputSalaryAmount();
                        manageWorker.updateSalary("UP", amount, id);
                        break;

                    case 3:
                        System.out.println("--------- Decrease Salary ---------");
                        manageWorker.displayWorkers(manageWorker.getAll());
                        id = WorkerInput.inputId("Enter worker code: ");
                        amount = WorkerInput.inputSalaryAmount();
                        manageWorker.updateSalary("DOWN", amount, id);
                        break;
                    case 4:
                        System.out.println("--------- Salary History ---------");
                        manageWorker.displaySalaryHistory();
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