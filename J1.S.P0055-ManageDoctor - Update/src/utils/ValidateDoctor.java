package utils;

import java.util.List;
import java.util.Scanner;

import model.Doctor;

/**
 * Lớp kiểm tra dữ liệu đầu vào cho bác sĩ
 */
public class ValidateDoctor {

    Scanner sc = new Scanner(System.in);

    public boolean checkEmpty(String s) {
        return s == null || s.isEmpty();
    }

    /**
     * Kiểm tra trùng mã bác sĩ
     *
     * @param list danh sách bác sĩ
     * @param code mã cần kiểm tra
     * @return true nếu trùng
     */
    public boolean checkDuplicateCode(List<Doctor> list, String code) {
        for (Doctor d : list) {
            if (code.equalsIgnoreCase(d.getCode().trim())) {
                System.out.println("Code is duplicated!");
                return true;
            }
        }
        return false;
    }

    public boolean inputString(String name) {
        return name.matches("[A-Za-z ]+");
    }
}
