package controller;

import model.Account;
import utils.MD5Util;
import utils.ValidateAccount;

import java.util.ArrayList;

public class ManageAccount {

    private final ArrayList<Account> accounts = new ArrayList<>();
    private final ValidateAccount validate = new ValidateAccount();

    public boolean isUsernameExist(String username) {
        return getByUsername(username) != null;
    }

    public void addAccount(Account acc) throws Exception {

        if (isUsernameExist(acc.getUsername())) {
            throw new Exception("Username already exists.");
        }

        String hashed = MD5Util.md5(acc.getPassword().trim());
        acc.setPassword(hashed);

        accounts.add(acc);
    }

    public void login(String username, String password) throws Exception {

        if (username.isEmpty() || password.isEmpty()) {
            throw new Exception("Username and Password cannot be empty.");
        }

        Account acc = getByUsername(username.trim());
        if (acc == null) {
            throw new Exception("Login fail!");
        }

        String hashed = MD5Util.md5(password.trim());
        if (!hashed.equals(acc.getPassword())) {
            throw new Exception("Login fail!");
        }
    }

    public Account getByUsername(String username) {
        for (Account a : accounts) {
            if (a.getUsername().equalsIgnoreCase(username)) {
                return a;
            }
        }
        return null;
    }

    public void changePassword(String username, String oldPass, String newPass, String renewPass) throws Exception {
        Account acc = getByUsername(username);
        if (acc == null)
            throw new Exception("Account not found.");

        if (validate.isBlank(oldPass) || validate.isBlank(newPass) || validate.isBlank(renewPass)) {
            throw new Exception("Password fields cannot be empty.");
        }

        String oldHashed = MD5Util.md5(oldPass.trim());
        if (!oldHashed.equals(acc.getPassword())) {
            throw new Exception("Old password is incorrect.");
        }

        if (!newPass.equals(renewPass)) {
            throw new Exception("Renew password does not match.");
        }

        acc.setPassword(MD5Util.md5(newPass.trim()));
    }
}