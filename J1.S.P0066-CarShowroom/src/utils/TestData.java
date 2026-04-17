package utils;

public class TestData {

    public static String[][] DATA = {

            // Car break
            { "BMV", "no color", "2500", "THURSDAY" },

            // Sell car
            { "BMW", "no color", "2500", "THURSDAY" },

            // Color không tồn tại
            { "BMW", "color", "2500", "THURSDAY" },

            // Price <= 0
            { "BMW", "no color", "-200", "THURSDAY" },

            // Price không phải số
            { "BMW", "no color", "a", "THURSDAY" },

            // Không bán ngày đó
            { "BMW", "no color", "2500", "FRIDAY" },

            // Mercedes hợp lệ
            { "MERCEDES", "GREEN", "5000", "TUESDAY" },

            // Audi hợp lệ
            { "AUDI", "WHITE", "5500", "FRIDAY" }
    };

}