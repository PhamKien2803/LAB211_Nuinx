package utils;

import java.util.Random;

public class CaptchaUtil {

    private static final String POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random RAND = new Random();

    private CaptchaUtil() {
    }

    public static String generate(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(POOL.charAt(RAND.nextInt(POOL.length())));
        }
        return sb.toString();
    }
}