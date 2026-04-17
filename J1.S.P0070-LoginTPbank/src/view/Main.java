package view;

import controller.ManageLogin;
import model.Locate;

public class Main {

    public static void main(String[] args) {

        ManageLogin manage = new ManageLogin();
        int choice;

        do {
            System.out.println("--------- Login Program ---------");
            System.out.println("1. Vietnamese");
            System.out.println("2. English");
            System.out.println("3. Exit");

            choice = EbankInput.inputOption();

            switch (choice) {
                case 1:
                    System.out.println("----- Vietnamese -----");
                    manage.setLocate(Locate.VI);
                    // 1) Account
                    while (true) {
                        String acc = EbankInput.inputString(manage.getMessage("account"));
                        String msg = manage.checkAccountNumber(acc);
                        if (msg.isEmpty()) {
                            break;
                        }
                        System.out.println(msg);
                    }

                    // 2) Password
                    while (true) {
                        String pass = EbankInput.inputString(manage.getMessage("password"));
                        String msg = manage.checkPassword(pass);
                        if (msg.isEmpty()) {
                            break;
                        }
                        System.out.println(msg);
                    }

                    // 3) Captcha
                    String captchaVI = manage.generateCaptcha();
                    System.out.println(manage.getMessage("captcha") + " " + captchaVI);

                    while (true) {
                        String input = EbankInput.inputString(manage.getMessage("inputCaptcha"));
                        String msg = manage.checkCaptcha(input, captchaVI);
                        if (msg.isEmpty()) {
                            break;
                        }
                        System.out.println(msg);
                    }

                    System.out.println(manage.getMessage("loginSuccess"));
                    System.out.println();
                    break;

                case 2:
                    System.out.println("----- English -----");
                    manage.setLocate(Locate.EN);
                    // 1) Account
                    while (true) {
                        String acc = EbankInput.inputString(manage.getMessage("account"));
                        String msg = manage.checkAccountNumber(acc);
                        if (msg.isEmpty()) {
                            break;
                        }
                        System.out.println(msg);
                    }

                    // 2) Password
                    while (true) {
                        String pass = EbankInput.inputString(manage.getMessage("password"));
                        String msg = manage.checkPassword(pass);
                        if (msg.isEmpty()) {
                            break;
                        }
                        System.out.println(msg);
                    }

                    // 3) Captcha
                    String captchaEN = manage.generateCaptcha();
                    System.out.println(manage.getMessage("captcha") + " " + captchaEN);

                    while (true) {
                        String input = EbankInput.inputString(manage.getMessage("inputCaptcha"));
                        String msg = manage.checkCaptcha(input, captchaEN);
                        if (msg.isEmpty()) {
                            break;
                        }
                        System.out.println(msg);
                    }

                    System.out.println(manage.getMessage("loginSuccess"));
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Exit program.");
                    break;
            }

        } while (choice != 3);
    }
}