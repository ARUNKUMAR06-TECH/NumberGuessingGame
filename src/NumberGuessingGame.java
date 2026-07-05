import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int maxAttempts = 0;

        System.out.println("======================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("======================================");

        System.out.println("\nChoose Difficulty:");
        System.out.println("1. Easy (10 Attempts)");
        System.out.println("2. Medium (7 Attempts)");
        System.out.println("3. Hard (5 Attempts)");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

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
        int guess;
        int attempts = 0;

        System.out.println("\nGuess the number between 1 and 100.");

        while (attempts < maxAttempts) {

            System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts + ": ");
            guess = sc.nextInt();

            attempts++;

            if (guess > randomNumber) {
                System.out.println("Too High!");
            } else if (guess < randomNumber) {
                System.out.println("Too Low!");
            } else {
                System.out.println("\n🎉 Congratulations!");
                System.out.println("You guessed the correct number.");
                System.out.println("Attempts Taken: " + attempts);
                sc.close();
                return;
            }
        }

        System.out.println("\nGame Over!");
        System.out.println("The correct number was: " + randomNumber);

        sc.close();
    }
}