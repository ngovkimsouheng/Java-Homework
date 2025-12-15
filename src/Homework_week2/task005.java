package Homework_week2;

import java.util.Random;
import java.util.Scanner;

public class task005 {

    // Method to play the game
    public static void playGame() {
        // Create a Random object to generate random numbers
        Random random = new Random();
        int targetNumber = random.nextInt(6) + 1;  // Random number between 1 and 6
        int guess = 0;
        int attempts = 0;

        // Create a scanner for input
        Scanner scanner = new Scanner(System.in);

        // Start the game
        while (true) {
            System.out.print("Enter a guess between 1 and 6: ");
            guess = scanner.nextInt();
            attempts++;

            // Check if the guess is correct or too high/low
            if (guess < targetNumber) {
                System.out.println("Too low! The random number is " + targetNumber);
            } else if (guess > targetNumber) {
                System.out.println("Too high! The random number is " + targetNumber);
            } else {
                System.out.println("Correct! You got it in " + attempts + " guesses!");
                break;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Game loop
        do {
            System.out.println("\nGuess My Number Game");
            playGame();

            // Ask the player if they want to play again
            System.out.print("Do you want to play (Y or N)? ");
            String playAgain = scanner.next().toUpperCase();
            if (playAgain.equals("N")) {
                System.out.println("Thanks for playing! Goodbye!");
                break;
            }
        } while (true);

        scanner.close();
    }
}

