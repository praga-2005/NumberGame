import java.util.Scanner;
import java.util.Random;

public class NumberGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int totalRounds = 0;
        int totalScore = 0;
        boolean playAgain = true;

        System.out.println("========================================");
        System.out.println("    WELCOME TO THE NUMBER GUESSING GAME!   ");
        System.out.println("========================================");
        System.out.println("I have picked a number between 1 and 100.");
        System.out.println("Can you guess it?");

        while (playAgain) {
            totalRounds++;
            int targetNumber = random.nextInt(100) + 1;
            int attemptsLeft = 7; // Limiting attempts to 7
            boolean roundWon = false;

            System.out.println("\n--- Round " + totalRounds + " ---");
            System.out.println("You have " + attemptsLeft + " attempts left.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int userGuess;
                
                try {
                    userGuess = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer.");
                    continue;
                }

                if (userGuess == targetNumber) {
                    System.out.println("CONGRATULATIONS! You guessed the correct number: " + targetNumber);
                    int roundScore = attemptsLeft * 10; // More attempts left = higher score
                    totalScore += roundScore;
                    System.out.println("Round Score: " + roundScore);
                    roundWon = true;
                    break;
                } else if (userGuess < targetNumber) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Too High!");
                }

                attemptsLeft--;
                if (attemptsLeft > 0) {
                    System.out.println("Attempts left: " + attemptsLeft);
                }
            }

            if (!roundWon) {
                System.out.println("\nGame Over for this round! The number was: " + targetNumber);
            }

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (!response.equals("yes") && !response.equals("y")) {
                playAgain = false;
            }
        }

        System.out.println("\n========================================");
        System.out.println("             GAME SUMMARY               ");
        System.out.println("========================================");
        System.out.println("Total Rounds Played: " + totalRounds);
        System.out.println("Final Total Score:   " + totalScore);
        System.out.println("Thank you for playing!");
        System.out.println("========================================");

        scanner.close();
    }
}
