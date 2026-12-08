package Util;

public class Validate {

    public static boolean isInteger(String value) {
        return value.matches("^\\d+$");
    }

    public static boolean isDouble(String value) {
        return value.matches("^\\d+(\\.\\d{2})?$");
    }

    public static boolean isPriceValid(String value) {
        return value.matches("^(?!0\\\\d)\\\\d+(\\\\.\\\\d{1,2})?$");
    }
}
