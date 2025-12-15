package Homework_week1;

import java.util.Scanner;

public class task01 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input two integers
        System.out.print("Input 1st integer: ");
        int num1 = input.nextInt();

        System.out.print("Input 2nd integer: ");
        int num2 = input.nextInt();

        // Calculations using arithmetic operators
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        double average = (num1 + num2) / 2.0; // use 2.0 to get a decimal average
        int distance = Math.abs(num1 - num2); // absolute difference
        int max = Math.max(num1, num2);
        int min = Math.min(num1, num2);

        // Output results
        System.out.println("Sum of two integers: " + sum);
        System.out.println("Difference of two integers: " + difference);
        System.out.println("Product of two integers: " + product);
        System.out.printf("Average of two integers: %.2f%n", average);
        System.out.println("Distance of two integers: " + distance);
        System.out.println("Max integer: " + max);
        System.out.println("Min integer: " + min);
    }
}
