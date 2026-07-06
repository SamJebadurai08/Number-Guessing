import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     GUESS THE NUMBER GAME");
        System.out.println("================================");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("Try to guess it!");

        while (guess != number) {
            System.out.print("\nEnter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < number) {
                System.out.println("Too low! Try again.");
            } else if (guess > number) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("\n🎉 Congratulations!");
                System.out.println("You guessed the number: " + number);
                System.out.println("Attempts: " + attempts);
            }
        }

        scanner.close();
    }
}