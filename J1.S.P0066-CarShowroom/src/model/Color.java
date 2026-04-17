package model;

public enum Color {

    WHITE, YELLOW, ORANGE,
    GREEN, BLUE, PURPLE,
    PINK, RED, BROWN,
    NOCOLOR;

    public static Color getColor(String color) {

        if (color.equalsIgnoreCase("no color"))
            return NOCOLOR;

        try {
            return Color.valueOf(color.toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}