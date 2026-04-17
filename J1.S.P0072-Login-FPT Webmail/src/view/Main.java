package view;

import controller.ManageAccount;
import model.Account;

public class Main {

    public static void main(String[] args) {

        ManageAccount manage = new ManageAccount();
        int choice;

        do {
            System.out.println("========= Login Program =========");
            System.out.println("1. Add User");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            choice = AccountInput.inputOption();

            switch (choice) {
                case 1:
                    System.out.println("--------- Add User ---------");
                    try {
                        String username = AccountInput.inputString("Account: ");
                        String password = AccountInput.inputString("Password: ");
                        String name = AccountInput.inputString("Name: ");
                        String phone = AccountInput.inputPhone("Phone: ");
                        String email = AccountInput.inputEmail("Email: ");
                        String address = AccountInput.inputString("Address: ");
                        String dob = AccountInput.inputDob("DOB: ");
                        Account acc = new Account(username, password, name, phone, email, address, dob);
                        manage.addAccount(acc);
                        System.out.println("Add account successfully!");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("--------- Login ---------");
                    String user = AccountInput.inputString("Account: ");
                    String pass = AccountInput.inputString("Password: ");

                    try {
                        manage.login(user, pass);
                        Account acc = manage.getByUsername(user);
                        System.out.println("--------- Welcome ---------");
                        System.out.println("Hello " + acc.getUsername());
                        String yn = AccountInput.inputString("Do you want change password now? Y/N: ");
                        if (yn.equalsIgnoreCase("Y")) {
                            String oldPass = AccountInput.inputString("Old password: ");
                            String newPass = AccountInput.inputString("New password: ");
                            String renew = AccountInput.inputString("Renew password: ");

                            manage.changePassword(acc.getUsername(), oldPass, newPass, renew);
                            System.out.println("Change password successfully!");
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Exit program.");
                    break;
            }
        } while (choice != 3);
    }
}