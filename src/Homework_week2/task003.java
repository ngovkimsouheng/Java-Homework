package Homework_week2;

import java.util.regex.*;

public class task003 {

    // Method to check if the password is valid
    public static boolean isValidPassword(String password) {
        // Rule 1: A password must have at least eight characters
        if (password.length() < 8) {
            System.out.println("1. A password must have at least eight characters.");
            return false;
        }

        // Rule 2: A password must consist only of letters and digits
        if (!password.matches("[a-zA-Z0-9]+")) {
            System.out.println("2. A password consists of only letters and digits.");
            return false;
        }

        // Rule 3: A password must contain at least two digits
        int digitCount = 0;
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                digitCount++;
            }
        }

        if (digitCount < 2) {
            System.out.println("3. A password must contain at least two digits.");
            return false;
        }

        return true;  // All checks passed
    }

    public static void main(String[] args) {
        // Input a password from the user
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Input a password (You are agreeing to the above Terms and Conditions.): ");
        String password = scanner.nextLine();

        // Validate password and display result
        if (isValidPassword(password)) {
            System.out.println("Password is valid: " + password);
        } else {
            System.out.println("Password is invalid.");
        }

        scanner.close();
    }
}

