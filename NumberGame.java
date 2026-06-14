import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        char playAgain;

        do {
            int number = rand.nextInt(100) + 1; // Random number between 1 to 100
            int guess;
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("=================================");
            System.out.println("      NUMBER GUESSING GAME");
            System.out.println("=================================");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                guess = sc.nextInt();

                attempts++;

                if (guess == number) {
                    System.out.println(" Correct! You guessed the number.");
                    System.out.println("Attempts taken: " + attempts);

                    score++;
                    guessedCorrectly = true;
                    break;
                }
                else if (guess > number) {
                    System.out.println(" Too High!");
                }
                else {
                    System.out.println(" Too Low!");
                }

                System.out.println("Remaining Attempts: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("\n Game Over!");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("Current Score: " + score);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\nThank You for Playing!");
        sc.close();
    }
}