import javax.swing.*;
import java.util.Random;

public class GuessTheNumber {
    private static int totalScore = 0;
    private static int rounds = 3; // Number of rounds to play

    public static void main(String[] args) {
        for (int round = 1; round <= rounds; round++) {
            playRound(round);
        }
        JOptionPane.showMessageDialog(null, "Game Over! Your total score is: " + totalScore);
    }

    private static void playRound(int round) {
        Random random = new Random();
        int numberToGuess = random.nextInt(100) + 1; // Random number between 1 and 100
        int attempts = 0;
        int maxAttempts = 10; // Limit the number of attempts
        boolean hasGuessedCorrectly = false;

        JOptionPane.showMessageDialog(null, "Round " + round + ": Guess the number between 1 and 100!");

        while (attempts < maxAttempts && !hasGuessedCorrectly) {
            String userInput = JOptionPane
                    .showInputDialog("Enter your guess (Attempt " + (attempts + 1) + " of " + maxAttempts + "):");
            if (userInput == null) {
                JOptionPane.showMessageDialog(null, "Game cancelled.");
                System.exit(0);
            }

            try {
                int userGuess = Integer.parseInt(userInput);
                attempts++;

                if (userGuess < 1 || userGuess > 100) {
                    JOptionPane.showMessageDialog(null, "Please enter a number between 1 and 100.");
                } else if (userGuess < numberToGuess) {
                    JOptionPane.showMessageDialog(null, "Higher! Try again.");
                } else if (userGuess > numberToGuess) {
                    JOptionPane.showMessageDialog(null, "Lower! Try again.");
                } else {
                    hasGuessedCorrectly = true;
                    int score = calculateScore(attempts);
                    totalScore += score;
                    JOptionPane.showMessageDialog(null, "Congratulations! You've guessed the number " + numberToGuess
                            + " in " + attempts + " attempts. You scored: " + score + " points.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid number.");
            }
        }

        if (!hasGuessedCorrectly) {
            JOptionPane.showMessageDialog(null,
                    "Sorry! You've used all your attempts. The number was: " + numberToGuess);
        }
    }

    private static int calculateScore(int attempts) {
        // Score is calculated based on the number of attempts
        return Math.max(0, 100 - (attempts - 1) * 10); // 100 points for 1 attempt, 90 for 2, etc.
    }
}
