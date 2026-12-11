import java.util.Random;
import java.util.Scanner;
public class s1p11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        String playAgain;
        System.out.println("Welcome to the Number Guessing Game!");
        do {
            int secret = random.nextInt(100) + 1;
            int attempts = 0;
            System.out.println("I have chosen a number between 1 and 100. Try to guess it!");
            while (true) {
                System.out.print("Enter your guess: ");
                if (!in.hasNextInt()) {
                    System.out.println("Invalid input. Please enter an integer.");
                    if (in.hasNext()) in.next();
                    continue;
                }
                int guess = in.nextInt();
                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }
                attempts++;
                if (guess < secret) System.out.println("Too low! Try again.");
                else if (guess > secret) System.out.println("Too high! Try again.");
                else {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                    break;
                }
            }
            while (true) {
                System.out.print("Do you want to play again? (yes/no): ");
                playAgain = in.next().trim();
                if (playAgain.equalsIgnoreCase("yes") || playAgain.equalsIgnoreCase("no")) break;
                System.out.println("Please answer yes or no.");
            }
            System.out.println();
        } while (playAgain.equalsIgnoreCase("yes"));
        System.out.println("Thanks for playing!");
    }
}