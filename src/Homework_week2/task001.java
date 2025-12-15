package Homework_week2;

import java.util.Scanner;

public class task001 {

    // Method to count words in a string
    public static int countWords(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0;
        }

        String[] words = str.trim().split("\\s+");
        return words.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your words: ");
        String input = sc.nextLine();   // Read full sentence

        int wordCount = countWords(input);
        System.out.println("Number of words in the string: " + wordCount);


    }
}
