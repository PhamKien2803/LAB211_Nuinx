package model;

import java.util.Locale;

public enum Locate {
    EN(new Locale("en", "US"), "En"),
    VI(new Locale("vi", "VN"), "Vi");

    private final Locale locale;
    private final String baseName;

    Locate(Locale locale, String baseName) {
        this.locale = locale;
        this.baseName = baseName;
    }

    public Locale getLocale() {
        return locale;
    }

    public String getBaseName() {
        return baseName;
    }
}