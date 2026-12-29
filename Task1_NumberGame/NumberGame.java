package Task1_NumberGame;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int minRange = 1;
        int maxRange = 100;
        int maxAttempts = 7;
        int totalRounds = 0;
        int roundsWon = 0;
        int totalScore = 0;

        System.out.println("=== Welcome to the Number Guessing Game! ===");
        boolean playAgain = true;

        while (playAgain) {
            int targetNumber = random.nextInt(maxRange - minRange + 1) + minRange;
            int attemptsUsed = 0;
            boolean guessedCorrectly = false;
            totalRounds++;

            System.out.println("\nRound " + totalRounds + ": I've picked a number between "
                    + minRange + " and " + maxRange + ".");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attemptsUsed < maxAttempts) {
                System.out.print("Attempt " + (attemptsUsed + 1) + "/" + maxAttempts + " - Enter your guess: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid integer.");
                    scanner.next(); // discard invalid input
                    continue;
                }

                int guess = scanner.nextInt();
                attemptsUsed++;

                if (guess == targetNumber) {
                    int roundScore = (maxAttempts - attemptsUsed + 1) * 10;
                    totalScore += roundScore;
                    roundsWon++;
                    guessedCorrectly = true;
                    System.out.println("Correct! You guessed the number in " + attemptsUsed
                            + " attempt(s). Round score: " + roundScore);
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("Out of attempts! The correct number was " + targetNumber + ".");
            }

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("\n=== Game Over ===");
        System.out.println("Rounds Played: " + totalRounds);
        System.out.println("Rounds Won:    " + roundsWon);
        System.out.println("Total Score:   " + totalScore);
        scanner.close();
    }
}
