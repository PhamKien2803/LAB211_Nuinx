package utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5Util {

    private MD5Util() {
    }

    public static String md5(String input) {
        if (input == null)
            input = "";
        try {
            // Tạo đối tượng MessageDigest sử dụng thuật toán MD5
            MessageDigest md = MessageDigest.getInstance("MD5");

            // Chuyển chuỗi input thành mảng byte rồi thực hiện băm MD5
            // Kết quả trả về là mảng byte (16 byte = 128 bit)
            byte[] bytes = md.digest(input.getBytes());

            // StringBuilder dùng để ghép các byte thành chuỗi hex
            StringBuilder sb = new StringBuilder();

            // Duyệt từng byte trong kết quả hash
            for (byte b : bytes) {
                // b & 0xff để chuyển byte sang số dương
                // %02x để format thành số hex 2 ký tự (vd: 0a, ff)
                sb.append(String.format("%02x", b & 0xff));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 not supported", e);
        }
    }
}