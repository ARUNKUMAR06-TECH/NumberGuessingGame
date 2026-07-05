import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int roundsPlayed = 0;
        int roundsWon = 0;
        char playAgain;

        System.out.println("======================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("======================================");

        do {

            roundsPlayed++;

            int maxAttempts = 7;

            System.out.println("\nChoose Difficulty:");
            System.out.println("1. Easy (10 Attempts)");
            System.out.println("2. Medium (7 Attempts)");
            System.out.println("3. Hard (5 Attempts)");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Medium difficulty selected.");
                sc.next();
                choice = 2;
            }

            switch (choice) {
                case 1:
                    maxAttempts = 10;
                    break;
                case 2:
                    maxAttempts = 7;
                    break;
                case 3:
                    maxAttempts = 5;
                    break;
                default:
                    System.out.println("Invalid choice! Medium difficulty selected.");
                    maxAttempts = 7;
            }

            int randomNumber = random.nextInt(100) + 1;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess the number between 1 and 100.");

            for (int attempts = 1; attempts <= maxAttempts; attempts++) {

                int guess;

                while (true) {
                    System.out.print("Attempt " + attempts + "/" + maxAttempts + ": ");

                    try {
                        guess = sc.nextInt();

                        if (guess < 1 || guess > 100) {
                            System.out.println("Please enter a number between 1 and 100.");
                            continue;
                        }

                        break;

                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter numbers only.");
                        sc.next();
                    }
                }

                if (guess > randomNumber) {
                    System.out.println("Too High!");
                } else if (guess < randomNumber) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("\n🎉 Congratulations!");
                    System.out.println("You guessed the correct number.");
                    System.out.println("Attempts Taken: " + attempts);

                    guessedCorrectly = true;
                    roundsWon++;
                    break;
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame Over!");
                System.out.println("The correct number was: " + randomNumber);
            }

            System.out.println("\n========== SCORE BOARD ==========");
            System.out.println("Rounds Played : " + roundsPlayed);
            System.out.println("Rounds Won    : " + roundsWon);
            System.out.println("Rounds Lost   : " + (roundsPlayed - roundsWon));
            System.out.println("Win Percentage: " + (roundsWon * 100 / roundsPlayed) + "%");
            System.out.println("=================================");

            while (true) {
                System.out.print("\nDo you want to play again? (Y/N): ");
                playAgain = sc.next().toUpperCase().charAt(0);

                if (playAgain == 'Y' || playAgain == 'N') {
                    break;
                }

                System.out.println("Please enter only Y or N.");
            }

        } while (playAgain == 'Y');

        System.out.println("\n======================================");
        System.out.println("Thank you for playing!");
        System.out.println("Total Rounds Played : " + roundsPlayed);
        System.out.println("Rounds Won          : " + roundsWon);
        System.out.println("Rounds Lost         : " + (roundsPlayed - roundsWon));
        System.out.println("======================================");

        sc.close();
    }
}