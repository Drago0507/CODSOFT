package Tasks;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int roundsPlayed = 0;
        int roundsWon = 0;

        System.out.println("========== NUMBER GUESSING GAME ==========");

        boolean playAgain = true;
        while (playAgain) {
            // --- Difficulty selection ---
            System.out.println("\nSelect Difficulty Level:");
            System.out.println("1. Easy   (10 attempts)");
            System.out.println("2. Medium (5 attempts)");
            System.out.println("3. Hard   (3 attempts)");
            System.out.print("Enter choice (1-3): ");

            int choice = 2; // default medium
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                sc.next(); // clear invalid input
            }

            int maxAttempts = (choice == 1) ? 10 : (choice == 3) ? 3 : 5;

            // --- Random number generation ---
            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI have chosen a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");

            // --- Guessing loop ---
            while (attempts < maxAttempts) {
                System.out.print("Enter guess: ");
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    continue;
                }
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("🎉 Correct! You guessed in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    roundsWon++;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low! Attempts left: " + (maxAttempts - attempts));
                } else {
                    System.out.println("Too high! Attempts left: " + (maxAttempts - attempts));
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Out of attempts! The number was: " + number);
            }

            roundsPlayed++;
            System.out.println("\n--- Round Summary ---");
            System.out.println("Rounds Played: " + roundsPlayed);
            System.out.println("Rounds Won   : " + roundsWon);
            System.out.println("----------------------");

            // --- Play again option ---
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().equalsIgnoreCase("y");
        }

        System.out.println("\nFinal Scoreboard:");
        System.out.println("Total Rounds Played: " + roundsPlayed);
        System.out.println("Total Rounds Won   : " + roundsWon);
        System.out.println("Thanks for playing! 👋");

        sc.close();
    }
}
