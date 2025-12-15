package Homework_week2;

import java.util.Scanner;

public class task002 {

    // Function to display the menu
    public static void showMenu() {
        System.out.println("\nMENU");
        System.out.println("1: Add");
        System.out.println("2: Subtract");
        System.out.println("3: Multiply");
        System.out.println("4: Divide");
        System.out.println("5: Modulus");
        System.out.println("6: Exit");
        System.out.println();
    }

    // Function to add two numbers
    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    // Function to subtract two numbers
    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }

    // Function to multiply two numbers
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    // Function to divide two numbers
    public static double divide(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Error: Division by zero is not allowed");
            return Double.NaN; // Return "Not a Number" for division by zero
        }
        return num1 / num2;
    }

    // Function to find the modulus of two numbers
    public static double modulus(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Error: Modulus by zero is not allowed");
            return Double.NaN; // Return "Not a Number" for modulus by zero
        }
        return num1 % num2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            showMenu();
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            if (choice == 6) {
                System.out.println("Exiting the program. Goodbye!");
                break;
            }

            if (choice >= 1 && choice <= 5) {
                System.out.print("Enter a number1: ");
                double num1 = scanner.nextDouble();
                System.out.print("Enter a number2: ");
                double num2 = scanner.nextDouble();

                double result = 0;
                boolean validResult = true;

                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        break;
                    case 4:
                        result = divide(num1, num2);
                        if (Double.isNaN(result)) validResult = false;
                        break;
                    case 5:
                        result = modulus(num1, num2);
                        if (Double.isNaN(result)) validResult = false;
                        break;
                }

                if (validResult) {
                    System.out.println("The result is " + result);
                }

            } else {
                System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            }

            // Ask if user wants to perform another operation
            System.out.print("Do you want to perform another operation (Y or N)? ");
            String again = scanner.next().toUpperCase();

            if (!again.equals("Y")) {
                System.out.println("Exiting the program. Goodbye!");
                break;
            }
        }

        scanner.close();
    }
}

