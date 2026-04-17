package view;

import java.util.Scanner;

public class CarInput {

    private static final Scanner sc = new Scanner(System.in);

    public static String input(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }
}