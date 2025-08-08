import java.util.Random;
import java.util.Scanner;

public class NumberGuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        int roundNumber = 1;

        while (true) {
            System.out.println("\n--- Round " + roundNumber + " ---");
            int numberToGuess = rand.nextInt(100) + 1; // Random number from 1 to 100
            int attemptsLeft = 5; // Limit attempts

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess (1-100), attempts left " + attemptsLeft + ": ");
                
                // Input validation
                if (!sc.hasNextInt()) {
                    System.out.println("❌ Please enter a valid number.");
                    sc.next(); // Clear invalid input
                    continue;
                }
                
                int guess = sc.nextInt();

                if (guess == numberToGuess) {
                    System.out.println("🎯 Correct! You guessed the number!");
                    score++;
                    break;
                } else if (guess > numberToGuess) {
                    System.out.println("📈 Too high!");
                } else {
                    System.out.println("📉 Too low!");
                }

                attemptsLeft--;
            }

            if (attemptsLeft == 0) {
                System.out.println("💀 Out of attempts! The number was " + numberToGuess + ".");
            }

            System.out.println("Current Score: " + score);

            // Ask to play again
            System.out.print("Do you want to play another round? (y/n): ");
            String playAgain = sc.next().toLowerCase();

            if (!playAgain.equals("y")) {
                break;
            }

            roundNumber++;
        }

        System.out.println("\nGame Over! Final Score: " + score);
        sc.close();
    }
}
