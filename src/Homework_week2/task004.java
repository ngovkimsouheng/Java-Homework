package Homework_week2;

import java.util.Scanner;

public class task004 {

    // Method to display an n-by-n matrix with random 0s and 1s
    public static void printRandomMatrix(int n) {
        for (int i = 0; i < n; i++) {              // Loop for rows
            for (int j = 0; j < n; j++) {          // Loop for columns
                int rand = (int)(Math.random() * 2);  // Generates 0 or 1
                System.out.print(rand + " ");
            }
            System.out.println();  // Move to next line after each row
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Input a number: ");
        int n = scanner.nextInt();

        printRandomMatrix(n);

        scanner.close();
    }
}

