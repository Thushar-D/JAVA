
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Generate random number between 1 and 100
        int myNumber = random.nextInt(100) + 1;

        int userNumber;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("Guess a number between 1 and 100");

        do {

            System.out.print("Guess my number: ");
            userNumber = sc.nextInt();

            if (userNumber == myNumber) {

                System.out.println("WOOHOO!! CORRECT NUMBER!!!");

            }
            else if (userNumber > myNumber) {

                System.out.println("Your number is too large!");

            }
            else {

                System.out.println("Your number is too small!");

            }

        } while (userNumber != myNumber);

        System.out.println("Congratulations! You won the game!");

        sc.close();
    }
}
