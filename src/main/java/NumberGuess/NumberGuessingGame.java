package NumberGuess;
import java.util.Scanner;
import java.util.Random;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Try to guess it!");

        while (true) {
            System.out.print("Enter your guess: ");


            if (scanner.hasNextInt()) {
                guess = scanner.nextInt();
                attempts++;

                if (guess < 1) {
                    System.out.println("Invalid input! Please enter a number between 1 and 100.");
                    continue;
                } else if (guess > 100) {
                    System.out.println("Invalid input! Please enter a number between 1 and 100.");
                    continue;
                }

                if (guess == secretNumber) {
                    System.out.println("Congratulations! You guessed the number in " + attempts + " attempts!");
                    break;
                } else if (guess < secretNumber) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            } else {
                // Handle non-integer input
                System.out.println("Invalid input! Please enter a valid number between 1 and 100.");
                scanner.next(); // Clear the invalid input
            }
        }

        scanner.close();
    }
}
