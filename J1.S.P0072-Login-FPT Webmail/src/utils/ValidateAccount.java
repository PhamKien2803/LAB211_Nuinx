package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ValidateAccount {

    private static final String PHONE_REGEX = "^\\d{10,11}$";
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public boolean isValidPhone(String phone) {
        if (phone == null)
            return false;
        return phone.trim().matches(PHONE_REGEX);
    }

    public boolean isValidEmail(String email) {
        if (email == null)
            return false;
        return email.trim().matches(EMAIL_REGEX);
    }

    public boolean isValidEmail2(String email) {
        if (email == null)
            return false;

        String e = email.trim();
        return e.contains("@") && e.contains(".");
    }

    public boolean isValidDob(String dob) {
        if (dob == null)
            return false;
        String d = dob.trim();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false); // bắt đúng ngày hợp lệ
        try {
            sdf.parse(d);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}