package guessinggame;

import java.util.Random;
import java.util.Scanner;

/**
 * Number Guessing Game
 *
 * The system generates a random number between 1 and 100.
 * The user has a limited number of attempts to guess the number.
 * Feedback is provided after each guess, and the user can play multiple rounds.
 * Points are awarded based on how quickly the user guesses the number.
 */
public class NumberGuessingGame {
    private static final int LOWER_BOUND = 1;
    private static final int UPPER_BOUND = 100;
    private static final int MAX_ATTEMPTS = 5;

    private Scanner scanner;
    private int totalScore;
    private int roundsPlayed;

    public NumberGuessingGame() {
        scanner = new Scanner(System.in);
        totalScore = 0;
        roundsPlayed = 0;
    }

    /**
     * Starts the game and allows the user to play multiple rounds.
     */
    public void start() {
        System.out.println("===== Welcome to the Number Guessing Game! =====");

        boolean playAgain;
        do {
            playRound();
            roundsPlayed++;

            System.out.print("Do you want to play another round? (yes/no): ");
            String input = scanner.nextLine().trim().toLowerCase();
            playAgain = input.equals("yes") || input.equals("y");

        } while (playAgain);

        System.out.println("\n===== Game Over! =====");
        System.out.println("Total rounds played: " + roundsPlayed);
        System.out.println("Your final score: " + totalScore + " points");
        System.out.println("Thank you for playing!");
    }

    /**
     * Plays a single round of the game.
     */
    private void playRound() {
        int randomNumber = generateRandomNumber();
        int attemptsUsed = 0;
        boolean guessedCorrectly = false;

        System.out.println("\n--- New Round ---");
        System.out.println("I have selected a number between " + LOWER_BOUND + " and " + UPPER_BOUND + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it!");

        while (attemptsUsed < MAX_ATTEMPTS && !guessedCorrectly) {
            int userGuess = getUserGuess(attemptsUsed + 1);

            attemptsUsed++;

            String feedback = getFeedback(userGuess, randomNumber);
            System.out.println(feedback);

            if (userGuess == randomNumber) {
                guessedCorrectly = true;
                int points = calculatePoints(attemptsUsed);
                totalScore += points;
                System.out.println("Congratulations! You guessed the number in " + attemptsUsed + " attempts.");
                System.out.println("You scored " + points + " points this round.");
            } else if (attemptsUsed == MAX_ATTEMPTS) {
                System.out.println("Sorry! You've used all your attempts.");
                System.out.println("The correct number was: " + randomNumber);
                System.out.println("You scored 0 points this round.");
            }
        }
        System.out.println("Your current total score: " + totalScore + " points");
    }

    /**
     * Generates a random number between LOWER_BOUND and UPPER_BOUND (inclusive).
     */
    private int generateRandomNumber() {
        Random rand = new Random();
        return rand.nextInt(UPPER_BOUND - LOWER_BOUND + 1) + LOWER_BOUND;
    }

    /**
     * Prompts the user to enter their guess for the current attempt number.
     */
    private int getUserGuess(int attemptNumber) {
        int guess = 0;
        boolean validInput = false;
        while (!validInput) {
            System.out.print("Attempt " + attemptNumber + " - Enter your guess: ");
            String input = scanner.nextLine().trim();
            try {
                guess = Integer.parseInt(input);
                if (guess < LOWER_BOUND || guess > UPPER_BOUND) {
                    System.out.println("Please enter a number between " + LOWER_BOUND + " and " + UPPER_BOUND + ".");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
            }
        }
        return guess;
    }

    /**
     * Provides feedback to the user based on their guess.
     */
    private String getFeedback(int guess, int target) {
        if (guess < target) {
            return "Your guess is too low!";
        } else if (guess > target) {
            return "Your guess is too high!";
        } else {
            return "Correct! Well done!";
        }
    }

    /**
     * Calculates points based on the number of attempts used.
     * Fewer attempts earn more points.
     */
    private int calculatePoints(int attemptsUsed) {
        // Example scoring: 5 attempts = 1 point, 1 attempt = 5 points
        return Math.max(1, MAX_ATTEMPTS - attemptsUsed + 1);
    }

    /**
     * Main method to run the game.
     */
    public static void main(String[] args) {
        NumberGuessingGame game = new NumberGuessingGame();
        game.start();
    }
}