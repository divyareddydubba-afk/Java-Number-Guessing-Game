import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(10) + 1;
        int guess;

        do {
            System.out.print("Guess a number (1-10): ");
            guess = sc.nextInt();

            if (guess < number) {
                System.out.println("Too low!");
            } else if (guess > number) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct answer!");
            }

        } while (guess != number);

        sc.close();
    }
}

Guess a number (1-10): 5
Too high!
Guess a number (1-10): 3
Correct answer!
