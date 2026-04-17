package utils;

public class ValidateLogin {

    public static final int CAPTCHA_LENGTH = 5;
    public static final String ACCOUNT_NUMBER = "^\\d{10}$";
    public static final String PASSWORD = "^[A-Za-z0-9]{8,31}$";

    public boolean checkAccountRegex(String account) {
        return account.matches(ACCOUNT_NUMBER);
    }

    public boolean checkPasswordRegex(String password) {
        return password.matches(PASSWORD);
    }
}