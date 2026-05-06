package util;

public class InputValidator {

    // Check name is not null or blank
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    // Check amount is greater than zero
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Check purpose is not null or blank
    public static boolean isValidPurpose(String purpose) {
        return purpose != null && !purpose.trim().isEmpty();
    }

    // Check loan ID is a positive number
    public static boolean isValidId(int id) {
        return id > 0;
    }
}