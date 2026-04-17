package LinearSearch;

import java.util.Scanner;

/**
 * Lớp Validate xác thực dữ liệu nhập
 * 
 * 
 * @version v1 19/01/2026
 * @author kienpdhe170155
 */

public class Validate {
    /**
     * Yêu cầu người dùng nhập một số nguyên dương.
     *
     * @param msg Thông báo hiển thị để yêu cầu người dùng nhập dữ liệu.
     * @return Số nguyên dương hợp lệ do người dùng nhập vào.
     */

    public int getInput(String msg) {
        int n;

        // Lặp liên tục để khi nhập sai sẽ bắt nhập lại
        while (true) {
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println(msg);
                n = Integer.parseInt(sc.nextLine().trim());

                // Kiểm tra số nhập vào có phải số nguyên dương không
                if (n <= 0) {
                    System.out.println("Please input positive number");
                } else {
                    return n;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please input a number");
            }
        }
    }
}