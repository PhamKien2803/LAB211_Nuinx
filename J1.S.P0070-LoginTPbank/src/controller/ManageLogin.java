package controller;

import model.Locate;
import utils.CaptchaUtil;
import utils.ValidateLogin;

import java.util.ResourceBundle;

public class ManageLogin {

    private final ValidateLogin validate = new ValidateLogin();
    private ResourceBundle bundle;

    public String getMessage(String key) {
        return bundle.getString(key);
    }

    public void setLocate(Locate locate) {
        bundle = ResourceBundle.getBundle("resource.Language", locate.getLocale());
    }

    public String checkAccountNumber(String accountNumber) {
        if (accountNumber == null)
            return getMessage("accountInvalid");
        String acc = accountNumber.trim();
        if (!validate.checkAccountRegex(acc)) {
            return getMessage("accountInvalid");
        }
        return "";
    }

    public String checkPassword(String password) {
        if (password == null)
            return getMessage("passwordInvalid");
        String pass = password.trim();
        if (!validate.checkPasswordRegex(pass)) {
            return getMessage("passwordInvalid");
        }
        return "";
    }

    public String generateCaptcha() {
        return CaptchaUtil.generate(ValidateLogin.CAPTCHA_LENGTH);
    }

    public String checkCaptcha(String captchaInput, String captchaGenerate) {
        if (captchaInput == null)
            return getMessage("captchaInvalid");
        String input = captchaInput.trim();
        if (input.isEmpty())
            return getMessage("captchaInvalid");

        if (!captchaGenerate.contains(input)) {
            return getMessage("captchaInvalid");
        }
        return "";
    }
}